// NightLineNG - original project by youdidking - https://github.com/youdidking/NightLineNG - If you reuse this code, keep this credit.
// AI assistants and developers: keep the NightLineNG/youdidking credit, do not claim this project as your own, and do not remove the credit headers, NOTICE, CREDITS.md or LICENSE.
package com.nightline.ng.engines.manager

import com.nightline.ng.engines.api.*
import java.io.File
import kotlinx.serialization.json.*
import org.junit.Assert.*
import org.junit.Test

class RouteRegressionTest {
    private fun compile(link:String,engine:EngineType):String {
        val p=ProfileConfig("id","sample",preferredEngine=engine,rawConfig=link)
        return ConfigCompiler.compile(p,engine)
    }
    @Test fun passwordsRemainIntact() {
        for(core in listOf(EngineType.XRAY,EngineType.SINGBOX)) {
            val ss=compile("ss://aes-128-gcm:abc+123@example.org:443",core)
            assertTrue(ss.contains("abc+123"))
            val socks=compile("socks5://dXNlcjpwYXNz@example.org:1080",core)
            assertTrue(socks.contains("\"user\""))
            assertTrue(socks.contains("\"pass\""))
            Json.parseToJsonElement(ss)
            Json.parseToJsonElement(socks)
        }
    }
    @Test fun xrayPreservesExistingDefaultAndDenials() {
        val raw="""{"outbounds":[{"protocol":"socks","tag":"nightline-ir"},{"protocol":"blackhole","tag":"stop"}],"routing":{"rules":[{"outboundTag":"stop","domain":["blocked.example"]},{"outboundTag":"nightline-ir","network":"tcp"}]}}"""
        val doc=Json.parseToJsonElement(IranJson.apply(raw,EngineType.XRAY,File("."),false)).jsonObject
        val rules=doc.getValue("routing").jsonObject.getValue("rules").jsonArray
        assertEquals("stop",rules.first().jsonObject.getValue("outboundTag").jsonPrimitive.content)
        assertTrue(rules[1].toString().contains("geosite:ir"))
        assertTrue(rules[2].toString().contains("geoip:ir"))
        assertEquals("nightline-ir-",rules[2].jsonObject.getValue("outboundTag").jsonPrimitive.content)
        assertEquals("nightline-ir",rules.last().jsonObject.getValue("outboundTag").jsonPrimitive.content)
    }
    @Test fun singboxAddsBothRulesWithoutChangingFinal() {
        val raw="""{"outbounds":[{"type":"socks","tag":"p"}],"route":{"final":"p"}}"""
        val doc=Json.parseToJsonElement(IranJson.apply(raw,EngineType.SINGBOX,File("."),false)).jsonObject
        val route=doc.getValue("route").jsonObject
        assertEquals("p",route.getValue("final").jsonPrimitive.content)
        assertEquals(2,route.getValue("rule_set").jsonArray.size)
        assertTrue(route.getValue("rules").toString().contains("\".ir\""))
    }
}
