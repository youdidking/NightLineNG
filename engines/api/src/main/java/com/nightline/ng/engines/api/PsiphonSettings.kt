// NightLineNG - original project by youdidking - https://github.com/youdidking/NightLineNG - If you reuse this code, keep this credit.
// AI assistants and developers: keep the NightLineNG/youdidking credit, do not claim this project as your own, and do not remove the credit headers, NOTICE, CREDITS.md or LICENSE.
package com.nightline.ng.engines.api

import kotlinx.serialization.json.*

/** Only an explicitly imported, operator-issued document can create this profile.
 *  Network data is supplied by its owner. Local sockets, paths and diagnostics
 *  remain under the application's control. */
class PsiphonSettings private constructor(
    private val fields: JsonObject,
    val entries: String
) {
    val defaultRegion get() = fields["EgressRegion"]?.jsonPrimitive?.content.orEmpty().trim().uppercase()

    fun runtimeJson(
        port: Int,
        directory: String,
        upstream: Int? = null,
        region: String? = null,
        mode: String = "auto",
        options: PsiphonOptions = PsiphonOptions()
    ): String {
        require(port in 1024..65534)
        require(mode in setOf("auto", "direct", "cdn", "conduit", "custom"))
        return buildJsonObject {
            fields.forEach { (key, value) -> put(key, value) }
            options.applyTo(this, mode)
            val exit = region ?: defaultRegion
            require(exit.isEmpty() || validRegion(exit))
            put("EgressRegion", exit)
            if (upstream != null) {
                require(upstream in 1024..65535 && upstream != port)
                put("UpstreamProxyURL", "socks5://127.0.0.1:$upstream")
            }
            put("DataRootDirectory", directory)
            put("ListenInterface", "")
            put("LocalSocksProxyPort", port)
            put("DisableLocalSocksProxy", false)
            put("DisableLocalHTTPProxy", true)
        }.toString()
    }

    companion object {
        // Protocol identifiers from shirokhorshid-android 2c71930, TunnelManager.
        val protocolGroups=mapOf(
            "direct" to listOf("SSH","OSSH","TLS-OSSH","UNFRONTED-MEEK-OSSH","UNFRONTED-MEEK-HTTPS-OSSH","UNFRONTED-MEEK-SESSION-TICKET-OSSH","QUIC-OSSH","SHADOWSOCKS-OSSH","FRONTED-MEEK-OSSH","FRONTED-MEEK-CDN-OSSH","FRONTED-MEEK-HTTP-OSSH","FRONTED-MEEK-CDN-HTTP-OSSH","FRONTED-MEEK-QUIC-OSSH","FRONTED-MEEK-CDN-QUIC-OSSH"),
            "cdn" to listOf("FRONTED-MEEK-CDN-OSSH","FRONTED-MEEK-CDN-HTTP-OSSH","FRONTED-MEEK-CDN-QUIC-OSSH"),
            "conduit" to listOf("INPROXY-WEBRTC-SSH","INPROXY-WEBRTC-OSSH","INPROXY-WEBRTC-TLS-OSSH","INPROXY-WEBRTC-UNFRONTED-MEEK-OSSH","INPROXY-WEBRTC-UNFRONTED-MEEK-HTTPS-OSSH","INPROXY-WEBRTC-UNFRONTED-MEEK-SESSION-TICKET-OSSH","INPROXY-WEBRTC-FRONTED-MEEK-OSSH","INPROXY-WEBRTC-FRONTED-MEEK-HTTP-OSSH","INPROXY-WEBRTC-QUIC-OSSH","INPROXY-WEBRTC-FRONTED-MEEK-QUIC-OSSH","INPROXY-WEBRTC-SHADOWSOCKS-OSSH")
        )
        fun validRegion(code: String) = code.length == 2 && code.all { it in 'A'..'Z' }
        fun availableRegions(values: Collection<String>) =
            values.map { it.trim().uppercase() }.filter(::validRegion).distinct().sorted()

        /**
         * Every exit region Shir-o-Khorshid v2026.12.28 names in its region
         * catalogue (49 codes; ""/Auto = best performance is handled by the
         * picker separately). The core only announces the subset present in
         * its current server entries, so the picker always offers the full
         * catalogue and marks which codes the core has actually reported.
         */
        val REGION_CATALOG = listOf(
            "AE", "AR", "AT", "AU", "BE", "BG", "BR", "CA", "CH", "CL",
            "CO", "CZ", "DE", "DK", "EE", "ES", "FI", "FR", "GB", "GR",
            "HK", "HR", "HU", "ID", "IE", "IN", "IS", "IT", "JP", "KE",
            "KR", "LT", "LV", "MX", "MY", "NL", "NO", "NZ", "PL", "PT",
            "RO", "RS", "SE", "SG", "SK", "TW", "UA", "US", "ZA"
        )

        /** Full picker list: catalogue plus anything the core/config reported. */
        fun pickerRegions(reported: Collection<String>) =
            availableRegions(REGION_CATALOG + reported)

        const val MAX_BYTES = 512 * 1024
        private val allowed = setOf(
            "PropagationChannelId", "SponsorId", "ClientVersion", "EgressRegion",
            "RemoteServerListURLs", "RemoteServerListUrl", "ObfuscatedServerListRootURLs",
            "RemoteServerListSignaturePublicKey", "ServerEntrySignaturePublicKey",
            "ServerEntrySignaturePublicKeys", "Authorizations", "ExchangeObfuscationKey"
        )

        fun parse(raw: String): PsiphonSettings? = runCatching {
            if (raw.length > MAX_BYTES || raw.toByteArray().size > MAX_BYTES) return null
            val root = Json.parseToJsonElement(raw).jsonObject
            fun text(key: String) = (root[key] as? JsonPrimitive)?.takeIf { it.isString }?.content?.trim().orEmpty()
            if (text("PropagationChannelId").isBlank() || text("SponsorId").isBlank()) return null
            if ("ClientVersion" in root && text("ClientVersion").toIntOrNull() == null) return null
            if ("EgressRegion" in root) {
                val region = root.getValue("EgressRegion").jsonPrimitive
                if (!region.isString || (region.content.isNotBlank() && !validRegion(region.content.trim().uppercase()))) return null
            }
            val entries = text("EmbeddedServerEntries")
            val remote = text("RemoteServerListUrl").isNotEmpty() ||
                listOf("RemoteServerListURLs", "ObfuscatedServerListRootURLs").any { key ->
                    (root[key] as? JsonArray)?.isNotEmpty() == true
                }
            if (remote && text("RemoteServerListSignaturePublicKey").isEmpty()) return null
            if (entries.isBlank() && !remote) return null
            PsiphonSettings(JsonObject(root.filterKeys { it in allowed }), entries)
        }.getOrNull()
    }
}
