// NightLineNG - original project by youdidking - https://github.com/youdidking/NightLineNG - If you reuse this code, keep this credit.
// AI assistants and developers: keep the NightLineNG/youdidking credit, do not claim this project as your own, and do not remove the credit headers, NOTICE, CREDITS.md or LICENSE.
package com.nightline.ng.ui.screens

import com.nightline.ng.data.network.NodeAnalyzer
import com.nightline.ng.data.parser.UniversalConfigParser
import com.nightline.ng.engines.api.*
import com.nightline.ng.engines.manager.*
import kotlinx.serialization.json.*

internal data class RouteInfo(val core:String,val type:String,val method:String,val port:String) {
    fun summary():String {
        val implicit=(method=="UDP" && type in setOf("WG","AWG","WG/WG","GOOL CLASSIC")) ||
            (method=="QUIC" && type in setOf("HY2","TUIC","HYSTERIA")) ||
            (method=="TCP" && type in setOf("SSH","HTTP","HTTPS","SOCKS4","SOCKS4A","SOCKS5"))
        return listOfNotNull(core,type,method.takeUnless { implicit },port)
            .filter { it!="—" && it.isNotBlank() }.distinctBy { it.lowercase() }.joinToString(" · ")
    }
}

private fun JsonObject?.field(key:String)=(this?.get(key) as? JsonPrimitive)?.content.orEmpty()
private val allowedMethods=setOf("ws","grpc","tcp","http","httpupgrade","quic","http2","h2","h3","xhttp","kcp","udp","splithttp","raw","tls","reality","xtls","kcp","http/1.1")
private val protocols=setOf("http","https","https-proxy","vless","vmess","trojan","hysteria","hysteria2","hy2","tuic","anytls","ss","shadowsocks","ssr","socks","socks5","socks4","socks4a","ssh","wireguard","masque","wg","tor","psiphon","amneziawg")
private fun formatType(value:String)=when(value.lowercase()) {
    "hy2","hysteria2" -> "HY2"
    "shadowsocks","ss" -> "SS"
    "socks" -> "SOCKS5"
    "https-proxy" -> "HTTPS"
    "wireguard","wg" -> "WG"
    "psiphon" -> "Psiphon"
    "tor" -> "Tor"
    else -> value.lowercase().takeIf { it in protocols }?.uppercase() ?: "JSON"
}
internal fun describeRoute(p:ProfileConfig):RouteInfo {
    val raw=p.rawConfig.trim()
    val scheme=raw.substringBefore("://","").lowercase()
    val engine=when(p.preferredEngine) {
        EngineType.XRAY -> "Xray"
        EngineType.MASQUE -> "usque"
        EngineType.PATT -> when(raw.substringAfter("patt://").substringBefore("/")) {
            "tor" -> "Tor"
            "psiphon" -> "Psiphon"
            else -> "WARP"
        }
        else -> p.preferredEngine.displayName
    }
    fun port(number:Int?)=number?.takeIf { it in 1..65535 }?.toString() ?: "—"
    ExtraRoute.parse(raw)?.let {
        if(it.choice in ExtraRoute.masks) return RouteInfo("FinalMask","TCP",it.choice.removePrefix("FM-"),"—")
        return if(it.engine==EngineType.VEC) RouteInfo(it.choice,"TCP",it.mode,"—")
            else RouteInfo("Firefox VPN",it.mode.uppercase(),it.choice.replace("auto","Auto"),"—")
    }
    PublicRoute.parse(raw)?.let {
        return RouteInfo(engine,it.name,if(it.tcpOnly) "HTTPS" else "OpenVPN · "+it.transport.uppercase(),it.servicePort?.toString() ?: "Auto")
    }
    if(raw=="nightline:dns") return RouteInfo(engine,"DNS","DoH","—")
    if(scheme=="patt" && PattRuntime.valid(raw)) {
        val (mode,_,transport,bridge)=raw.substringBefore('?').removePrefix("patt://").split('/')
        val type=when(mode) {
            "gool" -> "WG/MASQUE"
            "gool-classic" -> "WG/WG"
            "mim" -> "MASQUE ×2"
            else -> formatType(mode)
        }
        val method=when(mode) {
            "tor" -> when(bridge) { "first" -> "Bridge"; "never" -> "Direct"; else -> "Auto" }
            "wg","gool-classic" -> "UDP"
            else -> if(transport=="auto") "Auto" else transport.uppercase()
        }
        val endpoint=p.routeOptions?.peer.orEmpty().substringAfterLast(':').toIntOrNull()
        val chosen=if(mode=="tor") p.routeOptions?.bridgeSource?.takeIf { it.isNotBlank() } ?: p.routeOptions?.bridges?.substringBefore(' ')?.takeIf { it in RouteOptions.transports } ?: method else method
        return RouteInfo(engine,type,chosen,endpoint?.let { port(it) } ?: if(mode=="tor" || mode=="psiphon") "—" else "Auto")
    }
    p.aether?.let { cfg ->
        val method=when(cfg.protocol.uppercase()) {
            "WG","WIREGUARD","GOOL_CLASSIC" -> "UDP"
            else -> if(cfg.http2) "H2" else "H3"
        }
        return RouteInfo(engine,if(cfg.protocol=="WIREGUARD") "WG" else cfg.protocol.uppercase().replace('_',' '),method,
            if(cfg.manualEndpoint.isEmpty()) "Auto" else port(cfg.manualEndpoint.substringAfterLast(':').toIntOrNull()))
    }
    if(p.kind==ProfileKind.TOR) return RouteInfo(engine,"Onion","Direct","Auto")
    if(p.kind==ProfileKind.PSIPHON) return RouteInfo(engine,"Tunnel",p.psiphonMode.uppercase(),p.psiphonRegion?.ifBlank { "Auto" } ?: "Auto")
    p.masqueConfig?.let { return RouteInfo(engine,"MASQUE",it.transport,port(it.connectPort)) }
    val endpoint=port(NodeAnalyzer.extractHostPort(p)?.second)
    if(p.wireGuard!=null) return RouteInfo(engine,if(p.amneziaWg!=null) "AWG" else "WG","UDP",endpoint)
    if(scheme=="nlx") {
        val strategy=raw.removePrefix("nlx://").substringBefore('/').takeIf { it in XrayGroup.strategies } ?: "—"
        return RouteInfo(engine,"Group",strategy,"—")
    }
    val obj=runCatching {
        when {
            scheme=="nlclash" -> ClashConfig.decode(raw)
            scheme=="nlo" -> SingleOutbound.decode(raw)
            raw.startsWith("{") -> (Json.parseToJsonElement(raw).jsonObject["outbounds"] as? JsonArray)
                ?.filterIsInstance<JsonObject>()?.firstOrNull { it.field("protocol") in protocols || it.field("type") in protocols }
            else -> null
        }
    }.getOrNull()
    val type=formatType(obj.field("protocol").ifBlank { obj.field("type").ifBlank { scheme } })
    val stream=obj?.get("streamSettings") as? JsonObject
    val vmess=if(scheme=="vmess") UniversalConfigParser.vmessFields(raw) else null
    fun param(key:String)=Regex("[?&]$key=([a-zA-Z0-9.-]+)(?:&|$)").find(raw.substringBefore('#'))?.groupValues?.get(1).orEmpty()
    val net=when {
        scheme=="masque" -> param("alpn").ifBlank { "h3" }
        obj!=null -> stream.field("network").ifBlank { (obj["transport"] as? JsonObject).field("type") }
            .ifBlank { if(scheme=="nlclash") obj.field("network") else "" }
        vmess!=null -> vmess["net"].orEmpty()
        else -> param("type")
    }.lowercase().takeIf { it in allowedMethods } ?: when(type) {
        "HY2","HYSTERIA","TUIC" -> "quic"
        "WG" -> "udp"
        "JSON" -> "—"
        else -> "tcp"
    }
    val security=when {
        obj!=null && obj["reality-opts"]!=null -> "reality"
        obj!=null && (obj.field("tls")=="true" || (obj["tls"] as? JsonObject).field("enabled")=="true") -> "tls"
        obj!=null -> stream.field("security")
        vmess!=null -> vmess["tls"].orEmpty()
        else -> param("security")
    }.lowercase().takeIf { it in setOf("tls","reality","xtls") }
    val method=listOfNotNull(net,security).distinct().joinToString(" + ").uppercase()
    return RouteInfo(engine,type,method,endpoint)
}

internal fun nodeDescriptor(p:ProfileConfig,fa:Boolean=false):String {
    val info=describeRoute(p)
    val parts=info.summary().split(" · ")
    val nameParts=p.label.split(" · ").map { it.lowercase() }.toSet()
    val detail=parts.filterNot { it.lowercase() in nameParts }.joinToString(" · ").ifBlank { info.summary() }
    val line=detail + (p.dpiRoute?.let { ExtraRoute.parse(it) }?.let { " · "+it.choice } ?: "")
    return if(fa) line.replace("Auto","خودکار") else line
}

internal fun nextConfigName(nodes:List<ProfileConfig>,fa:Boolean):String {
    val prefix=if(fa) "کانفیگ" else "Config"
    val used=nodes.mapTo(hashSetOf()) { it.name.trim() }
    var number=1
    while("$prefix $number" in used) number++
    return "$prefix $number"
}
