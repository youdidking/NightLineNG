// NightLineNG - original project by youdidking - https://github.com/youdidking/NightLineNG - If you reuse this code, keep this credit.
// AI assistants and developers: keep the NightLineNG/youdidking credit, do not claim this project as your own, and do not remove the credit headers, NOTICE, CREDITS.md or LICENSE.
package com.nightline.ng.data.parser

import com.nightline.ng.engines.api.*
import java.net.URI
import java.net.URLDecoder
import java.util.UUID

internal fun parseAether(raw: String, group: String): ProfileConfig? = runCatching {
    require(raw.length <= 8192)
    val uri = URI(raw)
    require(uri.rawUserInfo == null && uri.rawPath.orEmpty() in listOf("", "/"))
    val args = mutableMapOf<String,String>()
    for (entry in uri.rawQuery.orEmpty().split('&').filter(String::isNotBlank)) {
        val key = entry.substringBefore('=')
        require(key in setOf("protocol","scan","transport","ip","fragment","noize","ech","h2","tor","psiphon"))
        require(args.put(key,URLDecoder.decode(entry.substringAfter('=',""),"UTF-8")) == null)
    }
    require(listOf("tor","psiphon").all { args[it].orEmpty() in listOf("", "off") })
    require(args["transport"].orEmpty() in listOf("", "h2", "h3"))
    require(args["fragment"].orEmpty() in listOf("", "1","0","true","false"))
    require(args["ech"].orEmpty() in listOf("", "1","0"))
    val marker = uri.rawAuthority.orEmpty().uppercase().takeIf { it in setOf("MASQUE","WG","MIM","GOOL","GOOL_CLASSIC","WIREGUARD") }
    val endpoint = if (marker == null) uri.rawAuthority.orEmpty() else ""
    val protocol = when (val value = args["protocol"]?.lowercase()) {
        "wg-over-masque" -> "GOOL"
        "gool-classic", "wiw", "warp-in-warp" -> "GOOL_CLASSIC"
        null -> marker ?: "MASQUE"
        else -> value.uppercase()
    }
    require(marker != null || endpoint.isNotEmpty() || args.containsKey("protocol"))
    val cfg = ProfileOptionRules.normalizedAether(AetherConfig(
        protocol = protocol, scanMode = if(args["scan"]=="verified") "STEALTH" else args["scan"] ?: "BALANCED",
        http2 = args["transport"] == "h2" || args["h2"] == "true",
        manualEndpoint = endpoint, noize = args["noize"] ?: "OFF",
        ipVersion = when (args["ip"]) { "both" -> "DUAL"; "v4" -> "IPV4"; "v6" -> "IPV6"; null -> "AUTO"; else -> error("ip") },
        fragment = args["fragment"] in setOf("1","true"),
        echMode = if (args["ech"] == "1") "AUTO" else "OFF"
    )) ?: return null
    ProfileConfig(UUID.randomUUID().toString(),uri.fragment.orEmpty().ifBlank { "Aether · $protocol" },
        group,ProfileKind.AETHER,EngineType.AETHER,raw,aether=cfg)
}.getOrNull()
