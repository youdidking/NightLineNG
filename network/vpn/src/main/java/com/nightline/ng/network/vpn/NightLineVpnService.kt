package com.nightline.ng.network.vpn

import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Intent
import android.content.pm.ServiceInfo
import android.net.TrafficStats as AndroidTrafficStats
import android.net.VpnService
import android.os.Build
import android.os.ParcelFileDescriptor
import android.os.Process
import android.os.SystemClock
import androidx.core.app.NotificationCompat
import com.nightline.ng.engines.api.ConnectionState
import com.nightline.ng.engines.api.EngineType
import com.nightline.ng.engines.api.LogBus
import com.nightline.ng.engines.api.ProfileConfig
import com.nightline.ng.engines.api.ProfileKind
import com.nightline.ng.engines.api.RuntimeOptions
import com.nightline.ng.engines.api.TrafficStats
import com.nightline.ng.engines.manager.AmneziaWgUapi
import com.nightline.ng.engines.manager.MultiCoreEngineManager
import hev.htproxy.TProxyService
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.NonCancellable
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.cancel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlinx.coroutines.withContext
import kotlinx.serialization.decodeFromString
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.jsonObject
import kotlinx.serialization.json.jsonPrimitive
import java.io.File
import java.io.RandomAccessFile
import java.util.concurrent.atomic.AtomicInteger

/**
 * The one session service, and the only owner of session state.
 *
 * Two modes, never mixed in state, notification or log ([sessionMode]
 * says which, every stage line names it):
 *  - VPN: core on a loopback SOCKS port, then the Android TUN, then the
 *    bridge (hev by default, tun2socks only when picked) -- or AmneziaWG
 *    direct on the TUN fd, with no core and no bridge.
 *  - PROXY_ONLY: the core and its loopback ports only. No TUN, no routes,
 *    no VPN consent; apps not pointed at the port are not proxied.
 *
 * Order is deliberate and the opposite of v2rayNG's: there Xray is
 * in-process and the TUN comes first; here the core is a child process, so
 * its listener is verified BEFORE a TUN exists and a dead core can never
 * blackhole the device. Our own package is outside the TUN in every
 * per-app mode (disallowed, or absent from the allowed list), and the core
 * is a child with our UID, so the core's own sockets need no protect() and
 * no underlying-network callback: they dial the default network directly,
 * before and after a network change. AmneziaWG sockets are protect()ed
 * anyway, as Amnezia's GoBackend does. See docs/research-tunnel.md.
 *
 * Concurrency contract, the part 1.0.0 got wrong by omission:
 *  - Every start, stop and failure is one job under [sessionMutex], off the
 *    main thread. onStartCommand only posts the foreground notification,
 *    captures the request and queues it.
 *  - Every request carries a generation. A newer start or a stop cancels
 *    the connecting job and makes older generations stale; a stale job
 *    cleans up what it opened and never touches state, the notification
 *    or stopSelf.
 *  - Cancellation is honoured between stages and inside every wait; the
 *    blocking native calls themselves are not cancellable, so the stage
 *    after one re-checks the generation before anything is called up.
 *  - No stage throws out of the service. Expected refusals are
 *    [SessionFailure]; anything else, including Errors from a missing or
 *    misdeclared native library, is logged with its stack and becomes the
 *    session error. A native crash below Kotlin cannot be caught, which
 *    is why a stage line is logged (and on disk) BEFORE each native call.
 */
open class NightLineVpnService : VpnService() {

    private val serviceScope = CoroutineScope(SupervisorJob() + Dispatchers.IO)
    private val sessionMutex = Mutex()
    private val generation = AtomicInteger(0)
    private lateinit var engineManager: MultiCoreEngineManager

    // Session resources. Only touched under sessionMutex, except the
    // synchronous teardown in onDestroy, which runs when no job can be
    // trusted to run again.
    private var tunInterface: ParcelFileDescriptor? = null
    private var hevRunning = false
    private var hevLogOffset = 0L
    private var tun2SocksRunning = false
    private var awgHandle: Int? = null
    private var awgHandshakeLogged = false

    /** Set first in onDestroy; checked under [nativeGate] before any native
     *  start, so a session job that was mid-start when the service died can
     *  never hand a closed (and possibly reused) TUN fd to native code. */
    @Volatile private var destroyed = false
    private val nativeGate = Any()

    private var connectJob: Job? = null
    private var trafficJob: Job? = null
    private var watchdogJob: Job? = null
    private val json = Json { ignoreUnknownKeys = true }

    /** An expected, user-visible refusal; the message is the session error. */
    private class SessionFailure(message: String) : Exception(message)

    private data class StartRequest(
        val profileJson: String,
        val options: RuntimeOptions,
        val chainProfileJson: String?
    )

    companion object {
        const val ACTION_START = "com.nightline.ng.action.START_VPN"
        const val ACTION_STOP = "com.nightline.ng.action.STOP_VPN"
        const val EXTRA_PROFILE_JSON = "extra_profile_json"
        const val EXTRA_ROUTING_PRESET = "extra_routing_preset"
        const val EXTRA_MTU = "extra_mtu"
        const val EXTRA_FRAGMENT = "extra_fragment"

        /** RuntimeOptions as JSON. When present it wins over the legacy extras. */
        const val EXTRA_OPTIONS_JSON = "extra_options_json"

        /** Optional chain hop, a ProfileConfig as JSON. */
        const val EXTRA_CHAIN_PROFILE_JSON = "extra_chain_profile_json"

        /** App-private file holding the three JSON texts, for a profile too
         *  large for an Intent: Binder transactions cap near 1 MiB for the
         *  whole process, and a big raw JSON config in extras crashes the
         *  caller with TransactionTooLargeException before the service ever
         *  runs. Read once here, then deleted. */
        const val EXTRA_REQUEST_FILE = "extra_request_file"
        const val CHANNEL_ID = "nightline_vpn_channel"
        const val NOTIFICATION_ID = 1001

        const val MODE_VPN = "VPN"
        const val MODE_PROXY_ONLY = "PROXY_ONLY"

        private const val HISTORY_SIZE = 60

        // The TUN addresses v2rayNG's first interface option uses; the hev
        // config and the Builder must agree on them exactly.
        private const val TUN_IPV4 = "10.10.14.1"
        private const val TUN_IPV6 = "fc00::10:10:14:1"
        private const val MAPDNS_ADDRESS = "198.18.0.2"
        private const val FALLBACK_DNS = "1.1.1.1"

        private val _serviceState = MutableStateFlow(ConnectionState.DISCONNECTED)
        val serviceState: StateFlow<ConnectionState> = _serviceState.asStateFlow()

        /**
         * [MODE_VPN] or [MODE_PROXY_ONLY] for the session being started,
         * running or last failed; null when no session was asked for or the
         * last one was stopped cleanly. CONNECTED alone never says whether
         * a TUN exists; this does.
         */
        private val _sessionMode = MutableStateFlow<String?>(null)
        val sessionMode: StateFlow<String?> = _sessionMode.asStateFlow()

        private val _trafficStats = MutableStateFlow(TrafficStats())
        val trafficStats: StateFlow<TrafficStats> = _trafficStats.asStateFlow()

        private val _downlinkHistory = MutableStateFlow(List(HISTORY_SIZE) { 0L })
        val downlinkHistory: StateFlow<List<Long>> = _downlinkHistory.asStateFlow()

        private val _uplinkHistory = MutableStateFlow(List(HISTORY_SIZE) { 0L })
        val uplinkHistory: StateFlow<List<Long>> = _uplinkHistory.asStateFlow()

        /** elapsedRealtime when the current session reached CONNECTED, or null. */
        private val _connectedSince = MutableStateFlow<Long?>(null)
        val connectedSince: StateFlow<Long?> = _connectedSince.asStateFlow()

        private val _lastError = MutableStateFlow<String?>(null)
        val lastError: StateFlow<String?> = _lastError.asStateFlow()

        /**
         * Always-on / lockdown as last reported by the running service
         * (API 29+ VpnService.isAlwaysOn/isLockdownEnabled). Null = not
         * knowable here: older Android, or the service has not run. There
         * is no public API for a normal app to query or set this while the
         * service is off; DevicePolicyManager.setAlwaysOnVpnPackage is for
         * device/profile owners only and is deliberately not used.
         */
        private val _alwaysOn = MutableStateFlow<Boolean?>(null)
        val alwaysOn: StateFlow<Boolean?> = _alwaysOn.asStateFlow()
        private val _lockdown = MutableStateFlow<Boolean?>(null)
        val lockdown: StateFlow<Boolean?> = _lockdown.asStateFlow()

        /** A start that never reached the service (e.g. boot without consent). */
        fun reportStartError(message: String) {
            _lastError.value = message
            _serviceState.value = ConnectionState.ERROR
            LogBus.log("VpnService", message, "ERROR")
        }
    }

    /**
     * System start with no app extras (always-on after reboot/upgrade, or a
     * sticky restart). The app module overrides this to rebuild the session
     * from stored settings/profile; this module cannot see the store.
     * Null = no handler; failure carries the user-visible reason. Called
     * off the main thread, inside the session job, and guarded: a store
     * that throws is a session error, not a crash in onStartCommand.
     */
    protected open fun systemStartIntent(): Result<Intent>? = null

    private fun refreshSystemMode() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
            _alwaysOn.value = runCatching { isAlwaysOn }.getOrNull()
            _lockdown.value = runCatching { isLockdownEnabled }.getOrNull()
        }
    }

    override fun onCreate() {
        super.onCreate()
        // This service can be the first thing in the process (always-on,
        // boot, tile); the log and the crash handler must exist before it.
        LogBus.init(this)
        // onCreate throwing is a process crash with no session error at all.
        // A manager that could not be built is reported by the session job
        // instead (cleanup already checks isInitialized), and a refused
        // notification channel must not take the service down either.
        runCatching { engineManager = MultiCoreEngineManager(applicationContext) }
            .onFailure { LogBus.log("VpnService", "Engine manager failed to initialise: ${it.message}", "ERROR") }
        runCatching { createNotificationChannel() }
            .onFailure { LogBus.log("VpnService", "Notification channel failed: ${it.message}", "ERROR") }
    }

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        LogBus.init(this)
        if (intent?.action == ACTION_STOP) {
            // Our callers stop with startService, but a stop that ever arrives
            // through startForegroundService still owes the system a prompt
            // startForeground: stopSelf() alone does not cancel that contract
            // on API 31+, the system crashes the process seconds later
            // (ForegroundServiceDidNotStartInTimeException). v2rayNG's
            // ensureForeground() runs first in onStartCommand for the same
            // reason. A refusal here is not a session error; we are stopping.
            startForegroundCompat(buildNotification("Stopping..."), reportError = false)
            requestStop("stop requested")
            return START_NOT_STICKY
        }

        // The caller used startForegroundService: post the notification
        // before any decoding or coroutine work, even on a bad intent. A
        // refused foreground start (API 34/35 type rules, an OEM battery
        // manager) is a reported error, never an uncaught crash.
        if (!startForegroundCompat(buildNotification("Connecting..."))) {
            stopSelf()
            return START_NOT_STICKY
        }
        refreshSystemMode()

        // Our own starts always carry EXTRA_PROFILE_JSON; anything else is a
        // system start (always-on / sticky restart), per the official VPN
        // guide's flag-your-own-intents rule. Only the small options JSON is
        // decoded here, to know the mode; the profile and any system-start
        // rebuild happen in the session job.
        val ownIntent = intent?.takeIf {
            it.getStringExtra(EXTRA_PROFILE_JSON) != null ||
                it.getStringExtra(EXTRA_REQUEST_FILE) != null
        }
        val ownRequest = ownIntent?.let { runCatching { requestFrom(it) } }
        val gen = generation.incrementAndGet()
        // Cancelled now, not in cleanup: a watchdog holding the mutex for a
        // core restart must not make this start wait out its backoff.
        connectJob?.cancel()
        watchdogJob?.cancel()
        trafficJob?.cancel()
        connectJob = serviceScope.launch {
            sessionMutex.withLock {
                if (gen != generation.get()) return@withLock
                runSession(gen) {
                    when {
                        ownRequest != null -> ownRequest.getOrThrow()
                        else -> requestFrom(
                            when (val system = systemStartIntent()) {
                                null -> throw SessionFailure("No profile selected.")
                                else -> system.getOrElse { err ->
                                    throw SessionFailure(
                                        err.message ?: "System start could not rebuild the session."
                                    )
                                }
                            }
                        )
                    }
                }
            }
        }
        // Never sticky. Setup here is asynchronous, so START_STICKY would be
        // returned before anything is known to work: v2rayNG/PattNG set up
        // synchronously and are sticky only on success, NOT_STICKY plus
        // stopSelf on a failed setup "to avoid infinite restart loops", and
        // NekoBox is NOT_STICKY outright. A native crash mid-start under
        // START_STICKY is restarted by the system into the same crash, which
        // reads to the user as an app that keeps crashing; a sticky restart
        // also carries no extras, so it would rebuild whatever profile is
        // selected now, not the one that was running. Always-on does not need
        // it: the VPN framework itself restarts an always-on service.
        return START_NOT_STICKY
    }

    private fun requestFrom(intent: Intent): StartRequest {
        // A large request travels as an app-private file, never Binder extras.
        val fromFile = intent.getStringExtra(EXTRA_REQUEST_FILE)?.let { path ->
            val file = File(path)
            val dir = File(filesDir, "session-requests").canonicalFile
            if (file.canonicalFile.parentFile != dir) {
                throw SessionFailure("Session request file is outside the app storage.")
            }
            val text = runCatching { file.readText() }.getOrElse {
                throw SessionFailure("Session request file could not be read.")
            }
            runCatching { file.delete() }
            runCatching { json.parseToJsonElement(text).jsonObject }.getOrElse {
                throw SessionFailure("Session request file is not valid JSON.")
            }
        }
        fun field(name: String): String? =
            fromFile?.get(name)?.let { runCatching { it.jsonPrimitive.content }.getOrNull() }
        val profileJson = field("profile") ?: intent.getStringExtra(EXTRA_PROFILE_JSON)
            ?: throw SessionFailure("No profile selected.")
        val optionsJson = field("options") ?: intent.getStringExtra(EXTRA_OPTIONS_JSON)
        val options = if (optionsJson.isNullOrBlank()) {
            // Legacy extras, for callers that do not send RuntimeOptions yet.
            RuntimeOptions(
                routingPreset = intent.getStringExtra(EXTRA_ROUTING_PRESET) ?: "IRAN_DIRECT",
                mtu = intent.getIntExtra(EXTRA_MTU, 1280),
                enableFragment = intent.getBooleanExtra(EXTRA_FRAGMENT, false)
            )
        } else {
            runCatching { json.decodeFromString<RuntimeOptions>(optionsJson) }.getOrElse { err ->
                throw SessionFailure("Invalid runtime options: ${err.message}")
            }
        }
        return StartRequest(
            profileJson, options,
            field("chain") ?: intent.getStringExtra(EXTRA_CHAIN_PROFILE_JSON)
        )
    }

    /**
     * @return false when the system refused the foreground start; the
     * refusal is already the session error and in the log.
     */
    private fun startForegroundCompat(
        notification: Notification,
        reportError: Boolean = true
    ): Boolean {
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.UPSIDE_DOWN_CAKE) {
            return runCatching { startForeground(NOTIFICATION_ID, notification) }
                .onFailure { if (reportError) foregroundRefused(it) }.isSuccess
        }
        // API 34+ type rules, the trap the previous build fell into:
        // systemExempted is only allowed for, among others, an *active* VPN
        // app (Android's FGS type table; the ServiceInfo source says "Active
        // VPN apps"). Before the first VPN consent, in proxy-only mode, or
        // after consent moved to another VPN, startForeground throws
        // ForegroundServiceTypeNotAllowedException -- and because the caller
        // used startForegroundService, a caught refusal plus stopSelf can
        // still end in ForegroundServiceDidNotStartInTimeException, a process
        // crash seconds after the tap. NekoBox gets away with systemExempted
        // because it only ever starts a consented VPN; v2rayNG and PattNG,
        // which also have proxy-only, declare specialUse. So specialUse is
        // tried first and systemExempted second: whichever the manifest
        // declares and the system allows wins, and the log says which. The
        // manifest must declare both types and permissions plus the
        // specialUse subtype property for the first to be available.
        var lastError: Throwable? = null
        for ((type, label) in listOf(
            ServiceInfo.FOREGROUND_SERVICE_TYPE_SPECIAL_USE to "specialUse",
            ServiceInfo.FOREGROUND_SERVICE_TYPE_SYSTEM_EXEMPTED to "systemExempted"
        )) {
            val result = runCatching { startForeground(NOTIFICATION_ID, notification, type) }
            if (result.isSuccess) {
                LogBus.log("VpnService", "Foreground service up (type=$label, api=${Build.VERSION.SDK_INT}).")
                return true
            }
            lastError = result.exceptionOrNull()
            LogBus.log(
                "VpnService",
                "Foreground type $label refused (${lastError?.javaClass?.simpleName}: ${lastError?.message}).",
                "ERROR"
            )
        }
        if (reportError) lastError?.let { foregroundRefused(it) }
        return false
    }

    private fun foregroundRefused(err: Throwable) {
        val message = "The system refused the foreground service " +
            "(${err.javaClass.simpleName}: ${err.message})."
        _lastError.value = message
        _serviceState.value = ConnectionState.ERROR
        LogBus.log("VpnService", message, "ERROR")
    }

    private fun ensureCurrent(gen: Int) {
        if (destroyed || gen != generation.get()) {
            throw CancellationException("session superseded")
        }
    }

    private fun stage(gen: Int, mode: String, message: String) =
        LogBus.log("VpnService", "[$mode #$gen] $message")

    /**
     * One whole start, under the session mutex. Every exit is accounted
     * for: connected, a [SessionFailure] the user can read, cancellation
     * by a newer request (which cleans up and says nothing), or an
     * unexpected throwable logged with its stack and reported by name.
     */
    private suspend fun runSession(gen: Int, produce: () -> StartRequest) {
        var mode = MODE_VPN
        try {
            // A previous TUN/bridge/AmneziaWG handle and the old cores are
            // gone first, in this job, not in a racing async stop.
            cleanupLocked()
            val request = produce()
            val options = request.options
            mode = when (options.operatingMode) {
                MODE_VPN -> MODE_VPN
                MODE_PROXY_ONLY -> MODE_PROXY_ONLY
                else -> throw SessionFailure("Unknown operating mode '${options.operatingMode}'.")
            }
            _sessionMode.value = mode
            _lastError.value = null
            _serviceState.value = ConnectionState.CONNECTING

            if (options.socksPort !in 1024..65534) {
                throw SessionFailure(
                    "Local SOCKS port ${options.socksPort} is out of range (1024-65534; " +
                        "the HTTP inbound and a chain hop need room beside it)."
                )
            }
            if (options.tunBridge !in setOf("HEV", "TUN2SOCKS")) {
                throw SessionFailure("Unknown TUN bridge '${options.tunBridge}'.")
            }
            val mtu = options.mtu.coerceIn(576, 1500)
            if (mtu != options.mtu) {
                LogBus.log(
                    "VpnService",
                    "[$mode #$gen] MTU ${options.mtu} is out of range; using $mtu.", "ERROR"
                )
            }
            if (mode == MODE_VPN && VpnService.prepare(this) != null) {
                throw SessionFailure(
                    "VPN consent is missing; open the app once and approve it."
                )
            }

            val profile = runCatching {
                json.decodeFromString<ProfileConfig>(request.profileJson)
            }.getOrElse { err -> throw SessionFailure("Invalid profile: ${err.message}") }
            val chainProfile = request.chainProfileJson?.takeIf { it.isNotBlank() }?.let { text ->
                runCatching { json.decodeFromString<ProfileConfig>(text) }
                    .getOrElse { err -> throw SessionFailure("Invalid chain profile: ${err.message}") }
            }
            val name = profile.name.trim().ifBlank { "NightLineNG" }.take(80)
            stage(
                gen, mode,
                "start: profile=$name engine=${profile.preferredEngine.displayName} " +
                    "kind=${profile.kind} port=${options.socksPort} mtu=$mtu " +
                    "ipv6=${options.enableIpv6} bridge=${options.tunBridge} " +
                    "perApp=${options.perAppMode} chain=${chainProfile != null} " +
                    "api=${Build.VERSION.SDK_INT}"
            )
            updateNotification("Connecting to $name...")
            ensureCurrent(gen)

            if (profile.kind == ProfileKind.AMNEZIAWG ||
                profile.preferredEngine == EngineType.AMNEZIAWG
            ) {
                startAmneziaSession(gen, profile, name, options, chainProfile)
                return
            }
            startSocksSession(gen, mode, profile, name, options, mtu, chainProfile)
        } catch (err: CancellationException) {
            // A stop or a newer start owns what happens next; this job only
            // leaves nothing of its own behind.
            withContext(NonCancellable) { cleanupLocked() }
            LogBus.log("VpnService", "[$mode #$gen] start cancelled.")
            throw err
        } catch (err: SessionFailure) {
            failLocked(gen, mode, err.message ?: "Session failed.")
        } catch (err: Throwable) {
            // Includes Errors: a missing .so, a misdeclared JNI signature
            // (the 1.0.0 tunnel), a Builder refusal nobody predicted. The
            // stack goes to the persistent log; the user gets the name.
            LogBus.log(
                "VpnService",
                "[$mode #$gen] unexpected ${err.javaClass.name}: ${err.message}\n" +
                    err.stackTraceToString(),
                "ERROR"
            )
            failLocked(
                gen, mode,
                "Session failed (${err.javaClass.simpleName}: ${err.message}). " +
                    "The full log is in Settings."
            )
        }
    }

    /** Core first, listener verified, then -- VPN only -- TUN and bridge. */
    private suspend fun startSocksSession(
        gen: Int,
        mode: String,
        profile: ProfileConfig,
        name: String,
        options: RuntimeOptions,
        mtu: Int,
        chainProfile: ProfileConfig?
    ) {
        val proxyOnly = mode == MODE_PROXY_ONLY
        val isTor = profile.kind == ProfileKind.TOR || profile.preferredEngine == EngineType.TOR
        val useTun2Socks = options.tunBridge == "TUN2SOCKS"
        if (isTor && useTun2Socks && !proxyOnly) {
            // Tor's SOCKS carries no UDP and tun2socks has no mapdns, so
            // DNS would simply die. Refused, not silently switched.
            throw SessionFailure(
                "Tor needs the hev bridge (mapdns): Tor carries no UDP and tun2socks " +
                    "cannot resolve DNS through it. Pick hev in Connection settings."
            )
        }
        if (useTun2Socks && !proxyOnly && !Tun2SocksNative.isAvailable()) {
            throw SessionFailure(
                "The tun2socks bridge (libnightline-tun2socks.so) is not in this build; pick hev."
            )
        }

        // 1. The core (and its chain hop), and the local SOCKS5 listener
        //    only. A listener is not a verified Internet path; the UI says
        //    so and the 204 test is a separate user action.
        _serviceState.value = ConnectionState.VERIFYING_DATAPATH
        stage(gen, mode, "core: starting ${profile.preferredEngine.displayName} on 127.0.0.1:${options.socksPort}")
        val engineResult = engineManager.startSession(profile, options, options.socksPort, chainProfile)
        engineResult.exceptionOrNull()?.let { err ->
            throw SessionFailure(err.message ?: "Engine start failed.")
        }
        ensureCurrent(gen)
        stage(gen, mode, "core: local SOCKS5 listener verified on 127.0.0.1:${options.socksPort}")

        if (proxyOnly) {
            // No TUN, no routes: only the loopback ports the core opened.
            _serviceState.value = ConnectionState.CONNECTED
            stage(gen, mode, "connected: proxy only on 127.0.0.1:${options.socksPort}, no TUN.")
            updateNotification("Proxy only · 127.0.0.1:${options.socksPort} · $name")
            startTrafficSampler(gen, mode, name)
            startWatchdog(gen, mode, profile, options, chainProfile)
            return
        }

        // 2. The Android TUN. A kernel that refuses IPv6 gets one IPv4-only
        //    retry, said out loud (PattNG's establishFallingBackToIpv4);
        //    a configuration problem (per-app) is not retried, because the
        //    same settings would refuse again.
        var ipv6Used = options.enableIpv6
        var tun = establishTun(name, mtu, options, ipv6Used, isTor)
        tun.problem?.let { throw SessionFailure(it) }
        if (tun.pfd == null && ipv6Used) {
            LogBus.log(
                "VpnService",
                "[$mode #$gen] TUN with IPv6 failed (${tun.failure}); retrying IPv4 only. " +
                    "IPv6 stays blocked for tunnelled apps, not leaked.",
                "ERROR"
            )
            ipv6Used = false
            tun = establishTun(name, mtu, options, false, isTor)
            tun.problem?.let { throw SessionFailure(it) }
        }
        val pfd = tun.pfd ?: throw SessionFailure(
            "Failed to establish the Android TUN interface (${tun.failure ?: "establish() returned null"})."
        )
        tunInterface = pfd
        ensureCurrent(gen)
        stage(gen, mode, "TUN: established fd=${pfd.fd} mtu=$mtu ipv6=$ipv6Used")

        // 3. The bridge. The stage line comes first: if native code dies,
        //    it is the last thing the persistent log can prove.
        if (useTun2Socks) {
            stage(gen, mode, "bridge: starting tun2socks (fd=${pfd.fd}, mtu=$mtu, socks=127.0.0.1:${options.socksPort})")
            val rc = synchronized(nativeGate) {
                ensureCurrent(gen)
                Tun2SocksNative.start(pfd.fd, mtu, options.socksPort)
            }
            if (rc != 0) {
                throw SessionFailure(
                    "tun2socks bridge failed to start: " +
                        (runCatching { Tun2SocksNative.lastError() }.getOrNull()?.ifBlank { null }
                            ?: "refused fd=${pfd.fd}, mtu=$mtu, port=${options.socksPort}")
                )
            }
            tun2SocksRunning = true
            ensureCurrent(gen)
            LogBus.log(
                "tun2socks",
                "[$mode #$gen] running. No mapdns: DNS is UDP to the configured server through the core."
            )
        } else {
            startHev(gen, mode, pfd.fd, mtu, options, ipv6Used, isTor)
        }

        _serviceState.value = ConnectionState.CONNECTED
        stage(gen, mode, "connected: TUN up through ${if (useTun2Socks) "tun2socks" else "hev"} to 127.0.0.1:${options.socksPort}.")
        updateNotification("VPN · $name")
        startTrafficSampler(gen, mode, name)
        startWatchdog(gen, mode, profile, options, chainProfile)
    }

    /**
     * hev, with both checks its JNI contract needs: Start's boolean (a
     * tunnel already running, or no worker thread) and, after a moment,
     * IsRunning -- the config is parsed on hev's thread, so a rejected
     * config ends that thread silently and only this look tells (PattNG
     * checks the same flag at the end of its start). hev's own log file is
     * imported into LogBus on stop and failure, so its warnings are in the
     * one log the user can copy.
     */
    private suspend fun startHev(
        gen: Int,
        mode: String,
        fd: Int,
        mtu: Int,
        options: RuntimeOptions,
        ipv6Used: Boolean,
        isTor: Boolean
    ) {
        val hevLog = File(filesDir, "hev_tproxy.log")
        if (hevLog.length() > 128L * 1024L) runCatching { hevLog.delete() }
        hevLogOffset = hevLog.length()

        // The minimal config v2rayNG/PattNG write, plus hev's log file:
        // upstream defaults for stack, buffers and timeouts (hev-config.c
        // hev_config_reset), not numbers of our own. 1.0.0 also set a
        // legacy read-write-timeout that cut TCP to 60s.
        val lines = mutableListOf(
            "tunnel:",
            "  mtu: $mtu",
            "  ipv4: $TUN_IPV4"
        )
        if (ipv6Used) lines.add("  ipv6: '$TUN_IPV6'")
        lines.addAll(
            listOf(
                "socks5:",
                "  port: ${options.socksPort}",
                "  address: 127.0.0.1",
                "  udp: 'udp'"
            )
        )
        if (isTor) {
            // Exact keys from hev conf/main.yml at the pinned SHA.
            lines.addAll(
                listOf(
                    "mapdns:",
                    "  address: $MAPDNS_ADDRESS",
                    "  port: 53",
                    "  network: 100.64.0.0",
                    "  netmask: 255.192.0.0",
                    "  cache-size: 10000"
                )
            )
            LogBus.log("Tor", "TCP only through Tor; DNS via hev mapdns, other UDP does not go through Tor.")
        }
        lines.addAll(
            listOf(
                "misc:",
                "  log-file: ${hevLog.absolutePath}",
                "  log-level: warn"
            )
        )
        val hevConfig = File(filesDir, "hev_tproxy.yml")
        runCatching { hevConfig.writeText(lines.joinToString("\n") + "\n") }
            .getOrElse { err -> throw SessionFailure("Could not write the hev config: ${err.message}") }

        stage(gen, mode, "bridge: starting hev-socks5-tunnel (fd=$fd, mtu=$mtu, socks=127.0.0.1:${options.socksPort})")
        val hevStarted = synchronized(nativeGate) {
            ensureCurrent(gen)
            TProxyService.TProxyStartService(hevConfig.absolutePath, fd)
        }
        if (!hevStarted) {
            throw SessionFailure(
                "hev refused to start (a tunnel is already running, or its worker " +
                    "thread could not be created)."
            )
        }
        hevRunning = true
        delay(350L)
        ensureCurrent(gen)
        if (!runCatching { TProxyService.TProxyIsRunning() }.getOrDefault(false)) {
            throw SessionFailure(
                "hev stopped while setting itself up; its own log lines are in the app log."
            )
        }
        LogBus.log("hev-tunnel", "[$mode #$gen] running (fd=$fd, mtu=$mtu).")
    }

    /** New hev log lines since this session started it, into the one log. */
    private fun importHevLog() {
        runCatching {
            val file = File(filesDir, "hev_tproxy.log")
            val length = file.length()
            if (length <= hevLogOffset) return
            val from = maxOf(hevLogOffset, length - 8192L)
            val bytes = ByteArray((length - from).toInt())
            RandomAccessFile(file, "r").use { it.seek(from); it.readFully(bytes) }
            hevLogOffset = length
            val text = String(bytes, Charsets.UTF_8).lines()
                .filter { it.isNotBlank() }.takeLast(40).joinToString("\n")
            if (text.isNotBlank()) LogBus.log("hev-tunnel", text, "ERROR")
        }
    }

    /**
     * AmneziaWG direct TUN path: no SOCKS core, no bridge, no local port and
     * no process watchdog. The profile owns addresses, routes (AllowedIPs),
     * DNS and MTU. Anything this path cannot honour is refused before a TUN
     * exists, never ignored quietly. Builder shape follows Amnezia's own
     * GoBackend: blocking TUN, protect() after turnOn, and allowFamily for
     * a split tunnel, without which Android blocks the families that have
     * no route instead of letting them bypass.
     */
    private fun startAmneziaSession(
        gen: Int,
        profile: ProfileConfig,
        name: String,
        options: RuntimeOptions,
        chainProfile: ProfileConfig?
    ) {
        val mode = MODE_VPN
        val wg = profile.wireGuard
        val awg = profile.amneziaWg
        val problem = when {
            wg == null || awg == null -> "This AmneziaWG profile is incomplete; import the .conf again."
            options.operatingMode == MODE_PROXY_ONLY ->
                "AmneziaWG needs the VPN TUN; proxy-only mode has no TUN to give it."
            chainProfile != null || options.chainProfileId.isNotBlank() ->
                "AmneziaWG cannot be chained: it owns the TUN fd."
            options.routingPreset != "ALL_PROXY" ->
                "AmneziaWG routes by the profile's AllowedIPs only. Set routing to All Proxy first; Iran presets do not apply."
            options.customDirect.isNotBlank() || options.customProxy.isNotBlank() ||
                options.customBlock.isNotBlank() ->
                "Custom direct/proxy/block rules do not apply to AmneziaWG; clear them or pick another node."
            options.enableFragment || options.enableNoise || options.enableMux ->
                "Xray fragment/noise/multiplex do not apply to AmneziaWG; turn them off or pick another node."
            !AmneziaWgNative.isAvailable() ->
                "The AmneziaWG library (libnightline-awg.so) is not in this build."
            else -> null
        }
        if (problem != null || wg == null || awg == null) {
            throw SessionFailure(problem ?: "This AmneziaWG profile is incomplete.")
        }

        // Resolve and build BEFORE establish(): DNS must not go into a TUN
        // with no peer yet. The settings string holds keys and is never logged.
        stage(gen, mode, "core: resolving the AmneziaWG endpoint")
        val settings = runCatching {
            AmneziaWgUapi.build(wg, awg, AmneziaWgUapi.resolveEndpoint(wg.endpoint))
        }.getOrElse { err -> throw SessionFailure(err.message ?: "Bad AmneziaWG profile.") }
        ensureCurrent(gen)

        fun cidrs(text: String): List<Pair<String, Int>>? {
            val parts = text.split(",").map { it.trim() }.filter { it.isNotBlank() }
            if (parts.isEmpty()) return null
            return parts.map { part ->
                val address = part.substringBefore("/")
                val prefix = part.substringAfter("/", "").toIntOrNull()
                    ?: if ("/" in part) return null else if (address.contains(":")) 128 else 32
                if (address.isBlank() || prefix !in 0..128) return null
                address to prefix
            }
        }
        val addresses = cidrs(wg.addresses.ifBlank { wg.address })
        val routes = cidrs(wg.allowedIps)
        if (addresses == null || routes == null) {
            throw SessionFailure("Bad AmneziaWG address or AllowedIPs in this profile.")
        }
        val hasIpv6 = addresses.any { it.first.contains(":") }
        if (routes.any { it.first.contains(":") } && !hasIpv6) {
            LogBus.log("AmneziaWG", "Profile has an IPv6 AllowedIP but no IPv6 address; Android may refuse the TUN.", "ERROR")
        }
        LogBus.log("AmneziaWG", "Profile addresses/routes/DNS/MTU win over app TUN settings.")

        val builder = Builder().setSession(name).setBlocking(true)
        val built = runCatching {
            builder.setMtu(wg.mtu)
            addresses.forEach { (address, prefix) -> builder.addAddress(address, prefix) }
            routes.forEach { (address, prefix) -> builder.addRoute(address, prefix) }
            val dns = wg.dns.split(",").map { it.trim() }.filter { it.isNotBlank() }
                // An IPv6 DNS server on a tunnel with no IPv6 address allows
                // the family (addDnsServer) and IPv6 would go around the VPN.
                .filter { server ->
                    val keep = hasIpv6 || !server.contains(":")
                    if (!keep) LogBus.log("AmneziaWG", "IPv6 DNS $server skipped: the profile has no IPv6 address.", "ERROR")
                    keep
                }
            if (dns.isEmpty()) {
                val fallback = options.dnsServer.trim()
                    .takeIf { it.isNotBlank() && (hasIpv6 || !it.contains(":")) } ?: FALLBACK_DNS
                builder.addDnsServer(fallback)
            } else {
                dns.forEach { builder.addDnsServer(it) }
            }
            // Split tunnel: without a default route the unrouted families
            // bypass, as in Amnezia's GoBackend; with one, they are the
            // tunnel's and nothing is allowed around it.
            if (routes.none { it.second == 0 }) {
                builder.allowFamily(android.system.OsConstants.AF_INET)
                builder.allowFamily(android.system.OsConstants.AF_INET6)
            }
        }
        if (built.isFailure) {
            throw SessionFailure(
                "Android refused the AmneziaWG TUN settings (MTU ${wg.mtu}, addresses, " +
                    "routes or DNS): ${built.exceptionOrNull()?.message}"
            )
        }
        applyPerApp(builder, options)?.let { throw SessionFailure(it) }
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) builder.setMetered(false)
        val established = runCatching { builder.establish() }
        val pfd = established.getOrNull() ?: throw SessionFailure(
            "Failed to establish the AmneziaWG TUN interface " +
                "(${established.exceptionOrNull()?.message ?: "establish() returned null"})."
        )
        stage(gen, mode, "TUN: established fd=${pfd.fd} mtu=${wg.mtu}; starting AmneziaWG")
        // Ownership transfers in every native outcome; never close this fd
        // here. The one outcome native never sees is a linkage Error before
        // the call, and then the detached fd is still ours to close.
        val detached = pfd.detachFd()
        val handle = try {
            synchronized(nativeGate) {
                if (destroyed) throw CancellationException("service destroyed")
                AmneziaWgNative.turnOn("nightline-awg", detached, settings)
            }
        } catch (err: LinkageError) {
            runCatching { ParcelFileDescriptor.adoptFd(detached).close() }
            throw err
        } catch (err: CancellationException) {
            // Destroyed before native ever saw the fd: still ours to close.
            runCatching { ParcelFileDescriptor.adoptFd(detached).close() }
            throw err
        }
        if (handle < 0) {
            throw SessionFailure(
                runCatching { AmneziaWgNative.lastError() }.getOrNull()?.ifBlank { null }
                    ?: "AmneziaWG failed to start."
            )
        }
        awgHandle = handle
        awgHandshakeLogged = false
        ensureCurrent(gen)
        // Our UID is already outside the TUN in every per-app mode; protect()
        // is belt-and-braces and a missing family (-1) is not an error.
        listOf(
            runCatching { AmneziaWgNative.socketV4(handle) }.getOrDefault(-1),
            runCatching { AmneziaWgNative.socketV6(handle) }.getOrDefault(-1)
        ).filter { it >= 0 }.forEach { runCatching { protect(it) } }
        _serviceState.value = ConnectionState.CONNECTED
        LogBus.log(
            "AmneziaWG",
            "[$mode #$gen] tunnel up from the profile (MTU ${wg.mtu}). Handshake is not " +
                "verified yet; WireGuard-family handshakes wait for traffic or keepalive."
        )
        updateNotification("VPN · AmneziaWG · $name")
        startTrafficSampler(gen, mode, name)
    }

    private data class TunResult(
        val pfd: ParcelFileDescriptor? = null,
        /** A settings problem to show the user; retrying cannot fix it. */
        val problem: String? = null,
        /** Why the Builder or establish() refused; IPv6 may fall back. */
        val failure: String? = null
    )

    /**
     * The whole Builder is inside the guard, not only establish(): a
     * setting Android refuses (an address, a route, a DNS server) must end
     * the start like a failed establish, not escape as a crash. PattNG made
     * the same change to v2rayNG's configureVpnService.
     */
    private fun establishTun(
        profileName: String,
        mtu: Int,
        options: RuntimeOptions,
        withIpv6: Boolean,
        torMapDns: Boolean = false
    ): TunResult {
        val builder = Builder()
        val built = runCatching {
            builder.setSession(profileName)
                .setMtu(mtu)
                .addAddress(TUN_IPV4, 30)
                .addRoute("0.0.0.0", 0)
            if (withIpv6) {
                builder.addAddress(TUN_IPV6, 126)
                builder.addRoute("::", 0)
            }
            // Without an IPv6 route or DNS server, Android blocks IPv6 for
            // tunnelled apps. An IPv6 DNS server would allow the family
            // (addDnsServer) and leak it around the VPN, so it is skipped.
            // Tor: DNS goes to hev's mapdns address (fake IPs, resolved by
            // domain through Tor's SOCKS), never as UDP Tor cannot carry.
            var dnsServer = if (torMapDns) MAPDNS_ADDRESS else options.dnsServer.trim()
            if (!withIpv6 && dnsServer.contains(":")) {
                LogBus.log(
                    "VpnService",
                    "IPv6 DNS $dnsServer skipped on an IPv4 tunnel; using $FALLBACK_DNS.",
                    "ERROR"
                )
                dnsServer = FALLBACK_DNS
            }
            val dnsAdded = dnsServer.isNotBlank() &&
                runCatching { builder.addDnsServer(dnsServer) }.isSuccess
            if (!dnsAdded) {
                if (dnsServer.isNotBlank()) {
                    LogBus.log("VpnService", "DNS server '$dnsServer' is not an IP address; using $FALLBACK_DNS.", "ERROR")
                }
                builder.addDnsServer(FALLBACK_DNS)
            }
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) builder.setMetered(false)
        }
        if (built.isFailure) {
            val err = built.exceptionOrNull()
            return TunResult(failure = "${err?.javaClass?.simpleName}: ${err?.message}")
        }
        applyPerApp(builder, options)?.let { return TunResult(problem = it) }
        val established = runCatching { builder.establish() }
        val pfd = established.getOrNull()
        return if (pfd != null) TunResult(pfd = pfd) else TunResult(
            failure = established.exceptionOrNull()
                ?.let { "${it.javaClass.simpleName}: ${it.message}" }
                ?: "establish() returned null"
        )
    }

    /**
     * Per-app routing. Android allows an allowed list or a disallowed list,
     * never both, and our own package is never in the tunnel: the core is a
     * child process with our UID, so tunnelling ourselves would loop it.
     *
     * Packages that are not installed are skipped with a log line. ALLOW with
     * nothing left is an error, because an empty allowed list would quietly
     * tunnel everything instead of nothing.
     *
     * @return a problem to show the user, or null when the builder is ready.
     */
    private fun applyPerApp(builder: Builder, options: RuntimeOptions): String? {
        val packages = options.perAppPackages
            .split(Regex("[\\n\\r,;]+"))
            .map { it.trim() }
            .filter { it.isNotBlank() && it != packageName }
            .distinct()

        return when (options.perAppMode) {
            "ALLOW" -> {
                var added = 0
                for (pkg in packages) {
                    if (runCatching { builder.addAllowedApplication(pkg) }.isSuccess) added++
                    else LogBus.log("VpnService", "Per-app: $pkg is not installed, skipped.", "ERROR")
                }
                if (added == 0) {
                    "Per-app mode is on, but none of the selected apps is installed."
                } else {
                    LogBus.log("VpnService", "Per-app: only $added app(s) use the tunnel.")
                    null
                }
            }
            "DENY" -> {
                runCatching { builder.addDisallowedApplication(packageName) }
                var added = 0
                for (pkg in packages) {
                    if (runCatching { builder.addDisallowedApplication(pkg) }.isSuccess) added++
                    else LogBus.log("VpnService", "Per-app: $pkg is not installed, skipped.", "ERROR")
                }
                LogBus.log("VpnService", "Per-app: $added app(s) bypass the tunnel.")
                null
            }
            "OFF" -> {
                runCatching { builder.addDisallowedApplication(packageName) }
                null
            }
            else -> "Unknown per-app mode '${options.perAppMode}'."
        }
    }

    /**
     * Bounded supervision of a SOCKS session. A bridge that died is a failed
     * session, not a connected tunnel nothing reads. A core that died is
     * restarted up to five times with backoff, TUN in place, so traffic is
     * not silently sent outside it while the core is down; after five
     * failures the session ends with an error. Failures go through the
     * session mutex like everything else, never from inside this job.
     */
    private fun startWatchdog(
        gen: Int,
        mode: String,
        profile: ProfileConfig,
        options: RuntimeOptions,
        chainProfile: ProfileConfig?
    ) {
        watchdogJob?.cancel()
        watchdogJob = serviceScope.launch {
            while (isActive && gen == generation.get() &&
                _serviceState.value == ConnectionState.CONNECTED
            ) {
                delay(2000L)
                if (gen != generation.get() ||
                    _serviceState.value != ConnectionState.CONNECTED
                ) break
                // A watchdog tick must never crash the process it supervises:
                // an uncaught throwable in this SupervisorJob launch would.
                val tick = runCatching { watchdogTick(gen, mode, profile, options, chainProfile) }
                tick.exceptionOrNull()?.let { err ->
                    if (err is CancellationException) throw err
                    LogBus.log("VpnService", "Watchdog tick failed (${err.javaClass.simpleName}: ${err.message}).", "ERROR")
                }
                if (tick.getOrDefault(true)) continue else break
            }
        }
    }

    /** One watchdog look; false ends the watchdog (a failure was requested). */
    private suspend fun watchdogTick(
        gen: Int,
        mode: String,
        profile: ProfileConfig,
        options: RuntimeOptions,
        chainProfile: ProfileConfig?
    ): Boolean {
        run {
                if (hevRunning &&
                    !runCatching { TProxyService.TProxyIsRunning() }.getOrDefault(false)
                ) {
                    requestFailure(gen, mode, "The hev TUN bridge stopped; the session was ended instead of left connected over a dead tunnel.")
                    return false
                }
                if (tun2SocksRunning &&
                    !runCatching { Tun2SocksNative.isRunning() }.getOrDefault(false)
                ) {
                    requestFailure(gen, mode, "The tun2socks bridge stopped; the session was ended instead of left connected over a dead tunnel.")
                    return false
                }
                if (engineManager.isSessionAlive()) return true
                // The restart is a session transition like any other: under
                // the mutex, so a stop cannot clean up halfway through it.
                // A stop or newer start cancels this job first, so holding
                // the mutex through the backoff cannot delay either.
                val recovered = sessionMutex.withLock {
                    if (gen != generation.get() ||
                        _serviceState.value != ConnectionState.CONNECTED
                    ) return@withLock true
                    var ok = false
                    for (attempt in 1..5) {
                        if (gen != generation.get()) break
                        LogBus.log("VpnService", "[$mode #$gen] core died; reconnect attempt $attempt of 5.", "ERROR")
                        delay(1000L * attempt)
                        val result = runCatching {
                            engineManager.startSession(profile, options, options.socksPort, chainProfile)
                        }.getOrElse { err ->
                            if (err is CancellationException) throw err
                            Result.failure(err)
                        }
                        if (result.isSuccess) {
                            ok = true
                            LogBus.log("VpnService", "[$mode #$gen] core reconnected on attempt $attempt.")
                            break
                        }
                        LogBus.log(
                            "VpnService",
                            "[$mode #$gen] reconnect $attempt failed: ${result.exceptionOrNull()?.message}",
                            "ERROR"
                        )
                    }
                    ok
                }
                if (!recovered && gen == generation.get()) {
                    requestFailure(gen, mode, "The core stopped and five reconnect attempts failed.")
                    return false
                }
        }
        return true
    }

    private fun requestFailure(gen: Int, mode: String, message: String) {
        serviceScope.launch {
            runCatching {
                sessionMutex.withLock {
                    if (gen == generation.get()) failLocked(gen, mode, message)
                }
            }.onFailure { err ->
                if (err is CancellationException) throw err
                LogBus.log("VpnService", "Session failure handling failed: ${err.message}", "ERROR")
            }
        }
    }

    /**
     * Release everything a session can hold, in the one safe order: bridge
     * first (hev's stop joins its thread; the fd is still ours), then the
     * TUN so the network is restored, then the cores. AmneziaWG's turnOff
     * closes the TUN it owns. Idempotent; decides no final state, so an
     * error survives it. Caller holds the session mutex.
     */
    private suspend fun cleanupLocked() {
        trafficJob?.cancel()
        trafficJob = null
        watchdogJob?.cancel()
        watchdogJob = null
        awgHandle?.let { handle ->
            runCatching { AmneziaWgNative.turnOff(handle) }
                .onFailure { LogBus.log("AmneziaWG", "turnOff failed: ${it.message}", "ERROR") }
        }
        awgHandle = null
        if (hevRunning) {
            runCatching { TProxyService.TProxyStopService() }
                .onFailure { LogBus.log("hev-tunnel", "stop failed: ${it.message}", "ERROR") }
            hevRunning = false
            importHevLog()
        }
        if (tun2SocksRunning) {
            runCatching { Tun2SocksNative.stop() }
                .onFailure { LogBus.log("tun2socks", "stop failed: ${it.message}", "ERROR") }
            tun2SocksRunning = false
        }
        runCatching { tunInterface?.close() }
        tunInterface = null
        if (::engineManager.isInitialized) {
            runCatching { engineManager.stopSession() }
                .onFailure { err ->
                    if (err is CancellationException) throw err
                    LogBus.log("VpnService", "core stop failed: ${err.message}", "ERROR")
                }
        }
        _trafficStats.value = TrafficStats()
        _connectedSince.value = null
        _downlinkHistory.value = List(HISTORY_SIZE) { 0L }
        _uplinkHistory.value = List(HISTORY_SIZE) { 0L }
    }

    /** Caller holds the session mutex and [gen] is current. */
    private suspend fun failLocked(gen: Int, mode: String, message: String) {
        cleanupLocked()
        if (gen != generation.get()) return
        _lastError.value = message
        _serviceState.value = ConnectionState.ERROR
        LogBus.log("VpnService", "[$mode #$gen] $message", "ERROR")
        runCatching { stopForeground(STOP_FOREGROUND_REMOVE) }
        stopSelf()
    }

    private fun requestStop(reason: String) {
        val gen = generation.incrementAndGet()
        connectJob?.cancel()
        watchdogJob?.cancel()
        trafficJob?.cancel()
        serviceScope.launch {
            sessionMutex.withLock {
                if (gen != generation.get()) return@withLock
                val mode = _sessionMode.value ?: MODE_VPN
                _serviceState.value = ConnectionState.STOPPING
                cleanupLocked()
                if (gen != generation.get()) return@withLock
                _serviceState.value = ConnectionState.DISCONNECTED
                _sessionMode.value = null
                LogBus.log("VpnService", "[$mode] session stopped ($reason).")
                runCatching { stopForeground(STOP_FOREGROUND_REMOVE) }
                stopSelf()
            }
        }
    }

    override fun onRevoke() {
        // Another VPN took over, or the user revoked consent: the TUN is
        // already gone system-side, everything of ours still stops in order.
        LogBus.log("VpnService", "VPN consent revoked by the system.", "ERROR")
        requestStop("revoked")
        super.onRevoke()
    }

    override fun onDestroy() {
        // No job can be trusted to run after this, so teardown is
        // synchronous and best-effort: native bridges and the TUN here,
        // core processes destroyed without waiting. The normal stop path
        // has already done all of it in order and this finds nothing.
        destroyed = true
        generation.incrementAndGet()
        connectJob?.cancel()
        trafficJob?.cancel()
        watchdogJob?.cancel()
        // Under the same gate as every native start: a start either finished
        // before this teardown (and is stopped here) or sees destroyed and
        // never crosses into native with the fd closed below.
        synchronized(nativeGate) { teardownNativeNow() }
        if (::engineManager.isInitialized) runCatching { engineManager.stopSessionNow() }
        serviceScope.cancel()
        super.onDestroy()
    }

    private fun teardownNativeNow() {
        awgHandle?.let { runCatching { AmneziaWgNative.turnOff(it) } }
        awgHandle = null
        if (hevRunning) {
            runCatching { TProxyService.TProxyStopService() }
            hevRunning = false
            importHevLog()
        }
        if (tun2SocksRunning) {
            runCatching { Tun2SocksNative.stop() }
            tun2SocksRunning = false
        }
        runCatching { tunInterface?.close() }
        tunInterface = null
    }

    private fun startTrafficSampler(gen: Int, mode: String, profileName: String) {
        _connectedSince.value = SystemClock.elapsedRealtime()
        trafficJob?.cancel()
        trafficJob = serviceScope.launch {
            val uid = Process.myUid()
            var prevRx = AndroidTrafficStats.getUidRxBytes(uid).coerceAtLeast(0L)
            var prevTx = AndroidTrafficStats.getUidTxBytes(uid).coerceAtLeast(0L)
            val startRx = prevRx
            val startTx = prevTx

            while (isActive && gen == generation.get() &&
                _serviceState.value == ConnectionState.CONNECTED
            ) {
                delay(1000L)
                // A sampler tick must never be able to end the session.
                runCatching {
                    val curRx = AndroidTrafficStats.getUidRxBytes(uid).coerceAtLeast(0L)
                    val curTx = AndroidTrafficStats.getUidTxBytes(uid).coerceAtLeast(0L)
                    val dl = (curRx - prevRx).coerceAtLeast(0L)
                    val ul = (curTx - prevTx).coerceAtLeast(0L)
                    prevRx = curRx
                    prevTx = curTx

                    _trafficStats.value = TrafficStats(
                        uplinkBytesPerSec = ul,
                        downlinkBytesPerSec = dl,
                        totalUplinkBytes = (curTx - startTx).coerceAtLeast(0L),
                        totalDownlinkBytes = (curRx - startRx).coerceAtLeast(0L)
                    )
                    awgHandle?.let { handle ->
                        if (!awgHandshakeLogged) {
                            val stats = AmneziaWgNative.parsedStats(handle)
                            if (stats != null && stats.handshakeSec > 0L) {
                                awgHandshakeLogged = true
                                LogBus.log(
                                    "AmneziaWG",
                                    "Handshake seen (rx=${stats.rxBytes} tx=${stats.txBytes})."
                                )
                            }
                        }
                    }
                    _downlinkHistory.value = (_downlinkHistory.value.drop(1) + dl)
                    _uplinkHistory.value = (_uplinkHistory.value.drop(1) + ul)
                    val label = if (mode == MODE_PROXY_ONLY) "Proxy only" else "VPN"
                    updateNotification("$label · $profileName · ↓${dl / 1024}KB/s ↑${ul / 1024}KB/s")
                }
            }
        }
    }

    private fun buildNotification(statusText: String): Notification =
        runCatching { buildNotificationInternal(statusText) }.getOrElse {
            // A PendingIntent or package-manager refusal must not crash
            // onStartCommand before the foreground contract is fulfilled.
            NotificationCompat.Builder(this, CHANNEL_ID)
                .setContentTitle("NightLineNG")
                .setContentText(statusText)
                .setSmallIcon(android.R.drawable.ic_lock_lock)
                .setOngoing(true)
                .build()
        }

    private fun buildNotificationInternal(statusText: String): Notification {
        val launchIntent = packageManager.getLaunchIntentForPackage(packageName)
        val contentPending = launchIntent?.let {
            PendingIntent.getActivity(
                this, 0, it,
                PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
            )
        }
        val stopIntent = Intent(this, javaClass).apply { action = ACTION_STOP }
        val stopPending = PendingIntent.getService(
            this, 1, stopIntent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )
        return NotificationCompat.Builder(this, CHANNEL_ID)
            .setContentTitle("NightLineNG")
            .setContentText(statusText)
            .setSmallIcon(android.R.drawable.ic_lock_lock)
            .setContentIntent(contentPending)
            .setOngoing(true)
            .setOnlyAlertOnce(true)
            .addAction(android.R.drawable.ic_menu_close_clear_cancel, "Stop", stopPending)
            .build()
    }

    private fun updateNotification(statusText: String) {
        runCatching {
            getSystemService(NotificationManager::class.java)
                ?.notify(NOTIFICATION_ID, buildNotification(statusText))
        }
    }

    private fun createNotificationChannel() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val ch = NotificationChannel(
                CHANNEL_ID, "NightLineNG VPN", NotificationManager.IMPORTANCE_LOW
            )
            getSystemService(NotificationManager::class.java)?.createNotificationChannel(ch)
        }
    }
}
