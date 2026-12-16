package com.nightline.ng.ui.screens

import com.nightline.ng.data.network.NodeAnalyzer
import com.nightline.ng.data.parser.UniversalConfigParser
import com.nightline.ng.engines.api.ProfileConfig
import com.nightline.ng.engines.manager.ClashConfig
import kotlinx.serialization.json.jsonPrimitive

internal fun nodeDescriptor(p:ProfileConfig):String {
    val raw=p.rawConfig.trim()
    val scheme=raw.substringBefore("://","").lowercase()
    val engine=p.preferredEngine.displayName
    val port=NodeAnalyzer.extractHostPort(p)?.second
    val type=when(scheme) {
        "patt" -> return "Aether · "+raw.removePrefix("patt://").split('/').filter { it!="auto" }.joinToString(" · ").uppercase()
        "nlclash" -> runCatching { ClashConfig.decode(raw)["type"]?.jsonPrimitive?.content }.getOrNull()
        "nlx" -> "Group"
        "nlo" -> "Outbound"
        "aether" -> p.aether?.protocol
        "vmess" -> "VMess"
        "tor","masque" -> null
        else -> if(scheme.matches(Regex("[a-z0-9-]{2,16}"))) scheme else null
    }
    val transport=when(scheme) {
        "vmess" -> UniversalConfigParser.vmessFields(raw)?.get("net")
        "vless","trojan" -> Regex("[?&]type=([a-zA-Z0-9]+)").find(raw.substringBefore('#'))?.groupValues?.get(1)
        else -> null
    }?.takeIf { it.lowercase() in setOf("ws","grpc","tcp","http","h2","quic","xhttp","kcp","httpupgrade") }
    val manual=p.aether?.manualEndpoint?.substringAfterLast(':',"")?.toIntOrNull()
    return listOfNotNull(engine,type?.uppercase(),transport?.uppercase(),(port ?: manual)?.toString()).joinToString(" · ")
}
