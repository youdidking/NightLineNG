package com.nightline.ng.data.manual

import com.nightline.ng.engines.api.ProfileConfig
import com.nightline.ng.engines.api.ProfileKind
import com.nightline.ng.engines.api.ProfileOptionRules
import java.util.UUID

/**
 * Bounded launch variants for one usque account the user already imported.
 *
 * This is the safe native subset of the supplied MASQUE generator page:
 * H2/H3, 1..10 profiles, explicit ports, fixed or rotating user-entered SNI,
 * tunnel IPv6, MTU/keepalive/timeouts and a name. The account JSON and its
 * endpoints are copied unchanged. It never contacts an API pool, invents or
 * scans endpoint ranges, supplies keys, or embeds third-party SNI lists.
 * DNS and Iran routing remain the app-wide RuntimeOptions, so they are not
 * duplicated into a profile that usque itself cannot consume.
 */
object MasqueVariants {
    data class Request(
        val count: Int = 1,
        val transports: List<String> = listOf("H3"),
        val ports: List<Int> = listOf(443),
        /** Blank entries mean the core default. */
        val snis: List<String> = listOf(""),
        /** "FIXED" uses the first SNI; "ROTATE" cycles the user list. */
        val sniMode: String = "FIXED",
        val name: String = "WARP-MASQUE",
        val enableIpv6: Boolean = false,
        val mtu: Int = 1280,
        val keepaliveSeconds: Int = 30,
        val reconnectSeconds: Int = 1,
        val udpTimeoutSeconds: Int = 60
    )

    fun build(source: ProfileConfig, request: Request): List<ProfileConfig> {
        require(source.kind == ProfileKind.MASQUE) {
            "MASQUE variants need an imported usque profile."
        }
        val sourceConfig = source.masqueConfig
            ?: throw IllegalArgumentException("MASQUE variants need an imported usque profile.")
        require(request.count in 1..10) { "MASQUE variant count must be 1 to 10." }
        val transports = request.transports.map { it.trim().uppercase() }.distinct()
        val ports = request.ports.distinct()
        val snis = request.snis.map { it.trim().lowercase() }.distinct().ifEmpty { listOf("") }
        require(transports.isNotEmpty() && transports.all { it == "H2" || it == "H3" }) {
            "Choose H2, H3, or both."
        }
        require(ports.isNotEmpty() && ports.size <= 10 && ports.all { it in 1..65535 }) {
            "Choose 1 to 10 explicit ports."
        }
        require(snis.size <= 10) { "At most 10 SNI values." }
        val mode = request.sniMode.trim().uppercase()
        require(mode == "FIXED" || mode == "ROTATE") { "SNI mode must be FIXED or ROTATE." }
        val baseName = request.name.trim().filterNot { it.isISOControl() }.take(80)
            .ifBlank { "WARP-MASQUE" }
        val sniValues = if (mode == "ROTATE") snis else listOf(snis.first())
        val combinations = transports.flatMap { t ->
            ports.flatMap { port -> sniValues.map { Triple(t, port, it) } }
        }
        require(request.count <= combinations.size) {
            "Not enough distinct transport/port/SNI combinations for ${request.count} profiles."
        }
        return (0 until request.count).map { index ->
            val (transport, port, sni) = combinations[index]
            val config = ProfileOptionRules.normalizedMasque(
                sourceConfig.copy(
                    transport = transport, connectPort = port, sni = sni,
                    enableIpv6 = request.enableIpv6, mtu = request.mtu,
                    keepaliveSeconds = request.keepaliveSeconds,
                    reconnectSeconds = request.reconnectSeconds,
                    udpTimeoutSeconds = request.udpTimeoutSeconds
                )
            ) ?: throw IllegalArgumentException(
                "Invalid MASQUE MTU, SNI, keepalive, reconnect or UDP timeout."
            )
            source.copy(
                id = UUID.randomUUID().toString(),
                name = "$baseName $transport $port" + if (request.count > 1) " ${index + 1}" else "",
                masqueConfig = config, lastPingMs = null, lastTestedMillis = null,
                successCount = 0, failureCount = 0, chainProfileId = null
            )
        }
    }
}
