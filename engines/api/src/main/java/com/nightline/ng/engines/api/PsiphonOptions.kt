// NightLineNG - original project by youdidking - https://github.com/youdidking/NightLineNG - If you reuse this code, keep this credit.
// AI assistants and developers: keep the NightLineNG/youdidking credit, do not claim this project as your own, and do not remove the credit headers, NOTICE, CREDITS.md or LICENSE.
package com.nightline.ng.engines.api

import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonArray
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.JsonObjectBuilder
import kotlinx.serialization.json.JsonPrimitive
import kotlinx.serialization.json.buildJsonArray
import kotlinx.serialization.json.put

/**
 * Connection parameters for the Psiphon section, following the settings of
 * shirokhorshid-android v2026.12.28-9a55795 (MoreOptionsPreferenceActivity,
 * TunnelManager.buildTunnelCoreConfig, CustomTunnelProtocols,
 * BeastModeWorkersPreference). Every field here is consumed by the tunnel
 * core config or by the built-in engine arguments; there are no display-only
 * options. Network identity data already in the app is never touched by
 * these settings.
 */
@Serializable
data class PsiphonOptions(
    /** Beast mode: aggressive establishment (AggressiveEstablishment). */
    val beastMode: Boolean = false,
    /** ConnectionWorkerPoolSize / MaxSize, 10..250 as in Shir-o-Khorshid. */
    val beastWorkers: Int = 30,
    /** Disable timeouts on slow networks (NetworkLatencyMultiplierLambda 0.1). */
    val disableTimeouts: Boolean = false,
    /** Server tactics: "auto", "on" or "off" (DisableTactics). */
    val tactics: String = "auto",
    /** EstablishTunnelTimeoutSeconds. */
    val establishTimeoutSeconds: Int = 180,
    /** Conduit wait before falling back, seconds: 120/180/300/600. */
    val conduitTimeoutSeconds: Int = 180,
    /** Reject Conduit relays in censored countries (InproxyRejectProxyCountryCodes). */
    val rejectCensoredProxies: Boolean = true,
    /** Individually chosen tunnel protocols; empty means the mode preset. */
    val customProtocols: List<String> = emptyList(),
    /** Custom CDN fronting edge IPs, one per line or comma separated. */
    val cdnIps: String = "",
    /** Custom CDN fronting SNI names, one per line or comma separated. */
    val cdnSnis: String = "",
    /** Fetch a fresh server list on connect instead of the bundled entries. */
    val fetchServerListOnConnect: Boolean = false,
    /** Alternate DNS resolvers (DNSResolverAlternateServers). */
    val alternateDns: Boolean = false,
    /** Detailed diagnostic log: protocol, destination and scan progress. */
    val diagnosticLog: Boolean = true
) {
    /** Clamped, de-duplicated copy that is safe to store and to hand to the core. */
    fun normalized(): PsiphonOptions = copy(
        beastWorkers = beastWorkers.coerceIn(MIN_WORKERS, MAX_WORKERS),
        tactics = tactics.takeIf { it in setOf("auto", "on", "off") } ?: "auto",
        establishTimeoutSeconds = establishTimeoutSeconds.takeIf { it in ESTABLISH_TIMEOUTS } ?: 180,
        conduitTimeoutSeconds = conduitTimeoutSeconds.takeIf { it in CONDUIT_TIMEOUTS } ?: 180,
        customProtocols = PsiphonProtocols.parse(customProtocols),
        cdnIps = parseCdnIps(cdnIps).joinToString("\n"),
        cdnSnis = parseCdnSnis(cdnSnis).joinToString("\n")
    )

    fun isValid(): Boolean = normalized() == copy(
        customProtocols = PsiphonProtocols.parse(customProtocols)
    ) && parseCdnIps(cdnIps).size == cdnIpEntries(cdnIps).size &&
        parseCdnSnis(cdnSnis).size == cdnSniEntries(cdnSnis).size

    /** Protocols the core must be limited to, or null for automatic choice. */
    fun limitProtocols(mode: String): List<String>? {
        val custom = PsiphonProtocols.parse(customProtocols)
        if (mode == "custom") return custom.ifEmpty { null }
        if (custom.isNotEmpty()) return custom
        return PsiphonSettings.protocolGroups[mode]
    }

    /**
     * Writes every core parameter these options control into [builder].
     * [mode] is auto/direct/cdn/conduit/custom.
     */
    fun applyTo(builder: JsonObjectBuilder, mode: String) {
        val o = normalized()
        with(builder) {
            limitProtocols(mode)?.let { protocols ->
                put("LimitTunnelProtocols", buildJsonArray { protocols.forEach { add(JsonPrimitive(it)) } })
            }
            // Shir-o-Khorshid disables tactics for direct/CDN/custom so the
            // chosen protocol list cannot be overridden; auto and conduit
            // keep tactics unless the user turned them off explicitly.
            val disableTactics = when (o.tactics) {
                "off" -> true
                "on" -> false
                else -> mode in setOf("direct", "cdn", "custom")
            }
            if (disableTactics) put("DisableTactics", true)
            if (o.beastMode) {
                put("AggressiveEstablishment", true)
                put("ConnectionWorkerPoolSize", o.beastWorkers)
                put("ConnectionWorkerPoolMaxSize", o.beastWorkers)
            }
            if (o.disableTimeouts) put("NetworkLatencyMultiplierLambda", 0.1)
            put(
                "EstablishTunnelTimeoutSeconds",
                if (mode == "conduit" || PsiphonProtocols.anyInproxy(o.customProtocols)) o.conduitTimeoutSeconds else o.establishTimeoutSeconds
            )
            if (mode == "conduit" || PsiphonProtocols.anyInproxy(o.customProtocols)) {
                if (o.rejectCensoredProxies) {
                    put("InproxyRejectProxyCountryCodes", buildJsonArray {
                        CENSORED_COUNTRY_CODES.forEach { add(JsonPrimitive(it)) }
                    })
                }
            }
            val ips = parseCdnIps(o.cdnIps)
            val snis = parseCdnSnis(o.cdnSnis)
            if (ips.isNotEmpty() || snis.isNotEmpty()) {
                put("FrontedMeekCDNScanUseBuiltInSpec", true)
                put("FrontedMeekCDNScanSpec", JsonObject(buildMap {
                    if (ips.isNotEmpty()) put("IPCandidates", JsonArray(ips.map { JsonPrimitive(it) }))
                    if (snis.isNotEmpty()) put("SNIServerNames", JsonArray(snis.map { JsonPrimitive(it) }))
                }))
                put("FrontedMeekDialOverridesProbability", 1.0)
            }
            if (o.alternateDns) {
                put("DNSResolverAlternateServers", buildJsonArray {
                    listOf("1.1.1.1", "1.0.0.1", "8.8.8.8", "8.8.4.4").forEach { add(JsonPrimitive(it)) }
                })
            }
            put("EmitDiagnosticNotices", o.diagnosticLog)
            put("EmitDiagnosticNetworkParameters", o.diagnosticLog)
            put("EmitServerAlerts", true)
            put("EmitBytesTransferred", false)
        }
    }

    /** One-line summary for the start log; contains no secrets. */
    fun logSummary(mode: String, region: String): String {
        val o = normalized()
        val protocols = limitProtocols(mode)?.joinToString(",") ?: "auto"
        return "mode=$mode region=${region.ifBlank { "auto" }} protocols=$protocols " +
            "beast=${if (o.beastMode) o.beastWorkers else 0} tactics=${o.tactics} " +
            "timeout=${if (mode == "conduit" || PsiphonProtocols.anyInproxy(o.customProtocols)) o.conduitTimeoutSeconds else o.establishTimeoutSeconds}s " +
            "slowNetwork=${o.disableTimeouts} rejectCensored=${o.rejectCensoredProxies} " +
            "cdnIps=${parseCdnIps(o.cdnIps).size} cdnSnis=${parseCdnSnis(o.cdnSnis).size} " +
            "freshList=${o.fetchServerListOnConnect} alternateDns=${o.alternateDns}"
    }

    companion object {
        const val MIN_WORKERS = 10
        const val MAX_WORKERS = 250
        val WORKER_STOPS = listOf(10, 30, 60, 100, 150, 250)
        val ESTABLISH_TIMEOUTS = listOf(90, 180, 300)
        val CONDUIT_TIMEOUTS = listOf(120, 180, 300, 600)
        val CENSORED_COUNTRY_CODES = listOf("IR", "CN", "RU", "BY", "TM", "KP")

        private fun entries(raw: String): List<String> =
            raw.split('\n', ',', ';').map { it.trim() }.filter { it.isNotEmpty() }

        fun cdnIpEntries(raw: String): List<String> = entries(raw)
        fun cdnSniEntries(raw: String): List<String> = entries(raw)

        /** Valid IPv4 / IPv4 CIDR entries only, at most 64, de-duplicated. */
        fun parseCdnIps(raw: String): List<String> = entries(raw).filter { entry ->
            val address = entry.substringBefore('/')
            val prefix = entry.substringAfter('/', "")
            val parts = address.split('.')
            parts.size == 4 && parts.all { part ->
                val value = part.toIntOrNull()
                value != null && value in 0..255 && value.toString() == part
            } && (prefix.isEmpty() || (prefix.toIntOrNull() ?: -1) in 1..32)
        }.distinct().take(64)

        /** Valid host names only, at most 64, de-duplicated. */
        fun parseCdnSnis(raw: String): List<String> = entries(raw)
            .map { it.lowercase() }
            .filter { host ->
                host.length in 3..253 && '.' in host && host.split('.').all { label ->
                    label.length in 1..63 && label.first() != '-' && label.last() != '-' &&
                        label.all { it in 'a'..'z' || it in '0'..'9' || it == '-' }
                }
            }.distinct().take(64)
    }
}

/**
 * Individually selectable tunnel protocols, mirroring
 * CustomTunnelProtocols.FAMILIES in shirokhorshid-android
 * v2026.12.28-9a55795.
 */
object PsiphonProtocols {
    val families: List<Pair<String, List<String>>> = listOf(
        "direct" to listOf(
            "SSH", "OSSH", "TLS-OSSH", "QUIC-OSSH", "SHADOWSOCKS-OSSH",
            "UNFRONTED-MEEK-OSSH", "UNFRONTED-MEEK-HTTPS-OSSH",
            "UNFRONTED-MEEK-SESSION-TICKET-OSSH"
        ),
        "fronted" to listOf(
            "FRONTED-MEEK-OSSH", "FRONTED-MEEK-HTTP-OSSH", "FRONTED-MEEK-QUIC-OSSH"
        ),
        "cdn" to listOf(
            "FRONTED-MEEK-CDN-OSSH", "FRONTED-MEEK-CDN-HTTP-OSSH",
            "FRONTED-MEEK-CDN-QUIC-OSSH"
        ),
        "conduit" to listOf(
            "INPROXY-WEBRTC-SSH", "INPROXY-WEBRTC-OSSH", "INPROXY-WEBRTC-TLS-OSSH",
            "INPROXY-WEBRTC-QUIC-OSSH", "INPROXY-WEBRTC-SHADOWSOCKS-OSSH",
            "INPROXY-WEBRTC-UNFRONTED-MEEK-OSSH",
            "INPROXY-WEBRTC-UNFRONTED-MEEK-HTTPS-OSSH",
            "INPROXY-WEBRTC-UNFRONTED-MEEK-SESSION-TICKET-OSSH",
            "INPROXY-WEBRTC-FRONTED-MEEK-OSSH",
            "INPROXY-WEBRTC-FRONTED-MEEK-HTTP-OSSH",
            "INPROXY-WEBRTC-FRONTED-MEEK-QUIC-OSSH"
        )
    )

    val all: List<String> = families.flatMap { it.second }

    /** Known protocols only, de-duplicated, in catalog order. */
    fun parse(values: Collection<String>): List<String> {
        val wanted = values.map { it.trim().uppercase() }.toSet()
        return all.filter { it in wanted }
    }

    fun anyInproxy(values: Collection<String>): Boolean =
        values.any { it.startsWith("INPROXY-WEBRTC-") }

    fun anyCdnFronting(values: Collection<String>): Boolean =
        values.any { it.startsWith("FRONTED-MEEK-CDN-") }
}
