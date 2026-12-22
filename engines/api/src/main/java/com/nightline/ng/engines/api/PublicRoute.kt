package com.nightline.ng.engines.api

data class PublicRoute(val provider:String,val region:String,val patient:Boolean) {
    val name get()=when(provider) {
        "opera" -> "Opera"
        "veepn" -> "VeePN"
        "riseup" -> "Riseup"
        else -> "VPN Gate"
    }
    val tcpOnly get()=provider !in setOf("vpngate","riseup")
    val uri get()="public://$provider/${region.ifEmpty { "auto" }}/${if(patient) "wait" else "fast"}"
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
        private val pattern=Regex("public://(opera|veepn|vpngate|riseup)/(auto|[a-zA-Z0-9][a-zA-Z0-9_-]{0,31})/(fast|wait)")
        fun parse(raw:String):PublicRoute? {
            val (provider,code,speed)=pattern.matchEntire(raw)?.destructured ?: return null
            if(provider=="opera" && code !in setOf("auto","EU","AM","AS")) return null
            if(provider in setOf("vpngate","riseup") && (speed!="fast" || code!="auto" && code !in java.util.Locale.getISOCountries())) return null
            return PublicRoute(provider,if(code=="auto") "" else code,speed=="wait")
        }
    }
}
