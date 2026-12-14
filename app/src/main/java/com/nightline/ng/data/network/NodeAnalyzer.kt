package com.nightline.ng.data.network

import com.nightline.ng.data.parser.UniversalConfigParser
import com.nightline.ng.engines.api.ProfileConfig
import com.nightline.ng.engines.api.ProfileKind
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.CoroutineStart
import kotlinx.coroutines.Deferred
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll
import kotlinx.coroutines.awaitCancellation
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.launch
import kotlinx.coroutines.sync.Semaphore
import kotlinx.coroutines.sync.withPermit
import kotlinx.coroutines.withContext
import kotlinx.coroutines.withTimeoutOrNull
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.JsonArray
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.JsonPrimitive
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.RequestBody.Companion.toRequestBody
import okhttp3.Request
import java.net.InetAddress
import java.net.InetSocketAddress
import java.net.Proxy
import java.net.Socket
import java.io.InputStream
import java.net.URI
import java.net.URLDecoder
import java.util.concurrent.TimeUnit
import javax.net.ssl.SSLSocket
import javax.net.ssl.SSLSocketFactory

/**
 * Measurements only, no guessing: the country is the one already stored on the
 * profile (from an explicit lookup the user enabled) or "--", never a word in
 * the node name. Probes go to the user's own profile servers, the connectivity
 * URL the user configured, endpoints the user typed, or — only inside a
 * connection test the caller started — the one IP service v2rayNG asks who
 * the tunnel exits as; nothing here scans an address range or tries other
 * names.
 */
object NodeAnalyzer {

    const val MAX_USER_ENDPOINTS = 32

    // v2rayNG's own constants (AppConfig.kt, SettingsManager.kt,
    // AndroidLibXrayLite libv2ray_utils.go), so a number here and a number
    // there are the same measurement. See docs/research-tunnel.md.
    const val DELAY_TEST_URL = "https://www.gstatic.com/generate_204"
    const val DELAY_TEST_URL_FALLBACK = "https://www.google.com/generate_204"
    const val IP_API_URL = "https://api.ip.sb/geoip"
    const val REAL_PING_TIMEOUT_MS = 12_000L
    const val TCP_PING_TIMEOUT_MS = 1000
    const val IP_INFO_TIMEOUT_MS = 5000L

    /** Upstream's real-ping concurrency setting, default 16 and clamped 1..128. */
    const val REAL_PING_CONCURRENCY = 16

    /** TCPing runs on twice the real-ping threads upstream. */
    const val TCP_PING_CONCURRENCY = REAL_PING_CONCURRENCY * 2

    data class EndpointCheckResult(
        val endpoint: String,
        val host: String,
        val port: Int,
        /** TCP connect time in ms, -1 when it did not connect. */
        val tcpMs: Int,
        val reachable: Boolean,
        val error: String? = null
    )

    fun detectCountryCode(profile: ProfileConfig): String {
        val stored = profile.countryCode?.trim()?.uppercase().orEmpty()
        return if (stored.length == 2 && stored.all { it in 'A'..'Z' }) stored else "--"
    }

    /** UDP-only or serverless (Tor/Aether) profiles: a TCP connect proves nothing. */
    fun isUdpOnly(profile: ProfileConfig): Boolean {
        if (profile.kind == ProfileKind.WIREGUARD || profile.kind == ProfileKind.MASQUE ||
            profile.kind == ProfileKind.AMNEZIAWG ||
            profile.kind == ProfileKind.TOR || profile.kind == ProfileKind.AETHER) return true
        val raw = profile.rawConfig.trim().lowercase()
        return raw.startsWith("hysteria2://") || raw.startsWith("hy2://") ||
            raw.startsWith("hysteria://") || raw.startsWith("tuic://")
    }

    /**
     * DNS with a real deadline. InetAddress has no timeout and a poisoned or
     * dead resolver can hang a batch for tens of seconds; the lookup runs
     * detached so the deadline actually returns (the stray thread finishes
     * on its own), instead of withTimeout waiting out a blocking call.
     */
    private suspend fun resolve(host: String, timeoutMs: Long = 3000L): List<InetAddress> {
        val lookup = CoroutineScope(SupervisorJob() + Dispatchers.IO).async {
            runCatching { InetAddress.getAllByName(host).toList() }.getOrDefault(emptyList())
        }
        return (withTimeoutOrNull(timeoutMs) { lookup.await() } ?: emptyList())
            .distinctBy { it.hostAddress }.sortedBy { it.address.size }.take(4)
    }

    /**
     * Runs blocking work and calls [close] the moment the calling coroutine
     * is cancelled. The public single-argument Job.invokeOnCompletion would
     * be too late here: it fires on completion, and a coroutine stuck in a
     * socket read does not complete until the socket times out. A child
     * watcher on another dispatcher, started undispatched so its finally
     * block is registered before the blocking call, is cancelled together
     * with the caller and closes the socket from its own thread.
     */
    private suspend fun <T> closeOnCancellation(close: () -> Unit, block: suspend () -> T): T {
        currentCoroutineContext().ensureActive()
        val watcher = CoroutineScope(currentCoroutineContext() + Dispatchers.Default)
            .launch(start = CoroutineStart.UNDISPATCHED) {
                try {
                    awaitCancellation()
                } finally {
                    close()
                }
            }
        try {
            return block()
        } finally {
            watcher.cancel()
        }
    }

    /**
     * Blocking socket work that cancellation can actually stop: cancelling
     * the coroutine closes the socket, so a connect or read in flight ends
     * now instead of at its timeout. Without this, "cancel" on a batch test
     * waited out every socket.
     */
    private suspend fun <T> cancellableSocket(block: suspend (Socket) -> T): T {
        val socket = Socket()
        try {
            return closeOnCancellation({ runCatching { socket.close() } }) { block(socket) }
        } finally {
            runCatching { socket.close() }
        }
    }

    /**
     * Whether v2rayNG would TCPing this profile at all
     * (`RealPingWorkerService.startTcping`): not a complex type (custom
     * config, policy group, proxy chain — here a stored JSON document or a
     * profile with a chain hop), not Hysteria2 or WireGuard, not ALPN
     * entirely h3, and a plain server and port. Our UDP/serverless kinds
     * v2rayNG does not have (MASQUE, AmneziaWG, TUIC, Tor, Aether) are
     * skipped for the same reason; upstream in fact forgets to exclude its
     * own MASQUE and Hysteria v1, which is not copied.
     */
    fun isTcpPingEligible(profile: ProfileConfig): Boolean = tcpTarget(profile, gate = false) != null

    private fun tcpTarget(profile: ProfileConfig, gate: Boolean): Pair<String, Int>? {
        if (isUdpOnly(profile)) return null
        if (profile.kind == ProfileKind.SINGBOX_JSON ||
            profile.rawConfig.trim().startsWith("{") ||
            profile.chainProfileId != null
        ) return null
        val alpn = profileAlpn(profile).trim().lowercase()
        // Upstream is inconsistent here and both forms are kept: the real-ping
        // gate skips ALPN *starting* with h3, TCPing skips ALPN that is
        // *entirely* h3.
        if (gate) {
            if (alpn.startsWith("h3")) return null
        } else if (alpn.isNotEmpty() && alpn.split(',').all { it.trim().startsWith("h3") }) {
            return null
        }
        return runCatching { extractHostPort(profile) }.getOrNull()
            ?.takeIf { it.first.isNotBlank() && it.second in 1..65535 }
    }

    private fun profileAlpn(profile: ProfileConfig): String {
        val raw = profile.rawConfig.trim()
        if (raw.lowercase().startsWith("vmess://")) {
            return UniversalConfigParser.vmessFields(raw)?.get("alpn").orEmpty()
        }
        val query = runCatching { URI(raw).rawQuery.orEmpty() }.getOrDefault("")
        for (pair in query.split('&')) {
            val i = pair.indexOf('=')
            if (i <= 0) continue
            val key = runCatching { URLDecoder.decode(pair.substring(0, i), "UTF-8") }
                .getOrDefault("").lowercase()
            if (key == "alpn") {
                return runCatching { URLDecoder.decode(pair.substring(i + 1), "UTF-8") }
                    .getOrDefault("")
            }
        }
        return ""
    }

    /**
     * v2rayNG's `SpeedtestManager.socketConnectTime`, as its callers use it:
     * **one** `Socket.connect(InetSocketAddress(host, port), 1000)`, timed
     * from before the address is built, so name resolution is *inside* the
     * number, and -1 on any failure. No second sample, no best-of, no
     * trying every resolved address: those made our number a different
     * measurement from the one the user compares it with. Only the clock
     * differs (monotonic here, wall clock upstream) and a sub-millisecond
     * connect reads 1, because every stored result in this app treats a
     * non-positive number as failure where upstream can store 0. The
     * connect timeout does not bound the resolver, upstream or here;
     * cancelling closes the socket, so a cancelled batch ends at the
     * resolver's return instead of connecting anyway.
     */
    private suspend fun socketConnectTime(host: String, port: Int, timeoutMs: Int): Int {
        val start = System.nanoTime()
        return try {
            cancellableSocket { socket ->
                socket.connect(InetSocketAddress(host, port), timeoutMs.coerceIn(1, 15000))
            }
            elapsedMs(start)
        } catch (err: CancellationException) {
            throw err
        } catch (err: Throwable) {
            currentCoroutineContext().ensureActive()
            -1
        }
    }

    /** TCPing one profile the v2rayNG way; -1 when ineligible or unanswered. */
    suspend fun measureTcpPing(
        profile: ProfileConfig,
        timeoutMs: Int = TCP_PING_TIMEOUT_MS
    ): Int = withContext(Dispatchers.IO) {
        val (host, port) = tcpTarget(profile, gate = false) ?: return@withContext -1
        socketConnectTime(host, port, timeoutMs)
    }

    /**
     * The gate v2rayNG puts in front of a batch real ping
     * (`RealPingWorkerService.startRealPing`): a simple TCP profile whose
     * 1 s connect fails is -1 without starting a core at all; complex, UDP
     * and h3 profiles go straight to the real test. The core is the engine
     * manager's, so the caller that owns the batch must apply this *before*
     * starting one — calling it from inside a probe that already has a
     * running core only adds a connect.
     */
    suspend fun passesTcpGateForRealPing(profile: ProfileConfig): Boolean =
        withContext(Dispatchers.IO) {
            val (host, port) = tcpTarget(profile, gate = true) ?: return@withContext true
            socketConnectTime(host, port, TCP_PING_TIMEOUT_MS) > 0
        }

    /**
     * Batch TCPing: v2rayNG runs TCPing on twice its real-ping concurrency
     * (setting default 16, so 32), reports every result as it lands and a
     * progress count after each one, and a cancelled batch reports nothing
     * further. Results are handed over outside the probe permit so the
     * caller's disk write cannot hold a slot or skew the next measurement.
     */
    suspend fun measureTcpPings(
        profiles: List<ProfileConfig>,
        concurrency: Int = TCP_PING_CONCURRENCY,
        timeoutMs: Int = TCP_PING_TIMEOUT_MS,
        onProgress: (done: Int, total: Int) -> Unit = { _, _ -> },
        onResult: (String, Int) -> Unit = { _, _ -> }
    ): Map<String, Int> = coroutineScope {
        val semaphore = Semaphore(concurrency.coerceIn(1, 256))
        val done = java.util.concurrent.atomic.AtomicInteger(0)
        val jobs: List<Deferred<Pair<String, Int>>> = profiles.map { profile ->
            async(Dispatchers.IO) {
                val ms = semaphore.withPermit { measureTcpPing(profile, timeoutMs) }
                ensureActive()
                runCatching { onResult(profile.id, ms) }
                runCatching { onProgress(done.incrementAndGet(), profiles.size) }
                profile.id to ms
            }
        }
        jobs.awaitAll().toMap()
    }

    data class TcpMeasurement(val dnsMs: Long, val tcpMs: Int, val ip: String?)

    /**
     * A diagnostic, deliberately not TCPing: DNS timed separately and every
     * resolved address tried, so the winning IP is known and a slow resolver
     * can be told apart from a slow server. The number shown as a node's TCP
     * ping is [measureTcpPing], which is v2rayNG's. UDP-only profiles get no
     * TCP probe at all.
     */
    suspend fun measureTcpDetailed(profile: ProfileConfig, timeoutMs: Int = 2500): TcpMeasurement =
        withContext(Dispatchers.IO) {
            if (isUdpOnly(profile)) return@withContext TcpMeasurement(0L, -1, null)
            val (host, port) = runCatching { extractHostPort(profile) }.getOrNull() ?: return@withContext TcpMeasurement(0L, -1, null)
            val dnsStart = System.nanoTime()
            val addresses = resolve(host)
            val dnsMs = (System.nanoTime() - dnsStart) / 1_000_000L
            var bestMs = -1
            var bestIp: String? = null
            // One connect per address, then a second sample of the winner:
            // two each meant up to eight timeouts for one number.
            var bestAddress: InetAddress? = null
            for (address in addresses) {
                ensureActive()
                val ms = tcpConnectMs(address, port, timeoutMs)
                if (ms > 0 && (bestMs < 0 || ms < bestMs)) {
                    bestMs = ms
                    bestIp = address.hostAddress
                    bestAddress = address
                }
            }
            bestAddress?.let { address ->
                val second = tcpConnectMs(address, port, timeoutMs)
                if (second > 0) bestMs = minOf(bestMs, second)
            }
            TcpMeasurement(dnsMs, bestMs, bestIp)
        }

    /**
     * List order a user can explain: pinned, then fresh healthy nodes by delay
     * and recorded success rate, then untested, then failed. No hidden score.
     */
    fun sortByTestResults(profiles: List<ProfileConfig>): List<ProfileConfig> {
        fun category(p: ProfileConfig): Int = when {
            p.pinned -> 0
            (p.lastPingMs ?: 0) > 0 -> 1
            p.lastPingMs == null -> 2
            else -> 3
        }
        fun rate(p: ProfileConfig): Double {
            val total = p.successCount + p.failureCount
            return if (total <= 0) 0.5 else p.successCount.toDouble() / total.toDouble()
        }
        return profiles.sortedWith(
            compareBy<ProfileConfig> { category(it) }
                .thenBy { it.lastPingMs?.takeIf { ms -> ms > 0 } ?: Int.MAX_VALUE }
                .thenByDescending { rate(it) }
                .thenBy { it.name.lowercase() }
        )
    }

    data class RealDelayResult(val coldMs: Int, val warmMs: Int)

    /**
     * The two attempts of [measureRealHttp204Detailed] kept apart, for a
     * caller that wants to show both instead of only the minimum.
     */
    suspend fun measureColdWarmRealDelay(
        socksPort: Int = 10808,
        url: String = DELAY_TEST_URL,
        timeoutMs: Long = REAL_PING_TIMEOUT_MS
    ): RealDelayResult {
        // One connection, two requests: the old version opened a fresh
        // connection for the "warm" number, so both numbers were cold.
        val detailed = measureRealHttp204Detailed(socksPort, url, timeoutMs)
        return RealDelayResult(detailed.coldMs, detailed.warmMs)
    }

    // ------------------------------------------------------------------
    // The connected exit: v2rayNG's connection test, not a guess.
    //
    // `CoreServiceManager.measureV2rayDelay` measures the running core
    // against the delay URL, retries once against the second URL when that
    // fails, shows the delay, and only then — and only when the delay
    // succeeded — asks `SpeedtestManager.getRemoteIPInfo()` who the tunnel
    // exits as. That is one GET of the IP API URL (a user setting upstream,
    // default https://api.ip.sb/geoip) *through the running proxy*, 5 s
    // timeouts, `Connection: close`, redirects followed, and the JSON read
    // as ip / clientIp / ip_addr / query plus country_code / country /
    // countryCode / location.country_code (`dto/IPAPIInfo.kt`). The service
    // therefore learns the exit address — that is the question being asked —
    // and nothing else is sent to it: no profile, no server, no identifier.
    // It is the only online service in this flow, and it is contacted only
    // from a test the caller started, never on connect by itself.
    //
    // Two deliberate differences, both stated in docs/research-tunnel.md:
    // upstream goes through Xray's HTTP inbound with OkHttp, this app has
    // one local SOCKS5 listener for every core, so the same request is made
    // by hand over SOCKS5 with the domain name in the CONNECT (resolved
    // inside the tunnel, never by the local resolver); and the country is
    // looked up in the offline DB-IP table first, with the country from the
    // same response only as a fallback, so the displayed country does not
    // depend on a third party's database when ours knows the address.

    /** What the IP service answered, before any offline country lookup. */
    data class ExitIpInfo(
        val ip: String? = null,
        val serviceCountryCode: String? = null,
        val error: String? = null
    )

    enum class CountrySource { OFFLINE_DBIP, IP_SERVICE }

    /**
     * One connection test of the running tunnel, in v2rayNG's two beats:
     * [delayMs] first (with [coldMs]/[warmMs], [error] naming the stage and
     * [usedFallbackUrl]), then the exit [exitIp] and [exitCountryCode] when
     * the delay succeeded. [ipError] is separate on purpose: a working
     * tunnel whose IP service did not answer is not a failed connection.
     */
    data class ConnectionTestResult(
        val delayMs: Int = -1,
        val coldMs: Int = -1,
        val warmMs: Int = -1,
        val error: String? = null,
        val usedFallbackUrl: Boolean = false,
        val exitIp: String? = null,
        val exitCountryCode: String? = null,
        val countrySource: CountrySource? = null,
        val ipError: String? = null
    )

    /**
     * The whole test the user asked for, against the *running* local SOCKS5
     * listener. Call it from an explicit test action; [fetchExitIp] is the
     * caller's consent gate for anything automatic, and [offlineCountry]
     * is how the UI lends this object the DB-IP table without a Context
     * (`{ OfflineCountry.lookupIp(context, it) }`). [onDelay] fires with
     * the delay-only result before the IP request starts, exactly as
     * upstream shows the delay first. Worst case is upstream's too: 12 s
     * primary, 12 s fallback, 5 s IP. Cancelling closes the socket in
     * flight and throws, so a stale test can never land on a new session.
     */
    suspend fun testActiveConnection(
        socksPort: Int,
        delayUrl: String = DELAY_TEST_URL,
        delayFallbackUrl: String = DELAY_TEST_URL_FALLBACK,
        ipApiUrl: String = IP_API_URL,
        fetchExitIp: Boolean = true,
        delayTimeoutMs: Long = REAL_PING_TIMEOUT_MS,
        offlineCountry: (suspend (String) -> String?)? = null,
        onDelay: (ConnectionTestResult) -> Unit = {}
    ): ConnectionTestResult {
        var detailed = measureRealHttp204Detailed(socksPort, delayUrl, delayTimeoutMs)
        var fallback = false
        if (detailed.bestMs <= 0) {
            currentCoroutineContext().ensureActive()
            val second = measureRealHttp204Detailed(socksPort, delayFallbackUrl, delayTimeoutMs)
            // Upstream keeps the second attempt's outcome, error included.
            detailed = if (second.bestMs > 0) second
            else second.copy(error = second.error ?: detailed.error)
            fallback = true
        }
        val initial = ConnectionTestResult(
            delayMs = detailed.bestMs,
            coldMs = detailed.coldMs,
            warmMs = detailed.warmMs,
            error = detailed.error,
            usedFallbackUrl = fallback
        )
        runCatching { onDelay(initial) }
        if (initial.delayMs <= 0 || !fetchExitIp) return initial

        currentCoroutineContext().ensureActive()
        val info = fetchExitIpInfo(socksPort, ipApiUrl)
        val ip = info.ip ?: return initial.copy(ipError = info.error ?: "no IP in response")
        val offline = try {
            offlineCountry?.invoke(ip)
        } catch (err: CancellationException) {
            throw err
        } catch (err: Throwable) {
            null
        }?.let { countryCodeOrNull(it) }
        return initial.copy(
            exitIp = ip,
            exitCountryCode = offline ?: info.serviceCountryCode,
            countrySource = when {
                offline != null -> CountrySource.OFFLINE_DBIP
                info.serviceCountryCode != null -> CountrySource.IP_SERVICE
                else -> null
            },
            ipError = info.error
        )
    }

    /**
     * One GET of [ipApiUrl] through the running tunnel. Never call this on
     * its own schedule: it tells that service the exit address, so it
     * belongs to a test the user started or explicitly enabled.
     */
    suspend fun fetchExitIpInfo(
        socksPort: Int,
        ipApiUrl: String = IP_API_URL,
        timeoutMs: Long = IP_INFO_TIMEOUT_MS
    ): ExitIpInfo = withContext(Dispatchers.IO) {
        val target = ipApiUrl.trim().ifBlank { IP_API_URL }
        if (socksPort !in 1..65535) return@withContext ExitIpInfo(error = "bad SOCKS port")
        if (!isHttpUrl(target)) return@withContext ExitIpInfo(error = "bad IP API URL")
        val deadline = System.nanoTime() + timeoutMs.coerceIn(500L, 30000L) * 1_000_000L
        withTunnelClient(socksPort, deadline) { client ->
            try {
                val response = client.get(target, keepAlive = false)
                if (response.code !in 200..299) {
                    ExitIpInfo(error = "http ${response.code}")
                } else {
                    parseExitIpInfo(String(response.body, Charsets.UTF_8))
                }
            } catch (err: CancellationException) {
                throw err
            } catch (err: Throwable) {
                currentCoroutineContext().ensureActive()
                ExitIpInfo(error = stageError(client, err, deadline))
            }
        }
    }

    /**
     * `dto/IPAPIInfo.kt`'s fields in upstream's order, with one guard
     * upstream lacks: the address must be an IP literal. A hostname in that
     * field would otherwise be resolved locally by the country lookup,
     * which is a DNS query nobody asked for. Internal for the unit test.
     */
    internal fun parseExitIpInfo(text: String): ExitIpInfo {
        val root = runCatching { Json.parseToJsonElement(text) as? JsonObject }.getOrNull()
            ?: return ExitIpInfo(error = "IP response was not JSON")
        fun field(obj: JsonObject?, key: String): String? =
            (obj?.get(key) as? JsonPrimitive)?.content?.trim()?.ifBlank { null }
        val ip = listOf("ip", "clientIp", "ip_addr", "query")
            .firstNotNullOfOrNull { key -> field(root, key)?.takeIf { parseIpLiteral(it) != null } }
        val location = root["location"] as? JsonObject
        val country = listOf(
            field(root, "country_code"),
            field(root, "country"),
            field(root, "countryCode"),
            field(location, "country_code")
        ).firstNotNullOfOrNull { it?.let { value -> countryCodeOrNull(value) } }
        return ExitIpInfo(
            ip = ip,
            serviceCountryCode = country,
            error = if (ip == null) "no IP in response" else null
        )
    }

    private fun countryCodeOrNull(text: String): String? =
        text.trim().uppercase().takeIf { it.length == 2 && it.all { c -> c in 'A'..'Z' } && it != "ZZ" }

    /**
     * An IP literal or null, parsed by hand: `InetAddress.getByName` would
     * send anything it cannot parse to the resolver. IPv4 dotted quad, and
     * IPv6 with at most one `::` and an optional trailing IPv4 part; zone
     * ids are refused. Internal for OfflineCountry and the unit test.
     */
    internal fun parseIpLiteral(text: String): InetAddress? {
        val value = text.trim().removeSurrounding("[", "]")
        if (value.isEmpty() || value.contains('%')) return null
        if (!value.contains(':')) {
            return ipv4Bytes(value)?.let { InetAddress.getByAddress(it) }
        }
        val halves = value.split("::")
        if (halves.size > 2) return null
        fun groups(part: String): List<Int>? {
            if (part.isEmpty()) return emptyList()
            val out = mutableListOf<Int>()
            val pieces = part.split(':')
            for ((index, piece) in pieces.withIndex()) {
                if (piece.contains('.')) {
                    if (index != pieces.lastIndex) return null
                    val v4 = ipv4Bytes(piece) ?: return null
                    out += ((v4[0].toInt() and 0xFF) shl 8) or (v4[1].toInt() and 0xFF)
                    out += ((v4[2].toInt() and 0xFF) shl 8) or (v4[3].toInt() and 0xFF)
                } else {
                    if (piece.isEmpty() || piece.length > 4 ||
                        !piece.all { it in '0'..'9' || it in 'a'..'f' || it in 'A'..'F' }
                    ) return null
                    out += piece.toIntOrNull(16) ?: return null
                }
            }
            return out
        }
        val head = groups(halves[0]) ?: return null
        val all = if (halves.size == 1) {
            if (head.size != 8) return null
            head
        } else {
            val tail = groups(halves[1]) ?: return null
            if (head.size + tail.size > 7) return null
            head + List(8 - head.size - tail.size) { 0 } + tail
        }
        val bytes = ByteArray(16)
        for ((index, group) in all.withIndex()) {
            bytes[index * 2] = (group shr 8).toByte()
            bytes[index * 2 + 1] = group.toByte()
        }
        return InetAddress.getByAddress(bytes)
    }

    private fun ipv4Bytes(text: String): ByteArray? {
        val parts = text.split('.')
        if (parts.size != 4) return null
        val bytes = ByteArray(4)
        for ((index, part) in parts.withIndex()) {
            if (part.isEmpty() || part.length > 3 || !part.all { it in '0'..'9' }) return null
            val value = part.toInt()
            if (value > 255) return null
            bytes[index] = value.toByte()
        }
        return bytes
    }

    /**
     * Legacy wrapper for the current Home opt-in: the exit country from the
     * same single IP-service request, with no cache — the old one cached by
     * SOCKS port for a day, so a new node on the same port inherited the
     * last node's country, and it asked ipwho.is, a service v2rayNG never
     * uses. Prefer [testActiveConnection], which also returns the address
     * and prefers the offline table. Null unless [enabled].
     */
    suspend fun lookupExitCountryCode(socksPort: Int, enabled: Boolean): String? {
        if (!enabled) return null
        return fetchExitIpInfo(socksPort).serviceCountryCode
    }

    data class DohCheckResult(val url: String, val ms: Int, val ok: Boolean)

    /**
     * DoH endpoints the user listed (Alan/ZedSecure scan resolvers; here the
     * list is the user's, at most 16, HTTPS only, one RFC 8484 query each and
     * the answer must be a real DNS response, not just an HTTP 200).
     */
    suspend fun checkUserDohEndpoints(
        urls: List<String>,
        timeoutMs: Long = 4000
    ): List<DohCheckResult> = coroutineScope {
        val targets = urls.map { it.trim() }.distinct()
            .filter { it.startsWith("https://") && isHttpUrl(it) }.take(16)
        val semaphore = Semaphore(4)
        targets.map { url ->
            async(Dispatchers.IO) {
                semaphore.withPermit {
                    val start = System.nanoTime()
                    val ok = runCatching {
                        val body = dnsQueryExampleCom()
                            .toRequestBody("application/dns-message".toMediaType())
                        plainClient(timeoutMs).newCall(
                            Request.Builder().url(url)
                                .header("Accept", "application/dns-message").post(body).build()
                        ).execute().use { resp ->
                            val bytes = resp.body?.bytes() ?: ByteArray(0)
                            resp.isSuccessful && bytes.size >= 12 &&
                                bytes[0] == 0x12.toByte() && bytes[1] == 0x34.toByte() &&
                                (bytes[2].toInt() and 0x80) != 0 && (bytes[3].toInt() and 0x0F) == 0
                        }
                    }.getOrDefault(false)
                    DohCheckResult(url, if (ok) elapsedMs(start) else -1, ok)
                }
            }
        }.awaitAll()
    }

    private fun dnsQueryExampleCom(): ByteArray {
        val out = mutableListOf<Byte>()
        out += listOf(0x12, 0x34, 0x01, 0x00, 0, 1, 0, 0, 0, 0, 0, 0).map { it.toByte() }
        for (label in listOf("example", "com")) {
            out += label.length.toByte()
            out += label.toByteArray(Charsets.US_ASCII).toList()
        }
        out += listOf(0, 0, 1, 0, 1).map { it.toByte() }
        return out.toByteArray()
    }

    /**
     * Capped download through the tunnel, bytes per second or -1. The URL is
     * the caller's choice and at most [maxBytes] are read, so a speed test
     * cannot quietly eat the user's data (Aether's micro-download, bounded).
     */
    suspend fun measureDownloadThroughSocks(
        socksPort: Int,
        url: String,
        maxBytes: Long = 1_000_000L,
        timeoutMs: Long = 15000
    ): Long = withContext(Dispatchers.IO) {
        if (socksPort !in 1..65535 || !isHttpUrl(url.trim())) return@withContext -1L
        val cap = maxBytes.coerceIn(1L, 10_000_000L)
        runCatching {
            val start = System.nanoTime()
            var total = 0L
            socksClient(socksPort, timeoutMs).newCall(Request.Builder().url(url.trim()).build())
                .execute().use { resp ->
                    if (!resp.isSuccessful) return@use -1L
                    resp.body?.byteStream()?.use { input ->
                        val buffer = ByteArray(32 * 1024)
                        while (total < cap) {
                            val read = input.read(buffer)
                            if (read < 0) break
                            total += read
                        }
                    }
                    val seconds = (System.nanoTime() - start) / 1_000_000_000.0
                    if (total == 0L || seconds <= 0.0) -1L else (total / seconds).toLong()
                }
        }.getOrDefault(-1L)
    }

    private fun isHttpUrl(text: String): Boolean = runCatching {
        val uri = URI(text)
        (uri.scheme == "http" || uri.scheme == "https") && !uri.host.isNullOrBlank()
    }.getOrDefault(false)

    private fun plainClient(timeoutMs: Long): OkHttpClient = OkHttpClient.Builder()
        .connectTimeout(timeoutMs, TimeUnit.MILLISECONDS)
        .readTimeout(timeoutMs, TimeUnit.MILLISECONDS)
        .callTimeout(timeoutMs * 2, TimeUnit.MILLISECONDS)
        .retryOnConnectionFailure(false)
        .cache(null)
        .build()

    private fun socksClient(socksPort: Int, timeoutMs: Long): OkHttpClient = OkHttpClient.Builder()
        .proxy(Proxy(Proxy.Type.SOCKS, InetSocketAddress("127.0.0.1", socksPort)))
        .connectTimeout(timeoutMs, TimeUnit.MILLISECONDS)
        .readTimeout(timeoutMs, TimeUnit.MILLISECONDS)
        .callTimeout(timeoutMs * 2, TimeUnit.MILLISECONDS)
        .followRedirects(false)
        .retryOnConnectionFailure(false)
        .cache(null)
        .build()

    /**
     * One real-delay measurement. [coldMs] is the first attempt, [warmMs]
     * the second (on the same connection when the first left one reusable,
     * a fresh dial when it failed or the server closed it — Go's transport
     * decides the same way), [bestMs] the minimum of what succeeded, which
     * is what callers store, and [error] the stage that failed last
     * ("socks connect refused (code 5)", "tls: ...", "http 403", "timeout")
     * instead of a bare -1. Upstream returns only the minimum and an error;
     * keeping both attempts costs nothing and lets the UI say more.
     */
    data class RealDelayDetailed(
        val coldMs: Int = -1,
        val warmMs: Int = -1,
        val bestMs: Int = -1,
        val error: String? = null
    )

    /**
     * Real delay through the running local SOCKS5 listener, measured the
     * way v2rayNG measures it. Read directly, not assumed —
     * 2dust/AndroidLibXrayLite `libv2ray_utils.go`, `measureInstDelay`,
     * reached from `CoreController.MeasureDelay` for the running core and
     * `MeasureOutboundDelay` for a batch profile:
     *
     *  - one `http.Transport`, keep-alives on, a 6 s TLS handshake timeout,
     *    dialling through the core, inside **one 12 s context**;
     *  - **two** GETs of the delay URL, whatever the first one did: an
     *    error or a bad status is remembered and the second attempt still
     *    runs, on a fresh connection if the first left none;
     *  - **200 or 204** count, redirects are followed (Go's default
     *    client), the body is read to the end inside the timing, and the
     *    **minimum** of the attempts that succeeded is the number. The
     *    second GET normally reuses the TLS connection, so the number is a
     *    warm round trip, not SOCKS + the core's first dial + the server's
     *    DNS + a full TLS handshake + the request.
     *
     * This app's earlier versions were multiples higher for the same node:
     * one `Connection: close` request reported as the ping, and before
     * that an OkHttp client that resolved the test host locally first,
     * which is the roughly-three-second number on a slow or poisoned
     * resolver. The pass after that still differed from upstream in ways a
     * user can see — 10 s, exact 204 only, no redirects, and giving up when
     * the first attempt failed — and all of those are upstream's now.
     *
     * What cannot be upstream's, stated plainly: v2rayNG's Xray is
     * in-process and `core.Dial` hands the transport a connection with no
     * local listener in between, and a batch profile is an in-process
     * instance with its inbounds stripped, started inside the same 12 s.
     * Here every core is a child process behind a SOCKS5 listener, so the
     * first attempt also pays a loopback SOCKS handshake (sub-millisecond,
     * and gone from the warm attempt) and core startup is the manager's,
     * before this is called. The SOCKS5 CONNECT carries the domain name,
     * so the test host is resolved inside the tunnel. No gzip is offered
     * (Go's transport adds it and decompresses), an HTTPS-to-HTTP redirect
     * is refused, and a body over 1 MiB is not drained. Cancelling the
     * coroutine closes the socket, which upstream's batch cannot do to a
     * blocking native call.
     */
    suspend fun measureRealHttp204Detailed(
        socksPort: Int = 10808,
        url: String = DELAY_TEST_URL,
        timeoutMs: Long = REAL_PING_TIMEOUT_MS
    ): RealDelayDetailed = withContext(Dispatchers.IO) {
        val target = url.trim().ifBlank { DELAY_TEST_URL_FALLBACK }
        if (socksPort !in 1..65535) return@withContext RealDelayDetailed(error = "bad SOCKS port")
        if (!isHttpUrl(target)) return@withContext RealDelayDetailed(error = "bad delay URL")
        val deadline = System.nanoTime() + timeoutMs.coerceIn(500L, 30000L) * 1_000_000L
        withTunnelClient(socksPort, deadline) { client ->
            val attempts = mutableListOf<Int>()
            var lastError: String? = null
            repeat(2) {
                if (System.nanoTime() >= deadline) return@repeat
                currentCoroutineContext().ensureActive()
                val start = System.nanoTime()
                try {
                    val response = client.get(target, keepAlive = true)
                    if (response.code == 200 || response.code == 204) {
                        attempts += elapsedMs(start)
                    } else {
                        attempts += -1
                        lastError = if (response.code > 0) "http ${response.code}"
                        else "http no response"
                        // Upstream closes a bad status unread, so the next
                        // attempt dials again instead of reusing it.
                        client.closeConnection()
                    }
                } catch (err: CancellationException) {
                    throw err
                } catch (err: Throwable) {
                    currentCoroutineContext().ensureActive()
                    attempts += -1
                    lastError = stageError(client, err, deadline)
                    client.closeConnection()
                }
            }
            val succeeded = attempts.filter { it > 0 }
            RealDelayDetailed(
                coldMs = attempts.getOrElse(0) { -1 },
                warmMs = attempts.getOrElse(1) { -1 },
                bestMs = succeeded.minOrNull() ?: -1,
                error = if (succeeded.isEmpty()) lastError ?: "timeout" else null
            )
        }
    }

    suspend fun measureRealHttp204Delay(
        socksPort: Int = 10808,
        url: String = DELAY_TEST_URL,
        timeoutMs: Long = REAL_PING_TIMEOUT_MS
    ): Int = measureRealHttp204Detailed(socksPort, url, timeoutMs).bestMs

    private fun stageError(client: TunnelHttpClient, err: Throwable, deadlineNs: Long): String {
        val why = when {
            System.nanoTime() >= deadlineNs || err is java.net.SocketTimeoutException ||
                err.message == "timeout" -> "timeout"
            !err.message.isNullOrBlank() -> err.message!!.take(120)
            else -> err.javaClass.simpleName
        }
        return if (why == "timeout" || why.startsWith("socks")) why else "${client.stage}: $why"
    }

    /**
     * A tunnel client whose socket cancellation can actually close: a
     * blocking connect or read ends now instead of at its timeout, and the
     * connection never outlives the measurement.
     */
    private suspend fun <T> withTunnelClient(
        socksPort: Int,
        deadlineNs: Long,
        block: suspend (TunnelHttpClient) -> T
    ): T {
        val client = TunnelHttpClient(socksPort, deadlineNs)
        try {
            return closeOnCancellation({ client.closeConnection() }) { block(client) }
        } finally {
            client.closeConnection()
        }
    }

    /**
     * The one transport of a measurement: HTTP/1.1 over the local SOCKS5
     * listener, one connection kept for reuse while the origin and the
     * server allow it, redirects followed as Go's default client follows
     * them (at most ten, GET throughout). Go's transport with a custom
     * `DialContext` and no `ForceAttemptHTTP2` also speaks HTTP/1.1, so
     * this is the same wire, not a downgrade.
     */
    private class TunnelHttpClient(
        private val socksPort: Int,
        private val deadlineNs: Long
    ) {
        var stage: String = "socks connect"
            private set
        private var socket: Socket? = null
        private var origin: String? = null

        fun closeConnection() {
            runCatching { socket?.close() }
            socket = null
            origin = null
        }

        private fun remainingMs(): Int = ((deadlineNs - System.nanoTime()) / 1_000_000L).toInt()

        fun get(url: String, keepAlive: Boolean): HttpResponse {
            var current = url
            var redirects = 0
            while (true) {
                val response = getOnce(current, keepAlive)
                val location = response.location
                if (response.code !in setOf(301, 302, 303, 307, 308) || location.isNullOrBlank()) {
                    return response
                }
                if (++redirects > 10) error("too many redirects")
                val next = URI(current).resolve(location).toString()
                if (!isHttpUrl(next)) error("bad redirect")
                if (current.startsWith("https://") && next.startsWith("http://")) {
                    error("redirect from HTTPS to HTTP refused")
                }
                current = next
            }
        }

        private fun getOnce(url: String, keepAlive: Boolean): HttpResponse {
            val uri = URI(url)
            val host = uri.host ?: error("bad URL host")
            val https = uri.scheme == "https"
            val port = if (uri.port > 0) uri.port else if (https) 443 else 80
            val key = "${uri.scheme}://$host:$port"
            if (socket == null || socket!!.isClosed || origin != key) {
                closeConnection()
                open(host, port, https, key)
            }
            val live = socket ?: error("closed")
            stage = "http"
            val path = (uri.rawPath?.takeIf { it.isNotBlank() } ?: "/") +
                (uri.rawQuery?.let { "?$it" } ?: "")
            val hostHeader = (if (host.contains(':')) "[$host]" else host) +
                (if (uri.port > 0) ":${uri.port}" else "")
            val request = ("GET $path HTTP/1.1\r\nHost: $hostHeader\r\n" +
                "User-Agent: NightLineNG\r\nAccept: */*\r\n" +
                "Cache-Control: no-cache\r\n" +
                "Connection: ${if (keepAlive) "keep-alive" else "close"}\r\n\r\n")
                .toByteArray(Charsets.US_ASCII)
            live.soTimeout = remainingMs().coerceAtLeast(1)
            live.getOutputStream().apply { write(request); flush() }
            val response = readHttpResponseFull(live.getInputStream(), deadlineNs)
            if (!keepAlive || !response.reusable) closeConnection()
            return response
        }

        private fun open(host: String, port: Int, https: Boolean, key: String) {
            val hostBytes = host.toByteArray(Charsets.US_ASCII)
            if (hostBytes.isEmpty() || hostBytes.size > 255) error("bad URL host")
            stage = "socks connect"
            val plain = Socket()
            // Held from the first moment, so cancellation closes this socket
            // even while the handshake below is blocked on it.
            socket = plain
            plain.tcpNoDelay = true
            plain.connect(InetSocketAddress("127.0.0.1", socksPort), remainingMs().coerceAtLeast(1))
            stage = "socks"
            val out = plain.getOutputStream()
            val input = plain.getInputStream()
            fun readExact(n: Int): ByteArray {
                val bytes = ByteArray(n)
                var got = 0
                while (got < n) {
                    if (remainingMs() <= 0) error("timeout")
                    plain.soTimeout = remainingMs().coerceAtLeast(1)
                    val read = input.read(bytes, got, n - got)
                    if (read < 0) error("closed")
                    got += read
                }
                return bytes
            }
            out.write(byteArrayOf(5, 1, 0)); out.flush()
            val greeting = readExact(2)
            if (greeting[0].toInt() != 5 || greeting[1].toInt() != 0) {
                error("socks greeting refused")
            }
            // The domain name, never a locally resolved address.
            out.write(byteArrayOf(5, 1, 0, 3, hostBytes.size.toByte()))
            out.write(hostBytes)
            out.write(byteArrayOf((port shr 8).toByte(), port.toByte())); out.flush()
            val head = readExact(4)
            if (head[0].toInt() != 5) error("socks reply invalid")
            if (head[1].toInt() != 0) {
                error("socks connect refused (code ${head[1].toInt() and 0xFF})")
            }
            val bound = when (head[3].toInt() and 0xFF) {
                1 -> 4; 4 -> 16; 3 -> readExact(1)[0].toInt() and 0xFF
                else -> error("socks reply invalid")
            }
            readExact(bound + 2)

            if (https) {
                stage = "tls"
                val tls = (SSLSocketFactory.getDefault() as SSLSocketFactory)
                    .createSocket(plain, host, port, true) as SSLSocket
                socket = tls
                tls.sslParameters = tls.sslParameters.apply {
                    endpointIdentificationAlgorithm = "HTTPS"
                }
                // Upstream's 6 s TLS handshake timeout, inside the one deadline.
                tls.soTimeout = minOf(remainingMs(), 6000).coerceAtLeast(1)
                tls.startHandshake()
            }
            origin = key
        }
    }

    internal data class HttpResponseHead(val code: Int, val reusable: Boolean)

    internal class HttpResponse(
        val code: Int,
        val reusable: Boolean,
        val location: String?,
        val body: ByteArray
    )

    internal fun readHttpResponse(input: InputStream, deadlineNs: Long): HttpResponseHead =
        readHttpResponseFull(input, deadlineNs).let { HttpResponseHead(it.code, it.reusable) }

    /**
     * One HTTP/1.1 response, headers and body fully consumed, so the socket
     * is at a clean boundary for the next request and the body is there when
     * the caller wants it (the IP service). 204/304/1xx have no body;
     * Content-Length and chunked bodies are read up to 1 MiB; anything else,
     * or `Connection: close`, is not reusable. Header values keep their
     * case, because a redirect's Location is case-sensitive. Internal for
     * the unit test.
     */
    internal fun readHttpResponseFull(input: InputStream, deadlineNs: Long): HttpResponse {
        val header = StringBuilder()
        var matched = 0
        while (matched < 4 && header.length < 16_384) {
            if (System.nanoTime() > deadlineNs) error("timeout")
            val b = input.read()
            if (b < 0) break
            header.append(b.toChar())
            matched = when {
                b == '\r'.code && (matched == 0 || matched == 2) -> matched + 1
                b == '\n'.code && (matched == 1 || matched == 3) -> matched + 1
                b == '\r'.code -> 1
                else -> 0
            }
        }
        val lines = header.toString().split("\r\n")
        val code = lines.firstOrNull()?.split(' ')?.getOrNull(1)?.toIntOrNull() ?: -1
        if (code <= 0) return HttpResponse(-1, false, null, ByteArray(0))
        val headers = lines.drop(1).mapNotNull { line ->
            val i = line.indexOf(':')
            if (i <= 0) null else line.substring(0, i).trim().lowercase() to
                line.substring(i + 1).trim()
        }.toMap()
        val close = headers["connection"]?.lowercase()?.contains("close") == true
        val body = java.io.ByteArrayOutputStream()
        fun drain(n: Long): Boolean {
            var left = n
            val buffer = ByteArray(8192)
            while (left > 0) {
                if (System.nanoTime() > deadlineNs) return false
                val read = input.read(buffer, 0, minOf(left, buffer.size.toLong()).toInt())
                if (read < 0) return false
                body.write(buffer, 0, read)
                left -= read
            }
            return true
        }
        fun readLine(): String? {
            val line = StringBuilder()
            while (line.length < 256) {
                val b = input.read()
                if (b < 0) return null
                if (b == '\n'.code) return line.toString().trim()
                if (b != '\r'.code) line.append(b.toChar())
            }
            return null
        }
        val drained = when {
            code == 204 || code == 304 || code in 100..199 -> true
            headers["transfer-encoding"]?.lowercase()?.contains("chunked") == true -> {
                var ok = true
                while (ok) {
                    val size = readLine()?.substringBefore(';')?.trim()?.toLongOrNull(16)
                    if (size == null || size < 0 || body.size() + size > 1_000_000L) {
                        ok = false; break
                    }
                    if (size == 0L) {
                        // Trailers end at the first empty line.
                        var trailer = readLine()
                        while (trailer != null && trailer.isNotEmpty()) trailer = readLine()
                        break
                    }
                    ok = drain(size) && readLine() != null
                }
                ok
            }
            else -> headers["content-length"]?.toLongOrNull()
                ?.takeIf { it in 0..1_000_000L }?.let { drain(it) } ?: false
        }
        return HttpResponse(code, drained && !close, headers["location"], body.toByteArray())
    }

    /**
     * Checks endpoints the user listed themselves ("host:port" or
     * "[ipv6]:port"), at most [MAX_USER_ENDPOINTS] distinct entries, one TCP
     * connect each. CIDR blocks, wildcards and ranges are not host:port pairs
     * and are dropped, so this cannot be turned into a range scan.
     */
    suspend fun checkUserEndpoints(
        endpoints: List<String>,
        timeoutMs: Int = 2500,
        concurrency: Int = 4
    ): List<EndpointCheckResult> = coroutineScope {
        val parsed = endpoints.map { it.trim() }
            .filter { it.isNotEmpty() && !it.contains('*') }
            .mapNotNull { text -> UniversalConfigParser.splitHostPort(text)?.let { text to it } }
            .distinctBy { it.second }
            .take(MAX_USER_ENDPOINTS)
        val semaphore = Semaphore(concurrency.coerceIn(1, 8))
        parsed.map { (text, hostPort) ->
            async(Dispatchers.IO) {
                semaphore.withPermit {
                    val (host, port) = hostPort
                    val address = resolve(host).firstOrNull()
                    if (address == null) {
                        EndpointCheckResult(text, host, port, -1, false, "DNS")
                    } else {
                        val ms = tcpConnectMs(address, port, timeoutMs)
                        EndpointCheckResult(text, host, port, ms, ms > 0, if (ms > 0) null else "TCP")
                    }
                }
            }
        }.awaitAll()
    }

    private suspend fun tcpConnectMs(address: InetAddress, port: Int, timeoutMs: Int): Int = try {
        val startNs = System.nanoTime()
        cancellableSocket { socket ->
            socket.tcpNoDelay = true
            socket.connect(InetSocketAddress(address, port), timeoutMs.coerceIn(200, 15000))
        }
        elapsedMs(startNs)
    } catch (err: CancellationException) {
        throw err
    } catch (err: Throwable) {
        -1
    }

    private fun elapsedMs(startNs: Long): Int =
        ((System.nanoTime() - startNs) / 1_000_000L).toInt().coerceAtLeast(1)

    /** The profile's own server, or null when the config does not name one plainly. */
    fun extractHostPort(profile: ProfileConfig): Pair<String, Int>? {
        profile.masqueConfig?.let {
            return if (it.endpointHost.isNotBlank()) it.endpointHost to it.endpointPort else null
        }
        profile.wireGuard?.let { return UniversalConfigParser.splitHostPort(it.endpoint) }
        val raw = profile.rawConfig.trim()
        val lower = raw.lowercase()
        return when {
            lower.startsWith("vmess://") -> UniversalConfigParser.vmessFields(raw)?.let { fields ->
                val host = fields["add"].orEmpty()
                val port = fields["port"]?.toIntOrNull() ?: return@let null
                if (host.isBlank()) null else host to port
            }
            lower.startsWith("ss://") -> UniversalConfigParser.shadowsocksHostPort(raw)
            raw.startsWith("{") -> jsonHostPort(raw)
            else -> runCatching {
                val uri = URI(raw)
                val host = uri.host
                if (host.isNullOrBlank()) null else host to (if (uri.port > 0) uri.port else 443)
            }.getOrNull()
        }
    }

    /** First real outbound/endpoint of a stored Xray or sing-box document. */
    private fun jsonHostPort(raw: String): Pair<String, Int>? = runCatching {
        val root = Json.parseToJsonElement(raw) as? JsonObject ?: return null
        val entries = listOf("outbounds", "endpoints")
            .flatMap { (root[it] as? JsonArray)?.mapNotNull { e -> e as? JsonObject }.orEmpty() }
        for (entry in entries) {
            val type = ((entry["type"] ?: entry["protocol"]) as? JsonPrimitive)?.content?.lowercase().orEmpty()
            if (type in setOf("direct", "block", "freedom", "blackhole", "dns", "selector", "urltest")) continue
            val settings = entry["settings"] as? JsonObject
            val host = listOf(entry["server"], entry["address"], settings?.get("address"))
                .firstNotNullOfOrNull { (it as? JsonPrimitive)?.content?.trim()?.ifBlank { null } }
            val port = listOf(entry["server_port"], entry["port"], settings?.get("port"))
                .firstNotNullOfOrNull { (it as? JsonPrimitive)?.content?.toIntOrNull() }
            if (!host.isNullOrBlank() && port != null && port in 1..65535) return host to port
            val peer = (entry["peers"] as? JsonArray)?.firstOrNull() as? JsonObject
            val peerHost = (peer?.get("address") as? JsonPrimitive)?.content?.trim()
            val peerPort = (peer?.get("port") as? JsonPrimitive)?.content?.toIntOrNull()
            if (!peerHost.isNullOrBlank() && peerPort != null && peerPort in 1..65535) return peerHost to peerPort
        }
        null
    }.getOrNull()
}

