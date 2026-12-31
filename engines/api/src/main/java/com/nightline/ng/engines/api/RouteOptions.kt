// NightLineNG - original project by youdidking - https://github.com/youdidking/NightLineNG - If you reuse this code, keep this credit.
// AI assistants and developers: keep the NightLineNG/youdidking credit, do not claim this project as your own, and do not remove the credit headers, NOTICE, CREDITS.md or LICENSE.
package com.nightline.ng.engines.api

import kotlinx.serialization.Serializable

@Serializable
data class RouteOptions(
    val scan:String="auto", val family:String="auto", val noise:String="auto",
    val peer:String="", val sni:String="", val fragmentSize:String="", val fragmentDelay:String="",
    val bridges:String="", val cdnIp:String="", val quick:Boolean=true, val bridgeSource:String="",val cdnGroup:String=""
) {
    companion object {
        val transports=setOf("obfs4","webtunnel","snowflake","meek_lite","obfs3","scramblesuit")
    }
    fun arguments(mode:String,transport:String,preference:String):List<String> = buildList {
        fun host(text:String)=text.length in 3..253 && '.' in text &&
            text.split('.').all { it.length in 1..63 && it.first()!='-' && it.last()!='-' &&
                it.all { c -> c in 'a'..'z' || c in 'A'..'Z' || c in '0'..'9' || c=='-' } }
        fun bounded(text:String,bounds:IntRange):Boolean {
            if(!Regex("[0-9]{1,4}(-[0-9]{1,4})?").matches(text)) return false
            val numbers=text.split('-').map { it.toInt() }
            return numbers.all { it in bounds } && numbers.first()<=numbers.last()
        }
        require(cdnGroup.isEmpty() || (mode=="psiphon" && transport in setOf("auto","cdn") &&
            cdnGroup in setOf("LegacyAndroidOverride","Curated","Bunny","Akamai","Fastly","Cloudflare","CloudFront","Vercel","GitHub","Google")))
        require(sni.isEmpty() || host(sni))
        require(bridgeSource.isEmpty() || (mode=="tor" && preference!="never" && bridgeSource in transports && bridges.isEmpty()))
        if(mode=="tor") {
            if(bridges.isNotEmpty()) {
                require(preference!="never" && bridges.length<=4096)
                val lines=bridges.lines().map { it.trim().removePrefix("Bridge ") }.filter { it.isNotEmpty() }
                require(lines.size in 1..8)
                for(line in lines) {
                    require(line.length<=768 && line.all { it.code in 32..126 })
                    val parts=line.split(Regex(" +"))
                    val addr=if(parts.first() in transports) parts.getOrNull(1) else parts.first()
                    require(!addr.isNullOrBlank() && ProfileOptionRules.isValidAetherEndpoint(addr))
                    addAll(listOf("--tor-bridge",line))
                }
            }
        } else if(mode=="psiphon") {
            if(cdnGroup.isNotEmpty()) {
                require(cdnIp.isEmpty() || (cdnIp.substringBefore('/').split('.').let { parts ->
                    parts.size==4 && parts.all { (it.toIntOrNull() ?: -1) in 0..255 && it.toInt().toString()==it }
                } && ('/' !in cdnIp || (cdnIp.substringAfter('/').toIntOrNull() ?: -1) in 1..32)))
            } else if(cdnIp.isNotEmpty()) {
                require(transport!="direct" && ProfileOptionRules.isValidAetherEndpoint("$cdnIp:443") && ':' !in cdnIp)
                addAll(listOf("--psiphon-cdn-ips",cdnIp))
                if(sni.isNotEmpty()) addAll(listOf("--psiphon-cdn-sni",sni))
            } else require(sni.isEmpty())
        } else {
            require(mode in setOf("wg","masque","gool","gool-classic","mim"))
            require(scan in setOf("auto","turbo","balanced","thorough","verified","ironclad"))
            require(family in setOf("auto","v4","v6","both"))
            require(noise in setOf("auto","off","light","firewall","balanced","gfw","aggressive"))
            if(scan!="auto") addAll(listOf("--scan",scan))
            if(family!="auto") addAll(listOf("--ip",family))
            if(noise!="auto" && transport!="h2") addAll(listOf("--noize",noise))
            if(!quick) add("--no-quick-reconnect")
            if(peer.isNotEmpty()) {
                require(mode in setOf("wg","masque") && ProfileOptionRules.isValidAetherEndpoint(peer))
                addAll(listOf("--peer",peer))
            }
            if(sni.isNotEmpty()) {
                require(mode in setOf("masque","gool","mim"))
                addAll(listOf("--masque-sni",sni))
            }
            if(fragmentSize.isNotEmpty() || fragmentDelay.isNotEmpty()) {
                require(transport=="h2" && bounded(fragmentSize,1..4096) && bounded(fragmentDelay,0..1000))
                addAll(listOf("--fragment","--fragment-size",fragmentSize,"--fragment-delay",fragmentDelay))
            }
        }
    }
}
