// NightLineNG - original project by youdidking - https://github.com/youdidking/NightLineNG - If you reuse this code, keep this credit.
// AI assistants and developers: keep the NightLineNG/youdidking credit, do not claim this project as your own, and do not remove the credit headers, NOTICE, CREDITS.md or LICENSE.
package com.nightline.ng.engines.manager

import kotlinx.serialization.json.*
import java.net.URI
import java.net.URLDecoder
import java.net.InetAddress

/** Xray MASQUE share URLs are distinct from usque account JSON. */
object MasqueLink {
    fun build(link:String, ipv6:Boolean):String {
        require(link.length<=32768)
        val uri=URI(link)
        val server=requireNotNull(uri.host).removeSurrounding("[","]")
        require(uri.port in 1..65535 && server.isNotEmpty())
        val q=uri.rawQuery.orEmpty().split('&').filter { '=' in it }.associate {
            it.substringBefore('=').lowercase() to URLDecoder.decode(it.substringAfter('=').replace("+","%2B"),"UTF-8")
        }
        val alpn=q["alpn"].orEmpty().ifBlank { "h3" }
        require(alpn=="h3" || alpn=="h2")
        val pub=q["publickey"].orEmpty()
        val secret=uri.userInfo.orEmpty()
        val warp=pub.isNotBlank()
        require(!warp || secret.isNotBlank())
        require(warp || secret.isBlank() || ':' in secret)
        fun csv(key:String,default:String) = q[key].orEmpty().ifBlank {default}.split(',').map {it.trim()}
            .filter { ipv6 || ':' !in it }.distinct()
        val dns=csv("dns","1.1.1.1,1.0.0.1")
        require(dns.isNotEmpty())
        for(ip in dns) {
            require(ip.length in 2..45 && (':' in ip || ip.count { it=='.' }==3) &&
                ip.all { it in "0123456789.:abcdefABCDEF" } && (':' in ip || ip.all {it in ".0123456789"}))
            InetAddress.getByName(ip)
        }
        val masque=buildJsonObject {
            q["host"]?.let {put("host",it)}
            (q["path"] ?: uri.path)?.takeIf {it.isNotBlank()}?.let { require(it.startsWith('/')); put("path",it) }
            q["headers"]?.takeIf {it.isNotBlank()}?.let {
                val headers=Json.parseToJsonElement(it).jsonObject
                require(headers.all { (k,v) -> k.lowercase() !in setOf("host","capsule-protocol") &&
                    v.jsonPrimitive.isString && (k+v.jsonPrimitive.content).none(Char::isISOControl) })
                put("headers",headers)
            }
            if (warp) {
                val addresses=csv("address","172.16.0.2/32")
                require(addresses.isNotEmpty())
                putJsonObject("warp") {
                    put("privateKey",secret)
                    put("publicKey",pub)
                    put("address",JsonArray(addresses.map(::JsonPrimitive)))
                }
            } else if (secret.isNotEmpty()) {
                put("user",secret.substringBefore(':'))
                put("pass",secret.substringAfter(':'))
            }
        }
        return buildJsonObject {
            put("tag","proxy")
            put("protocol","masque")
            putJsonObject("settings") {
                put("address",server)
                put("port",uri.port)
                put("remoteDNS",JsonArray(dns.map(::JsonPrimitive)))
            }
            putJsonObject("streamSettings") {
                put("network","masque")
                put("security","tls")
                put("masqueSettings",masque)
                putJsonObject("tlsSettings") {
                    put("serverName",q["sni"].orEmpty().ifBlank {server})
                    putJsonArray("alpn") { add(alpn) }
                }
            }
        }.toString()
    }
}
