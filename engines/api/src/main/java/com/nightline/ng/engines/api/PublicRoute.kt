// NightLineNG - original project by youdidking - https://github.com/youdidking/NightLineNG - If you reuse this code, keep this credit.
// AI assistants and developers: keep the NightLineNG/youdidking credit, do not claim this project as your own, and do not remove the credit headers, NOTICE, CREDITS.md or LICENSE.
package com.nightline.ng.engines.api

data class PublicRoute(val provider:String,val region:String,val patient:Boolean,val transport:String="auto",val servicePort:Int?=null) {
    val name get()=when(provider) {
        "veepn" -> "VeePN"
        "riseup" -> "Riseup"
        else -> "VPN Gate"
    }
    val tcpOnly get()=provider !in setOf("vpngate","riseup")
    val uri get()="public://$provider/${region.ifEmpty { "auto" }}/${if(patient) "wait" else "fast"}" +
        if(transport=="auto" && servicePort==null) "" else "/$transport/${servicePort ?: "auto"}"
    fun args(port:Int,dir:String,hop:Int?):List<String> = buildList {
        require(parse(uri) == this@PublicRoute && port in 1024..65535)
        addAll(listOf(provider,"--bind","127.0.0.1:$port","--dir",dir))
        if(region.isNotEmpty()) addAll(listOf("--region",region))
        if(patient) add("--patient")
        if(hop!=null) {
            require(hop in 1024..65535 && port!=hop)
            addAll(listOf("--upstream","127.0.0.1:$hop"))
        }
    }
    companion object {
        private val pattern=Regex("public://(veepn|vpngate|riseup)/(auto|[a-zA-Z0-9][a-zA-Z0-9_-]{0,31})/(fast|wait)")
        fun parse(raw:String):PublicRoute? {
            val fields=raw.split('/')
            if(fields.size !in setOf(5,7)) return null
            val (provider,code,speed)=pattern.matchEntire(fields.take(5).joinToString("/"))?.destructured ?: return null
            val method=fields.getOrNull(5) ?: "auto"
            if(method!="auto" && !(provider in setOf("riseup","vpngate") && method in setOf("tcp","udp")) &&
                !(provider=="riseup" && method=="obfs4")) return null
            val port=fields.getOrNull(6)?.takeUnless { it=="auto" }?.let {
                it.toIntOrNull()?.takeIf { n -> n in 1..65535 && n.toString()==it } ?: return null
            }
            if(provider in setOf("vpngate","riseup") && (speed!="fast" || code!="auto" && code !in java.util.Locale.getISOCountries())) return null
            return PublicRoute(provider,if(code=="auto") "" else code,speed=="wait",method,port)
        }
    }
}
