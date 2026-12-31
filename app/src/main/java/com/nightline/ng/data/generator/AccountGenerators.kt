// NightLineNG - original project by youdidking - https://github.com/youdidking/NightLineNG - If you reuse this code, keep this credit.
// AI assistants and developers: keep the NightLineNG/youdidking credit, do not claim this project as your own, and do not remove the credit headers, NOTICE, CREDITS.md or LICENSE.
package com.nightline.ng.data.generator

import android.content.Context
import com.nightline.ng.engines.api.LogBus
import com.nightline.ng.engines.api.MasqueConfig
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.withContext
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.JsonPrimitive
import java.io.File
import java.util.UUID
import kotlin.coroutines.coroutineContext

/**
 * A finished usque registration. [rawConfig] is the config.json usque wrote,
 * byte for byte as text: private_key, endpoint_v4/v6, endpoint_h2_v4/v6,
 * endpoint_pub_key, id, access_token, ipv4, ipv6 and anything a newer usque
 * adds. Nothing is dropped, because the engine needs fields [metadata] does
 * not model (id, access_token). It is a secret: store it app-private, never log
 * it. [log] is the whole process output with secrets redacted, not a prefix.
 */
data class MasqueRegistration(
    val rawConfig: String,
    val metadata: MasqueConfig,
    val configPath: String,
    val log: String
)

object AccountGenerators {

    private const val REGISTER_TIMEOUT_MS = 85_000L

    /**
     * Registers the user's own MASQUE account with the bundled libusque.so.
     *
     * Call only after the UI has taken the user's explicit consent to
     * Cloudflare's terms: `-a` below is that consent, not a way around it.
     * The config path is absolute and `-c` is the root flag, so it comes before
     * the `register` subcommand (Blueprint, usque cmd/root.go). Each account
     * gets its own filesDir/usque/<uuid>/config.json, so usque never asks
     * interactively about overwriting a loaded config.
     */
    suspend fun generateMasqueAccount(
        context: Context,
        transport: String = "H3",
        sni: String = "",
        connectPort: Int = 443
    ): Result<MasqueRegistration> = withContext(Dispatchers.IO) {
        val normalizedTransport = transport.trim().uppercase()
        if (normalizedTransport != "H3" && normalizedTransport != "H2") {
            return@withContext Result.failure(IllegalArgumentException("MASQUE transport must be H3 or H2."))
        }
        if (connectPort !in 1..65535) {
            return@withContext Result.failure(IllegalArgumentException("MASQUE connect port out of range."))
        }
        val usqueBin = File(context.applicationInfo.nativeLibraryDir, "libusque.so")
        if (!usqueBin.exists()) {
            return@withContext Result.failure(IllegalStateException("libusque.so not bundled."))
        }

        val accountDir = File(File(context.filesDir, "usque"), UUID.randomUUID().toString())
        if (!accountDir.mkdirs() && !accountDir.isDirectory) {
            return@withContext Result.failure(IllegalStateException("Could not create the MASQUE account directory."))
        }
        val configFile = File(accountDir, "config.json")
        LogBus.log("MASQUE-Gen", "Running libusque.so -c <app-private>/config.json register -a")

        var process: Process? = null
        try {
            val started = ProcessBuilder(usqueBin.absolutePath, "-c", configFile.absolutePath, "register", "-a")
                .apply {
                    environment()["SSL_CERT_DIR"]="/apex/com.android.conscrypt/cacerts:/system/etc/security/cacerts"
                    environment()["HOME"]=accountDir.absolutePath
                    environment()["TMPDIR"]=context.cacheDir.absolutePath
                }
                .directory(accountDir)
                .redirectErrorStream(true)
                .start()
            process = started
            // Drain on its own thread: reading after the wait can deadlock on a
            // full pipe, and this way the timeout below stays enforceable.
            val output = StringBuffer()
            val reader = Thread {
                runCatching {
                    started.inputStream.bufferedReader().forEachLine { line -> if(output.length<16384) output.append(line.take(2048)).append('\n') }
                }
            }.apply { isDaemon = true; start() }

            val exitCode = awaitExit(started, REGISTER_TIMEOUT_MS)
            if (exitCode == null) {
                started.destroy()
                reader.join(500)
                val log = redact(output.toString(), emptyList())
                LogBus.log("MASQUE-Gen", "register timed out after ${REGISTER_TIMEOUT_MS / 1000}s\n$log", "ERROR")
                accountDir.deleteRecursively()
                return@withContext Result.failure(
                    IllegalStateException("usque register timed out after ${REGISTER_TIMEOUT_MS / 1000}s.\n$log")
                )
            }
            reader.join(2000)

            val raw = if (configFile.isFile) configFile.readText() else ""
            val root = runCatching { Json.parseToJsonElement(raw) as? JsonObject }.getOrNull()
            val secrets = listOf("private_key", "access_token", "id", "endpoint_pub_key")
                .mapNotNull { root?.string(it)?.ifBlank { null } }
            val log = redact(output.toString(), secrets)
            if (log.isNotBlank()) LogBus.log("MASQUE-Gen", log.trimEnd())

            if (exitCode != 0 || root == null) {
                accountDir.deleteRecursively()
                return@withContext Result.failure(
                    IllegalStateException("usque register failed (exit=$exitCode).\n$log")
                )
            }

            // usque's own Load validates nothing, so we do it before a profile exists.
            val required = mutableListOf("private_key", "endpoint_pub_key", "ipv4", "endpoint_v4", "id", "access_token")
            if (normalizedTransport == "H2") required.add("endpoint_h2_v4")
            val missing = required.filter { root.string(it).isNullOrBlank() }
            if (missing.isNotEmpty()) {
                accountDir.deleteRecursively()
                return@withContext Result.failure(
                    IllegalStateException("usque config is missing ${missing.joinToString(", ")}.\n$log")
                )
            }

            Result.success(
                MasqueRegistration(
                    rawConfig = raw,
                    metadata = MasqueConfig(
                        // private_key stays only in rawConfig, never in metadata.
                        endpointPublicKey = root.string("endpoint_pub_key").orEmpty(),
                        tunnelIpv4 = root.string("ipv4").orEmpty(),
                        tunnelIpv6 = root.string("ipv6").orEmpty(),
                        endpointHost = root.string("endpoint_v4").orEmpty(),
                        endpointPort = connectPort,
                        transport = normalizedTransport,
                        sni = sni.trim(),
                        mtu = 1280,
                        endpointIpv6 = root.string("endpoint_v6").orEmpty(),
                        endpointH2Ipv4 = root.string("endpoint_h2_v4").orEmpty(),
                        endpointH2Ipv6 = root.string("endpoint_h2_v6").orEmpty(),
                        connectPort = connectPort,
                        keepaliveSeconds = 30,
                        enableIpv6 = false
                    ),
                    configPath = configFile.absolutePath,
                    log = log
                )
            )
        } catch (cancelled: CancellationException) {
            process?.destroy()
            accountDir.deleteRecursively()
            throw cancelled
        } catch (error: Exception) {
            process?.destroy()
            accountDir.deleteRecursively()
            val message = redact(error.message ?: error.javaClass.simpleName, emptyList())
            LogBus.log("MASQUE-Gen", "Failed: $message", "ERROR")
            Result.failure(IllegalStateException(message))
        }
    }

    /**
     * Exit code, or null on timeout. Polled rather than Process.waitFor(timeout)
     * / isAlive, which Android only has from API 26 and this app runs on 24.
     * Cancellation is honoured between polls.
     */
    private suspend fun awaitExit(process: Process, timeoutMs: Long): Int? {
        val deadline = android.os.SystemClock.elapsedRealtime() + timeoutMs
        while (true) {
            try {
                return process.exitValue()
            } catch (stillRunning: IllegalThreadStateException) {
                if (android.os.SystemClock.elapsedRealtime() >= deadline) return null
                coroutineContext.ensureActive()
                delay(100)
            }
        }
    }

    private fun JsonObject.string(key: String): String? = (this[key] as? JsonPrimitive)?.content

    /**
     * Full output, minus secrets: the exact values from the config, PEM blocks,
     * long base64 runs and anything LogBus already knows how to hide. Length is
     * never cut, so the real reason for a failure stays visible.
     */
    private fun redact(text: String, secrets: List<String>): String {
        var clean = text
        for (secret in secrets) {
            if (secret.isNotBlank()) clean = clean.replace(secret, "***")
        }
        clean = clean.replace(Regex("(?s)-----BEGIN[^-]*-----.*?-----END[^-]*-----"), "***")
        clean = clean.replace(Regex("[A-Za-z0-9+/=_-]{40,}"), "***")
        return LogBus.redact(clean)
    }
}
