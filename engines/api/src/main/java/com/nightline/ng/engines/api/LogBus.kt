package com.nightline.ng.engines.api

import android.app.ActivityManager
import android.app.ApplicationExitInfo
import android.content.Context
import android.os.Build
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import java.io.File
import java.io.FileOutputStream
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

data class LogEntry(
    val timestamp: String,
    val tag: String,
    val level: String,
    val message: String
)

/**
 * The one log of the app: UI, services, cores and the previous process's
 * crash all land here, and here is the only place that decides what a log
 * line is.
 *
 * Contract (unchanged for callers, plus [init]):
 *  - [entries] is the in-memory view the UI renders, oldest first.
 *  - [log] records one line; [clear] is the ONLY way anything is erased.
 *  - [redact] is applied to every message before it is stored anywhere:
 *    core processes print whatever they like, and a config line must never
 *    end up in the UI, on disk, in a bug report or a screenshot with its
 *    secrets intact.
 *  - [init] is called early by the UI and again by every service/worker
 *    that can be the first thing in a fresh process; it is idempotent.
 *
 * Persistence: app-private `filesDir/logs/nightline.log` plus one rotated
 * `nightline.log.1`, each capped (see [MAX_FILE_BYTES]), one escaped line
 * per entry (timestamp, level, tag, message), so multi-line core output
 * and crash stacks survive as single entries and are read back verbatim on
 * the next start. Lines logged before [init] are kept in memory and written
 * out by [init], so an early failure is not lost because nobody had called
 * it yet.
 *
 * A crash is part of the log, not an exception to it: [init] installs an
 * uncaught-exception handler that writes the thread and the full stack
 * (redacted) before handing the throwable to the handler that was there
 * before, so the process still dies exactly as the system expects and the
 * next start shows why. Native crashes (SIGSEGV/SIGABRT in a .so, a Go
 * panic) cannot be caught from Kotlin; what survives those is the staged
 * session log written before each native call, which is why the VPN service
 * logs a stage line before it crosses into native code, not only after.
 *
 * Logging never takes the app down: every path here is guarded, a full or
 * unwritable disk degrades to the in-memory log, and a message that cannot
 * be redacted is dropped rather than stored raw.
 */
object LogBus {

    /** In-memory view; the disk keeps more than the UI needs to render. */
    private const val MAX_ENTRIES = 1000

    /** Per file; with the rotated file the whole log is at most ~2 MiB. */
    private const val MAX_FILE_BYTES = 1024L * 1024L

    /** One entry; a crash stack fits, a runaway core line does not grow the log. */
    private const val MAX_MESSAGE_CHARS = 16_000

    private const val LOG_DIR = "logs"
    private const val LOG_NAME = "nightline.log"
    private const val ROTATED_NAME = "nightline.log.1"

    private val _entries = MutableStateFlow<List<LogEntry>>(emptyList())
    val entries: StateFlow<List<LogEntry>> = _entries.asStateFlow()

    private val lock = Any()

    /** Null until [init]; guarded by [lock] like everything else here. */
    private var logFile: File? = null
    private var crashHandlerInstalled = false

    // scheme://user:pass@host  ->  scheme://***@host  (covers vless/ss/socks URIs)
    private val uriUserInfoRegex = Regex("""([A-Za-z][A-Za-z0-9+.-]*://)[^/@\s]+@""")

    // https://panel.example.com/<subscription token>  ->  https://panel.example.com/***
    private val urlTokenRegex = Regex("""(https?://[^/\s]+/)[^\s]+""")

    // "private_key": "..." and friends, as printed inside a JSON config
    private val jsonSecretRegex = Regex(
        """(?i)("(?:private_key|privatekey|pre_shared_key|preshared_key|access_token|token|password|passwd|secret|uuid|id)"\s*:\s*")[^"]*(")"""
    )

    // private_key=... / access_token: ... in plain core output
    private val secretRegex = Regex(
        """(?i)(private[_-]?key|pre[_-]?shared[_-]?key|access[_-]?token|password|passwd|token|secret|uuid|authorization)\s*[:=]\s*[^\s,;"'}]+"""
    )

    // A bare UUID is a proxy credential in this app, wherever it is printed.
    private val uuidRegex = Regex(
        """(?i)\b[0-9a-f]{8}-[0-9a-f]{4}-[0-9a-f]{4}-[0-9a-f]{4}-[0-9a-f]{12}\b"""
    )

    // Bearer <token> outside an Authorization: line the rule above caught.
    private val bearerRegex = Regex("""(?i)\b(Bearer)\s+[A-Za-z0-9._~+/=-]+""")

    /**
     * Open the on-disk log, read back what previous processes wrote and
     * install the crash handler. Idempotent and safe from any thread; a
     * failure here (no files dir, unreadable log) leaves the in-memory log
     * working and is itself recorded in it.
     */
    fun init(context: Context) {
        runCatching {
            synchronized(lock) {
                if (logFile == null) {
                    val dir = File(context.applicationContext.filesDir, LOG_DIR)
                    if (dir.isDirectory || dir.mkdirs()) {
                        val file = File(dir, LOG_NAME)
                        val fromDisk = readEntries(File(dir, ROTATED_NAME)) + readEntries(file)
                        // Anything logged before init is newer than the disk
                        // and is written out now, in the order it happened.
                        val pending = _entries.value
                        logFile = file
                        pending.forEach { appendLocked(it) }
                        _entries.value = (fromDisk + pending).takeLast(MAX_ENTRIES)
                    }
                }
                installCrashHandlerLocked()
                recordPreviousExitsLocked(context.applicationContext)
            }
        }.onFailure { err ->
            // Not through log(): if init failed halfway, the plain in-memory
            // append below is the part that must still work.
            runCatching {
                synchronized(lock) {
                    _entries.value = (_entries.value + LogEntry(
                        now(), "LogBus", "ERROR",
                        "Persistent log unavailable, memory only: ${err.javaClass.simpleName}"
                    )).takeLast(MAX_ENTRIES)
                }
            }
        }
    }

    fun log(tag: String, message: String, level: String = "INFO") {
        // Guarded end to end: a logger that can throw into a core's output
        // pump, a service callback or the crash handler is a crash source.
        runCatching {
            val clean = redact(message).let {
                if (it.length <= MAX_MESSAGE_CHARS) it
                else it.take(MAX_MESSAGE_CHARS) + "\n[truncated ${it.length - MAX_MESSAGE_CHARS} chars]"
            }
            val entry = LogEntry(
                timestamp = now(),
                tag = tag.replace(Regex("\\s+"), " ").trim().ifBlank { "App" }.take(48),
                level = level.uppercase(Locale.US).ifBlank { "INFO" },
                message = clean
            )
            synchronized(lock) {
                _entries.value = (_entries.value + entry).takeLast(MAX_ENTRIES)
                appendLocked(entry)
            }
        }
    }

    /** The user's explicit clear: memory and both files, nothing else erases. */
    fun clear() {
        runCatching {
            synchronized(lock) {
                _entries.value = emptyList()
                logFile?.let { file ->
                    runCatching { file.delete() }
                    runCatching { File(file.parentFile, ROTATED_NAME).delete() }
                }
            }
        }
    }

    fun redact(raw: String): String {
        return raw
            .replace(uriUserInfoRegex, "$1***@")
            .replace(urlTokenRegex, "$1***")
            .replace(jsonSecretRegex, "$1***$2")
            .replace(secretRegex, "$1=***")
            .replace(bearerRegex, "$1 ***")
            .replace(uuidRegex, "***")
    }

    private fun now(): String =
        SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS", Locale.US).format(Date())

    /**
     * Write one entry and close the file again. Deliberately not a kept-open
     * buffered writer: the line that matters most is the last one before a
     * native crash, and a closed file has it, a buffer may not. Log volume
     * here is lines, not packets, so the open/close cost is not the issue.
     * Caller holds [lock].
     */
    private fun appendLocked(entry: LogEntry) {
        val file = logFile ?: return
        runCatching {
            if (file.length() >= MAX_FILE_BYTES) {
                val rotated = File(file.parentFile, ROTATED_NAME)
                runCatching { rotated.delete() }
                if (!file.renameTo(rotated)) runCatching { file.delete() }
            }
            FileOutputStream(file, true).use { out ->
                out.write(encode(entry).toByteArray(Charsets.UTF_8))
                out.write('\n'.code)
            }
        }
    }

    // One physical line per entry: tab-separated, with backslash, tab, CR
    // and LF escaped inside fields. No JSON dependency in this module and
    // no field can forge a second entry, whatever a core prints.
    private fun encode(entry: LogEntry): String =
        listOf(entry.timestamp, entry.level, entry.tag, entry.message)
            .joinToString("\t") { field ->
                field.replace("\\", "\\\\")
                    .replace("\t", "\\t")
                    .replace("\r", "\\r")
                    .replace("\n", "\\n")
            }

    private fun decode(line: String): LogEntry? {
        val fields = line.split("\t")
        if (fields.size != 4) return null
        fun unescape(field: String): String {
            val out = StringBuilder(field.length)
            var i = 0
            while (i < field.length) {
                val c = field[i]
                if (c == '\\' && i + 1 < field.length) {
                    when (field[i + 1]) {
                        't' -> { out.append('\t'); i += 2 }
                        'r' -> { out.append('\r'); i += 2 }
                        'n' -> { out.append('\n'); i += 2 }
                        '\\' -> { out.append('\\'); i += 2 }
                        else -> { out.append(c); i++ }
                    }
                } else {
                    out.append(c); i++
                }
            }
            return out.toString()
        }
        return LogEntry(
            timestamp = unescape(fields[0]),
            level = unescape(fields[1]),
            tag = unescape(fields[2]),
            // Redacted again on the way in: a file written by an older build
            // with weaker rules must not resurrect a secret into the UI.
            message = redact(unescape(fields[3]))
        )
    }

    private fun readEntries(file: File): List<LogEntry> = runCatching {
        if (!file.isFile || file.length() == 0L) emptyList()
        else file.readLines(Charsets.UTF_8).mapNotNull { decode(it) }
    }.getOrDefault(emptyList())

    private var exitsRecorded = false

    /**
     * Why the previous process died, from the system itself (API 30+
     * ApplicationExitInfo). This is the one witness a native crash, an ANR,
     * a foreground-service timeout or a low-memory kill cannot erase: the
     * uncaught handler below only sees Kotlin throwables, and a SIGSEGV in a
     * .so leaves nothing but the stage line before it. New exits since the
     * last recorded timestamp land in the persistent log once, so the next
     * start after a crash says what killed the app instead of guessing.
     * Caller holds [lock]; log() re-enters it on this thread.
     */
    private fun recordPreviousExitsLocked(context: Context) {
        if (exitsRecorded || Build.VERSION.SDK_INT < Build.VERSION_CODES.R) return
        exitsRecorded = true
        runCatching {
            val manager = context.getSystemService(ActivityManager::class.java) ?: return
            val exits = manager.getHistoricalProcessExitReasons(context.packageName, 0, 8)
                .sortedBy { it.timestamp }
            if (exits.isEmpty()) return
            val marker = logFile?.parentFile?.let { File(it, "last-exit.txt") }
            val seen = marker?.let { runCatching { it.readText().trim().toLongOrNull() }.getOrNull() }
            // First run with this code: only the newest exit, not the whole
            // history of an older build.
            val fresh = if (seen == null) exits.takeLast(1)
            else exits.filter { it.timestamp > seen }
            for (exit in fresh) {
                val reason = when (exit.reason) {
                    ApplicationExitInfo.REASON_CRASH -> "crash"
                    ApplicationExitInfo.REASON_CRASH_NATIVE -> "native crash"
                    ApplicationExitInfo.REASON_ANR -> "ANR"
                    ApplicationExitInfo.REASON_LOW_MEMORY -> "low memory"
                    ApplicationExitInfo.REASON_EXCESSIVE_RESOURCE_USAGE -> "excessive resource use"
                    ApplicationExitInfo.REASON_INITIALIZATION_FAILURE -> "initialisation failure"
                    ApplicationExitInfo.REASON_PERMISSION_CHANGE -> "permission change"
                    ApplicationExitInfo.REASON_USER_REQUESTED -> "user requested"
                    ApplicationExitInfo.REASON_USER_STOPPED -> "user stopped"
                    ApplicationExitInfo.REASON_SIGNALED -> "signaled"
                    ApplicationExitInfo.REASON_DEPENDENCY_DIED -> "dependency died"
                    ApplicationExitInfo.REASON_OTHER -> "other"
                    else -> "reason ${exit.reason}"
                }
                val alarming = exit.reason == ApplicationExitInfo.REASON_CRASH ||
                    exit.reason == ApplicationExitInfo.REASON_CRASH_NATIVE ||
                    exit.reason == ApplicationExitInfo.REASON_ANR ||
                    exit.reason == ApplicationExitInfo.REASON_INITIALIZATION_FAILURE
                log(
                    "Exit",
                    "Previous process ended: $reason (status=${exit.status}, " +
                        "at=${SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.US).format(Date(exit.timestamp))}" +
                        (exit.description?.takeIf { it.isNotBlank() }?.let { ", $it" } ?: "") + ").",
                    if (alarming) "ERROR" else "INFO"
                )
            }
            marker?.let { runCatching { it.writeText(exits.last().timestamp.toString()) } }
        }
    }

    /** Caller holds [lock]. Installed once; chains to the previous handler. */
    private fun installCrashHandlerLocked() {
        if (crashHandlerInstalled) return
        crashHandlerInstalled = true
        val previous = Thread.getDefaultUncaughtExceptionHandler()
        Thread.setDefaultUncaughtExceptionHandler { thread, throwable ->
            // First the record, then the death the system expected. log()
            // is guarded and synchronous, so the line is on disk (file
            // closed) before the previous handler kills the process.
            runCatching {
                log(
                    "Crash",
                    "Uncaught ${throwable.javaClass.name} on thread ${thread.name}: " +
                        "${throwable.message}\n${throwable.stackTraceToString()}",
                    "ERROR"
                )
            }
            if (previous != null) {
                previous.uncaughtException(thread, throwable)
            } else {
                // No system handler to chain to (not an Android app process
                // state we expect): still die, never limp on corrupted.
                Runtime.getRuntime().halt(10)
            }
        }
    }
}
