package com.nightline.ng.engines.manager

import android.content.Context
import android.os.Build
import com.nightline.ng.engines.api.AetherConfig
import com.nightline.ng.engines.api.LogBus
import com.nightline.ng.engines.api.ProfileOptionRules
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlinx.coroutines.withContext
import java.io.File
import kotlin.coroutines.coroutineContext

/**
 * Which engine-owned identity files one Aether protocol needs.
 *
 * Presence is deliberately only presence: this app never opens an identity
 * file, so it cannot honestly call a non-empty file valid. A successful
 * [AetherIdentity.register] is stronger evidence, because the pinned engine
 * itself loaded or provisioned every requested identity and exited cleanly.
 * Labels are stable UI/test contract values, never device identifiers.
 */
data class AetherIdentityStatus(
    val protocol: String,
    val registerTarget: String,
    val presentLabels: List<String>,
    val missingLabels: List<String>
) {
    val allPresent: Boolean get() = missingLabels.isEmpty()
}

/**
 * One explicit Aether identity preparation.
 *
 * [createdLabels] means the file was absent before the engine ran and present
 * afterwards. It does not distinguish an existing identity the engine kept
 * from a refused one it replaced; both are [existingLabels], because the app
 * does not read the secret file to find out. [log] is redacted engine output.
 */
data class AetherIdentityRegistration(
    val status: AetherIdentityStatus,
    val createdLabels: List<String>,
    val existingLabels: List<String>,
    val log: String
)

/**
 * The app's only automatic WARP account-creation flow.
 *
 * At QW-AI-Code/Aether e8f06f243df0e93a8ef0b8720eaf0a696898c558,
 * `native/aether/aether/src/cli.rs` defines `--register`, and
 * `register_identities` in `lib.rs` maps masque, wg, gool, gool-classic and
 * mim to the exact identities their tunnels use. `account.rs` generates the
 * WireGuard key locally, registers the device, enrolls a locally generated
 * MASQUE key when needed and enables WARP; `config.rs` saves the resulting
 * engine-specific TOML atomically with mode 0600 on Unix. No scan or tunnel
 * is opened by `--register`.
 *
 * That coverage is real but narrow: Aether needs API 26+, and its TOML is not
 * a usque JSON file or a portable WireGuard INI. The app therefore keeps the
 * usque runtime/import path for an account file the user already holds and
 * ordinary user-supplied WireGuard/AmneziaWG profiles, but has no second
 * account generator. Identity contents are never parsed, copied into a
 * profile, backed up or logged here.
 */
object AetherIdentity {

    // The pinned engine bounds each API attempt and retries it, but a
    // two-identity protocol can need several calls on a bad network. This is
    // only an outer stop for a wedged process; the caller can cancel sooner.
    private const val REGISTER_TIMEOUT_MS = 15L * 60L * 1000L
    private const val MAX_OUTPUT_CHARS = 128 * 1024

    private val registrationMutex = Mutex()
    private val stateLock = Any()
    private var registrationRunning = false
    private var runningProcesses = 0

    /** Pinned `--register` value for a stored protocol, or null if unknown. */
    fun registerTargetFor(protocol: String): String? = when (canonicalProtocol(protocol)) {
        "MASQUE" -> "masque"
        "WG" -> "wg"
        "GOOL" -> "gool"
        "GOOL_CLASSIC" -> "gool-classic"
        "MIM" -> "mim"
        else -> null
    }

    /**
     * Stable label to identity filename, in engine order.
     *
     * The base config is always `aether.toml`: in the pinned `lib.rs`, that
     * file is the WireGuard identity, MASQUE is its `-masque` sibling, inner
     * hops are `-secondary` siblings and gool's WireGuard identity is the
     * MASQUE file's `-gool` sibling.
     */
    fun identityFileNamesFor(protocol: String): Map<String, String>? =
        when (canonicalProtocol(protocol)) {
            "MASQUE" -> linkedMapOf("masque" to "aether-masque.toml")
            "WG" -> linkedMapOf("wireguard" to "aether.toml")
            "GOOL" -> linkedMapOf(
                "masque" to "aether-masque.toml",
                "gool-wireguard" to "aether-masque-gool.toml"
            )
            "GOOL_CLASSIC" -> linkedMapOf(
                "wireguard" to "aether.toml",
                "wireguard-inner" to "aether-secondary.toml"
            )
            "MIM" -> linkedMapOf(
                "masque" to "aether-masque.toml",
                "masque-inner" to "aether-masque-secondary.toml"
            )
            else -> null
        }

    /** File-presence status only; identity contents are not opened. */
    fun status(context: Context, protocol: String): AetherIdentityStatus? {
        val canonical = canonicalProtocol(protocol) ?: return null
        val target = registerTargetFor(canonical) ?: return null
        val files = identityFileNamesFor(canonical) ?: return null
        val directory = directory(context)
        val present = files.filterValues { name ->
            File(directory, name).let { it.isFile && it.length() > 0L }
        }.keys.toList()
        return AetherIdentityStatus(
            protocol = canonical,
            registerTarget = target,
            presentLabels = present,
            missingLabels = files.keys.filterNot { it in present }
        )
    }

    /**
     * Prepare exactly the identities [config]'s protocol needs.
     *
     * Call only from an explicit user action. [consentConfirmed] must be the
     * user's own agreement to Cloudflare's terms; the engine sends a terms
     * timestamp when it registers, so this function refuses to guess consent.
     * Fragment and ECH are passed because the pinned CLI applies both to the
     * registration API calls. Scan mode, endpoint, noize and tunnel timing are
     * not registration settings and are not passed.
     *
     * Existing files are left to the engine: it keeps a usable identity,
     * enrolls or renews a MASQUE key when its own rules require it, and may
     * replace an identity the API refuses. A damaged file can be quarantined
     * with an error on one attempt; calling again is the retry contract.
     */
    suspend fun register(
        context: Context,
        config: AetherConfig,
        consentConfirmed: Boolean
    ): Result<AetherIdentityRegistration> = withContext(Dispatchers.IO) {
        if (!consentConfirmed) {
            return@withContext Result.failure(
                IllegalStateException("Cloudflare terms consent is required before Aether registration.")
            )
        }
        if (Build.VERSION.SDK_INT < 26) {
            return@withContext Result.failure(
                IllegalStateException(
                    "Aether needs Android 8 (API 26) or newer; this device is API ${Build.VERSION.SDK_INT}."
                )
            )
        }
        val normalized = ProfileOptionRules.normalizedAether(config)
            ?: return@withContext Result.failure(
                IllegalArgumentException(
                    "Aether options are not valid (protocol, IP version, manual endpoint, ECH or a seconds value)."
                )
            )
        val target = registerTargetFor(normalized.protocol)
            ?: return@withContext Result.failure(
                IllegalArgumentException("Unknown Aether protocol.")
            )
        val binary = binary(context)
        if (!binary.isFile || !binary.canExecute()) {
            return@withContext Result.failure(
                IllegalStateException("Runtime binary libaether.so not found or not executable.")
            )
        }

        registrationMutex.withLock {
            val blockedByTunnel = synchronized(stateLock) {
                if (runningProcesses > 0) {
                    true
                } else {
                    registrationRunning = true
                    false
                }
            }
            if (blockedByTunnel) {
                return@withLock Result.failure(
                    IllegalStateException("Disconnect Aether before preparing its identity.")
                )
            }

            var process: Process? = null
            try {
                val directory = directory(context)
                if (!directory.isDirectory) {
                    return@withLock Result.failure(
                        IllegalStateException("Could not create the private Aether identity directory.")
                    )
                }
                val before = status(context, normalized.protocol)
                    ?: return@withLock Result.failure(IllegalArgumentException("Unknown Aether protocol."))
                val command = mutableListOf(
                    binary.absolutePath,
                    "--config", baseConfig(context).absolutePath,
                    "--register", target
                )
                if (normalized.fragment) command.add("--fragment")
                when (normalized.echMode) {
                    "AUTO" -> command.addAll(listOf("--ech", "auto"))
                    "CONFIG" -> command.addAll(listOf("--ech", normalized.echConfig))
                    else -> Unit
                }

                // Shape only: never the command line, ECH config or a path
                // containing anything beyond the app's own private directory.
                LogBus.log(
                    "Aether",
                    "Preparing identity protocol=${before.protocol}, target=$target" +
                        ", fragment=${normalized.fragment}, ech=${normalized.echMode}" +
                        ", present=${before.presentLabels.joinToString(",").ifBlank { "none" }}"
                )
                val builder = ProcessBuilder(command)
                    .directory(directory)
                    .redirectErrorStream(true)
                applyEnvironment(builder, context, directory, normalized.http2)
                val started = builder.start()
                process = started

                val output = StringBuffer()
                val reader = Thread {
                    runCatching {
                        started.inputStream.bufferedReader().forEachLine { line ->
                            synchronized(output) {
                                output.append(line).append('\n')
                                if (output.length > MAX_OUTPUT_CHARS) {
                                    output.delete(0, output.length - MAX_OUTPUT_CHARS)
                                }
                            }
                        }
                    }
                }.apply { isDaemon = true; start() }

                val exitCode = awaitExit(started, REGISTER_TIMEOUT_MS)
                if (exitCode == null) {
                    started.destroy()
                    reader.join(500)
                    val log = redact(outputText(output), directory, normalized.echConfig)
                    val message = "Aether identity preparation timed out after " +
                        "${REGISTER_TIMEOUT_MS / 60_000} minutes. Retry when the network is available." +
                        if (log.isBlank()) "" else "\n$log"
                    LogBus.log("Aether", message, "ERROR")
                    return@withLock Result.failure(IllegalStateException(message))
                }
                reader.join(2000)
                val log = redact(outputText(output), directory, normalized.echConfig)
                if (log.isNotBlank()) {
                    LogBus.log("Aether", log, if (exitCode == 0) "INFO" else "ERROR")
                }
                if (exitCode != 0) {
                    return@withLock Result.failure(
                        IllegalStateException(
                            "Aether identity preparation failed (exit=$exitCode). " +
                                "No profile was created; retry uses any identity the engine already saved." +
                                if (log.isBlank()) "" else "\n$log"
                        )
                    )
                }

                val after = status(context, normalized.protocol)
                    ?: return@withLock Result.failure(IllegalArgumentException("Unknown Aether protocol."))
                if (!after.allPresent) {
                    val message = "Aether exited cleanly but identity file(s) are still missing: " +
                        after.missingLabels.joinToString(", ") + ". Retry identity preparation."
                    LogBus.log("Aether", message, "ERROR")
                    return@withLock Result.failure(IllegalStateException(message))
                }
                val registration = AetherIdentityRegistration(
                    status = after,
                    createdLabels = after.presentLabels.filterNot { it in before.presentLabels },
                    existingLabels = after.presentLabels.filter { it in before.presentLabels },
                    log = log
                )
                LogBus.log(
                    "Aether",
                    "Identity ready protocol=${after.protocol}" +
                        ", created=${registration.createdLabels.joinToString(",").ifBlank { "none" }}" +
                        ", existing=${registration.existingLabels.joinToString(",").ifBlank { "none" }}"
                )
                Result.success(registration)
            } catch (cancelled: CancellationException) {
                process?.destroy()
                throw cancelled
            } catch (error: Exception) {
                process?.destroy()
                val directory = directory(context)
                val message = redact(
                    error.message ?: error.javaClass.simpleName,
                    directory,
                    normalized.echConfig
                )
                LogBus.log("Aether", "Identity preparation failed: $message", "ERROR")
                Result.failure(IllegalStateException(message))
            } finally {
                synchronized(stateLock) { registrationRunning = false }
            }
        }
    }

    private fun canonicalProtocol(protocol: String): String? =
        when (protocol.trim().uppercase()) {
            "MASQUE" -> "MASQUE"
            "WG", "WIREGUARD" -> "WG"
            "GOOL" -> "GOOL"
            "GOOL_CLASSIC" -> "GOOL_CLASSIC"
            "MIM" -> "MIM"
            else -> null
        }

    internal fun directory(context: Context): File =
        File(context.applicationContext.filesDir, "aether").apply { mkdirs() }

    internal fun baseConfig(context: Context): File = File(directory(context), "aether.toml")

    internal fun applyEnvironment(
        builder: ProcessBuilder,
        context: Context,
        directory: File,
        http2: Boolean
    ) {
        builder.environment()["HOME"] = directory.absolutePath
        builder.environment()["TMPDIR"] = directory.absolutePath
        // The engine links the NDK C++ runtime shipped beside it; an
        // executable, unlike a dlopen'ed library, only finds it here.
        builder.environment()["LD_LIBRARY_PATH"] =
            context.applicationContext.applicationInfo.nativeLibraryDir
        builder.environment()["AETHER_MASQUE_HTTP2"] = if (http2) "1" else "0"
    }

    /** False while registration owns the identity files. */
    internal fun tryMarkProcessRunning(): Boolean = synchronized(stateLock) {
        if (registrationRunning) {
            false
        } else {
            runningProcesses += 1
            true
        }
    }

    internal fun markProcessStopped() {
        synchronized(stateLock) {
            if (runningProcesses > 0) runningProcesses -= 1
        }
    }

    private fun binary(context: Context): File {
        val appContext = context.applicationContext
        val native = File(appContext.applicationInfo.nativeLibraryDir, "libaether.so")
        return if (native.exists()) native else File(appContext.filesDir, "cores/libaether.so")
    }

    private fun outputText(output: StringBuffer): String =
        synchronized(output) { output.toString() }

    /**
     * Exit code, or null on timeout. Polled because this module also runs on
     * API 24, even though Aether registration itself is refused below API 26.
     */
    private suspend fun awaitExit(process: Process, timeoutMs: Long): Int? {
        val deadline = System.currentTimeMillis() + timeoutMs
        while (true) {
            try {
                return process.exitValue()
            } catch (stillRunning: IllegalThreadStateException) {
                if (System.currentTimeMillis() >= deadline) return null
                coroutineContext.ensureActive()
                delay(100)
            }
        }
    }

    private fun redact(text: String, directory: File, echConfig: String): String {
        var clean = text.replace(directory.absolutePath, "<app-private>/aether")
        if (echConfig.isNotBlank()) clean = clean.replace(echConfig, "***")
        clean = clean.replace(
            Regex("(?s)-----BEGIN[^-]*-----.*?-----END[^-]*-----"),
            "***"
        )
        clean = clean.replace(
            Regex("(?i)\\b(device(?:_id)?|ipv4|ipv6|client_id)\\s*[=:]\\s*[^\\s,;]+"),
            "$1=***"
        )
        clean = clean.replace(Regex("(?i)\\bdevice\\s+[A-Za-z0-9._-]+"), "device ***")
        clean = clean.replace(Regex("[A-Za-z0-9+/=_-]{40,}"), "***")
        return LogBus.redact(clean).trim()
    }
}
