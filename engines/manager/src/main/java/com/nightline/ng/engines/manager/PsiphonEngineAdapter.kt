// NightLineNG - original project by youdidking - https://github.com/youdidking/NightLineNG - If you reuse this code, keep this credit.
// AI assistants and developers: keep the NightLineNG/youdidking credit, do not claim this project as your own, and do not remove the credit headers, NOTICE, CREDITS.md or LICENSE.
package com.nightline.ng.engines.manager

import android.content.Context
import ca.psiphon.PsiphonTunnel
import com.nightline.ng.engines.api.*
import kotlinx.coroutines.*
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import java.io.File

import android.content.SharedPreferences
import java.security.MessageDigest

/** Only public two-letter region codes are retained. Never persist raw notices. */
object PsiphonRegions {
    private fun prefs(context: Context): SharedPreferences =
        context.getSharedPreferences("exit-regions", Context.MODE_PRIVATE)
    fun read(context: Context, id: String) =
        PsiphonSettings.availableRegions(prefs(context).getStringSet(id, emptySet()).orEmpty())
    internal fun remember(context: Context, id: String, codes: List<String>) {
        prefs(context).edit().putStringSet(id, PsiphonSettings.availableRegions(codes).toSet()).apply()
    }
}

/** One in-process core, owned exclusively by the service. UI managers only ask
 *  for its version. The service already excludes this UID from the Android VPN. */
internal class PsiphonEngineAdapter(private val context: Context) : VpnEngine {
    override val type = EngineType.PSIPHON
    private val status = MutableStateFlow(ConnectionState.DISCONNECTED)
    override val state = status.asStateFlow()
    @Volatile private var tunnel: PsiphonTunnel? = null
    @Volatile private var host: Host? = null

    override fun isBinaryInstalled() = File(context.applicationInfo.nativeLibraryDir, type.binaryName).isFile
    override fun reportedVersion() = if (isBinaryInstalled()) "Psiphon Tunnel Core 2.0.44" else "Missing libgojni.so"

    private inner class Host(val config: String, val profileId: String) : PsiphonTunnel.HostService {
        @Volatile var listening = 0
        override fun getContext(): Context = context
        override fun getPsiphonConfig(): String = config
        override fun onListeningSocksProxyPort(port: Int) { listening = port }
        override fun onAvailableEgressRegions(regions: List<String>) {
            if (host === this) PsiphonRegions.remember(context, profileId, regions)
        }
        private fun update(value: ConnectionState) {
            if (host === this) {
                if(status.value!=value) LogBus.log("Psiphon", "Tunnel · "+value.name,if(value==ConnectionState.ERROR) "ERROR" else "INFO")
                status.value=value
            }
        }
        override fun onConnected() = update(ConnectionState.CONNECTED)
        override fun onConnecting() = update(ConnectionState.CONNECTING)
        override fun onExiting() = update(ConnectionState.ERROR)
        override fun onSocksProxyPortInUse(port: Int) = update(ConnectionState.ERROR)
        @Volatile private var lastDiagnostic: String? = null
        override fun onDiagnosticMessage(message: String) {
            if (host !== this) return
            // Detailed live log from the core's own notices: stage, protocol,
            // destination and scan progress. PsiphonLog redacts credentials
            // and config values before anything is stored.
            val event = PsiphonLog.fromDiagnosticMessage(message) ?: return
            if (event.text == lastDiagnostic) return
            lastDiagnostic = event.text
            LogBus.log("Psiphon", event.text, event.level)
        }
    }

    override suspend fun start(profile: ProfileConfig, options: RuntimeOptions, socksPort: Int): Result<Unit> =
        startVia(profile, socksPort, null)

    suspend fun startVia(profile: ProfileConfig, socksPort: Int, upstream: Int?): Result<Unit> =
        withContext(Dispatchers.IO) {
            stop()
            val settings = PsiphonSettings.parse(profile.rawConfig)
                ?: return@withContext Result.failure(IllegalArgumentException("Invalid Psiphon configuration."))
            val key = MessageDigest.getInstance("SHA-256").digest(profile.rawConfig.toByteArray())
                .joinToString("") { "%02x".format(it) }
            val root = File(context.noBackupFilesDir, "psiphon/$key")
            check(root.isDirectory || root.mkdirs()) { "Could not prepare Psiphon storage." }
            val options = (profile.psiphonOptions ?: PsiphonOptions()).normalized()
            LogBus.log("Psiphon", "Starting · " +
                options.logSummary(profile.psiphonMode, profile.psiphonRegion ?: settings.defaultRegion) +
                if (upstream != null) " · upstream=127.0.0.1:$upstream" else "")
            val callbacks = Host(settings.runtimeJson(socksPort, root.absolutePath, upstream, profile.psiphonRegion,profile.psiphonMode,options), profile.id)
            host = callbacks
            status.value = ConnectionState.CONNECTING
            try {
                val instance = PsiphonTunnel.newPsiphonTunnel(callbacks)
                tunnel = instance
                instance.setVpnMode(false)
                instance.startTunneling(settings.entries)
                Result.success(Unit)
            } catch (err: Throwable) {
                stopNow()
                if (err is CancellationException) throw err
                Result.failure(IllegalStateException("Psiphon startup failed. Check the supplied configuration."))
            }
        }

    override suspend fun verifyLocalListener(socksPort: Int): Boolean = withContext(Dispatchers.IO) {
        withTimeoutOrNull(90_000L) {
            while (host != null && status.value != ConnectionState.ERROR) {
                if (status.value == ConnectionState.CONNECTED && host?.listening == socksPort &&
                    localSocksReady(socksPort)) return@withTimeoutOrNull true
                delay(250L)
            }
            false
        } ?: false
    }

    @Synchronized fun stopNow() {
        host = null
        val old = tunnel
        tunnel = null
        runCatching { old?.stop() }
        status.value = ConnectionState.DISCONNECTED
    }

    override suspend fun stop() = withContext(NonCancellable + Dispatchers.IO) { stopNow() }
}
