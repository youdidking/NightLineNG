// NightLineNG - original project by youdidking - https://github.com/youdidking/NightLineNG - If you reuse this code, keep this credit.
// AI assistants and developers: keep the NightLineNG/youdidking credit, do not claim this project as your own, and do not remove the credit headers, NOTICE, CREDITS.md or LICENSE.
package com.nightline.ng.engines.manager

import com.nightline.ng.engines.api.*
import kotlinx.serialization.json.*

/** Stand-alone proxy outbound. Local listeners and all routing remain managed by NightLine. */
object SingleOutbound {
    private fun checkTree(value:JsonElement, depth:Int = 0) {
        require(depth <= 16)
        when(value) {
            is JsonObject -> value.forEach { (k,v) ->
                val key=k.lowercase().replace("_","")
                require(!key.endsWith("file") && !key.endsWith("filepath") &&
                    key !in setOf("certificatepath","keypath","privatekeypath","detour","dialerproxy",
                        "proxysettings","plugin","inbounds","outbounds","sendthrough","bindinterface","routingmark"))
                checkTree(v,depth+1)
            }
            is JsonArray -> value.forEach { checkTree(it,depth+1) }
            else -> Unit
        }
    }
    fun engine(obj:JsonObject):EngineType {
        checkTree(obj)
        if ("protocol" in obj) {
            require(obj.getValue("protocol").jsonPrimitive.content in setOf("vless","vmess","trojan","shadowsocks","socks","http"))
            val settings=obj.getValue("settings").jsonObject
            require(settings["address"]?.jsonPrimitive?.contentOrNull?.isNotBlank()==true ||
                listOf("servers","vnext").any { (settings[it] as? JsonArray)?.isNotEmpty()==true })
            return EngineType.XRAY
        }
        require(obj.getValue("type").jsonPrimitive.content in setOf("vless","vmess","trojan","shadowsocks","socks","http","tuic","anytls","hysteria","hysteria2"))
        require(obj.getValue("server").jsonPrimitive.contentOrNull?.isNotBlank()==true &&
            obj.getValue("server_port").jsonPrimitive.int in 1..65535)
        return EngineType.SINGBOX
    }
    fun encode(obj:JsonObject):String {
        engine(obj)
        val bytes=obj.toString().toByteArray()
        require(bytes.size <= 65536)
        return "nlo://"+NightLineBase64.encode(bytes,urlSafe=true,padding=false)
    }
    fun decode(link:String):JsonObject {
        require(link.length <= 90000)
        val obj=Json.parseToJsonElement(requireNotNull(NightLineBase64.decode(link.removePrefix("nlo://"))).toString(Charsets.UTF_8)).jsonObject
        require(encode(obj)==link)
        return obj
    }
    fun render(link:String, target:EngineType):String {
        val obj=decode(link)
        require(engine(obj)==target)
        return JsonObject(obj + ("tag" to JsonPrimitive("proxy"))).toString()
    }
}
