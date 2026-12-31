// NightLineNG - original project by youdidking - https://github.com/youdidking/NightLineNG - If you reuse this code, keep this credit.
// AI assistants and developers: keep the NightLineNG/youdidking credit, do not claim this project as your own, and do not remove the credit headers, NOTICE, CREDITS.md or LICENSE.
package com.nightline.ng.engines.manager

import com.nightline.ng.engines.api.EngineType
import java.io.File
import kotlinx.serialization.json.*

/** Change only the ephemeral process config. Preserve the default outbound and leading denials. */
internal object IranJson {
    fun apply(raw:String,engine:EngineType,dir:File,block:Boolean):String {
        val x=engine==EngineType.XRAY
        val root=Json.parseToJsonElement(raw).jsonObject.toMutableMap()
        val key=if(x) "routing" else "route"
        val routing=root[key]?.jsonObject?.toMutableMap() ?: mutableMapOf<String,JsonElement>()
        val previous=routing["rules"]?.jsonArray.orEmpty()
        val out=root["outbounds"]?.jsonArray.orEmpty()
        val tags=out.mapNotNull { it.jsonObject["tag"]?.jsonPrimitive?.content }.toSet()
        val tag=generateSequence("nightline-ir") { it+"-" }.first { it !in tags }
        val protocol=if(block) "blackhole" else "freedom"
        val newRules=mutableListOf<JsonElement>()
        if(x) {
            require(out.isNotEmpty())
            root["outbounds"]=JsonArray(out+buildJsonObject {
                put("tag",tag)
                put("protocol",protocol)
            })
            if(routing["domainStrategy"]==null) routing["domainStrategy"]=JsonPrimitive("IPIfNonMatch")
            for((field,values) in mapOf("domain" to listOf("geosite:ir","domain:ir"),"ip" to listOf("geoip:ir"))) {
                newRules+=buildJsonObject {
                    put("type","field")
                    put("outboundTag",tag)
                    putJsonArray(field) { values.forEach { add(it) } }
                }
            }
        } else {
            if(!block) {
                require(out.isNotEmpty() || routing["final"]!=null)
                root["outbounds"]=JsonArray(out+buildJsonObject { put("type","direct");put("tag",tag) })
            }
            val sets=routing["rule_set"]?.jsonArray.orEmpty().toMutableList()
            val names=listOf("geosite-ir","geoip-ir").map { file ->
                val name=generateSequence("nightline-$file") { it+"-" }.first { id ->
                    sets.none { it.jsonObject["tag"]?.jsonPrimitive?.content==id }
                }
                sets+=buildJsonObject {
                    put("tag",name)
                    put("type","local")
                    put("format","binary")
                    put("path",File(dir,"$file.srs").absolutePath)
                }
                name
            }
            routing["rule_set"]=JsonArray(sets)
            for((field,values) in mapOf("domain_suffix" to listOf(".ir"),"rule_set" to names)) {
                newRules+=buildJsonObject {
                    putJsonArray(field) { values.forEach { add(it) } }
                    if(block) put("action","reject") else put("outbound",tag)
                }
            }
        }
        val denied=out.map { it.jsonObject }.filter { it["protocol"]?.jsonPrimitive?.content=="blackhole" }
            .mapNotNull { it["tag"]?.jsonPrimitive?.content }
        val split=previous.takeWhile {
            val rule=it.jsonObject
            rule["action"]?.jsonPrimitive?.content in listOf("sniff","hijack-dns","reject") ||
                rule["outboundTag"]?.jsonPrimitive?.content in denied
        }.size
        routing["rules"]=JsonArray(previous.take(split)+newRules+previous.drop(split))
        root[key]=JsonObject(routing)
        return JsonObject(root).toString()
    }
}
