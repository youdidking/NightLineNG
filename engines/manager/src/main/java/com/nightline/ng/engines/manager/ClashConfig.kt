// NightLineNG - original project by youdidking - https://github.com/youdidking/NightLineNG - If you reuse this code, keep this credit.
// AI assistants and developers: keep the NightLineNG/youdidking credit, do not claim this project as your own, and do not remove the credit headers, NOTICE, CREDITS.md or LICENSE.
package com.nightline.ng.engines.manager

import com.nightline.ng.engines.api.*
import java.util.UUID
import kotlinx.serialization.json.*
import org.snakeyaml.engine.v2.api.Load
import org.snakeyaml.engine.v2.api.LoadSettings

/** Accept individual proxy definitions only. Never import listeners, providers or local paths. */
object ClashConfig {
    private const val PREFIX = "nlclash://"
    private val types = setOf("ss","ssr","vmess","vless","trojan","hysteria2","tuic","http","socks5","wireguard","anytls")
    private val fields = ("name type server port password cipher uuid alterId network tls sni servername udp " +
        "flow client-fingerprint alpn ws-opts grpc-opts reality-opts username protocol protocol-param " +
        "obfs obfs-param obfs-password congestion-controller ip ipv6 private-key public-key pre-shared-key mtu reserved " +
        "skip-cert-verify packet-encoding").split(" ").toSet()
    private val nested = setOf("headers","Host","host","path","grpc-service-name","public-key","short-id")
    private fun convert(value:Any?, depth:Int=0):JsonElement {
        require(depth<=4)
        return when(value) {
            is Map<*,*> -> {
                require(value.size<=64)
                buildJsonObject {
                    for ((k,v) in value) {
                        require(k is String && k in (if(depth==0) fields else nested))
                        put(k,convert(v,depth+1))
                    }
                }
            }
            is List<*> -> { require(value.size<=32); JsonArray(value.map { convert(it,depth+1) }) }
            is String -> { require(value.length<=4096 && value.none { it.code<32 }); JsonPrimitive(value) }
            is Boolean -> JsonPrimitive(value)
            is Number -> JsonPrimitive(value.toLong())
            else -> error("Invalid proxy field")
        }
    }
    private fun validated(obj:JsonObject):JsonObject {
        require(obj.keys.all { it in fields } && obj.toString().length<=16384)
        require(obj["type"]?.jsonPrimitive?.content in types)
        require(obj.getValue("port").jsonPrimitive.int in 1..65535)
        require(obj.getValue("server").jsonPrimitive.content.matches(Regex("[a-zA-Z0-9.:_\\[\\]-]{1,255}")))
        require(obj.keys.none { obj[it] is JsonObject && it !in setOf("ws-opts","grpc-opts","reality-opts") })
        return obj
    }
    private fun load(text:String):Any? = Load(LoadSettings.builder().setAllowDuplicateKeys(false)
        .setMaxAliasesForCollections(0).setCodePointLimit(4000000).build()).loadFromString(text)
    fun decode(link:String):JsonObject {
        require(link.startsWith(PREFIX) && link.length<=24000)
        val text=requireNotNull(NightLineBase64.decode(link.removePrefix(PREFIX))).decodeToString()
        return validated(convert(load(text)).jsonObject)
    }
    private fun node(obj:JsonObject,group:String):ProfileConfig {
        val link=PREFIX+NightLineBase64.encode(obj.toString().encodeToByteArray(),true,false)
        return ProfileConfig(UUID.randomUUID().toString(),obj["name"]?.jsonPrimitive?.content?.take(120)
            ?: obj.getValue("type").jsonPrimitive.content,group,preferredEngine=EngineType.CONCORD,rawConfig=link)
    }
    fun profile(link:String,group:String)=runCatching { node(decode(link),group) }.getOrNull()
    fun importProfiles(text:String,group:String):List<ProfileConfig> = runCatching {
        val proxies=(load(text) as Map<*,*>)["proxies"] as List<*>
        proxies.take(5000).mapNotNull { runCatching { node(validated(convert(it).jsonObject),group) }.getOrNull() }
    }.getOrDefault(emptyList())
    fun render(raw:String,port:Int):String = buildJsonObject {
        put("mixed-port",port)
        put("bind-address","127.0.0.1")
        put("allow-lan",false)
        put("mode","rule")
        put("log-level","warning")
        putJsonArray("proxies") { add(JsonObject(decode(raw)+("name" to JsonPrimitive("nightline")))) }
        putJsonArray("rules") { add("MATCH,nightline") }
    }.toString()
}
