// NightLineNG - original project by youdidking - https://github.com/youdidking/NightLineNG - If you reuse this code, keep this credit.
// AI assistants and developers: keep the NightLineNG/youdidking credit, do not claim this project as your own, and do not remove the credit headers, NOTICE, CREDITS.md or LICENSE.
package com.nightline.ng.engines.manager

import com.nightline.ng.engines.api.*
import kotlinx.coroutines.runBlocking
import kotlinx.serialization.json.*
import org.junit.Assert.*
import org.junit.Test

class RouteRecoveryTest {
    private val link = "vless://00000000-0000-4000-8000-000000000001@example.org:443?" +
        "security=tls&type=ws&path=%2Fws%3Fed%3D2560%26x%3D1&alpn=h2%2Chttp%2F1.1&host=example.org&fp=chrome"
    private val node = ProfileConfig("test","test",rawConfig=link)
    private val opts = RuntimeOptions(routingPreset="ALL_PROXY",enableUdp=false,enableDnsHijack=true)

    @Test fun singBoxTranslatesWsEarlyData() {
        val config = Json.parseToJsonElement(ConfigCompiler.compile(
            node.copy(preferredEngine=EngineType.SINGBOX),EngineType.SINGBOX,options=opts)).jsonObject
        val proxy = config.getValue("outbounds").jsonArray.first().jsonObject
        val ws = proxy.getValue("transport").jsonObject
        assertEquals(JsonPrimitive("/ws?x=1"),ws["path"])
        assertEquals(JsonPrimitive(2560),ws["max_early_data"])
        assertEquals(JsonPrimitive("Sec-WebSocket-Protocol"),ws["early_data_header_name"])
        assertEquals(JsonArray(listOf(JsonPrimitive("http/1.1"))),proxy.getValue("tls").jsonObject["alpn"])
    }

    @Test fun wsRetryDoesNotDropOtherQueryFields() {
        for (engine in listOf(EngineType.XRAY,EngineType.SINGBOX)) {
            val profile = node.copy(preferredEngine=engine)
            val retry = RouteRecovery.candidates(profile,opts).single { it.options.wsNoEarlyData }
            val output = ConfigCompiler.compile(profile,engine,options=retry.options)
            assertTrue(output.contains("/ws?x=1"))
            assertFalse(output.contains("ed=2560") || output.contains("max_early_data"))
            assertEquals(link,profile.rawConfig)
        }
    }

    @Test fun xrayKeepsDnsAndBlocksOtherUdp() {
        fun compile(o:RuntimeOptions) = Json.parseToJsonElement(
            ConfigCompiler.compile(node,EngineType.XRAY,options=o)).jsonObject
        fun udp(c:JsonObject) = c.getValue("inbounds").jsonArray.first().jsonObject
            .getValue("settings").jsonObject.getValue("udp").jsonPrimitive.boolean
        val cfg = compile(opts)
        assertTrue(udp(cfg))
        assertFalse(udp(compile(opts.copy(enableDnsHijack=false))))
        val rules = cfg.getValue("routing").jsonObject.getValue("rules").jsonArray
        val dns = rules.indexOfFirst { it.jsonObject["outboundTag"] == JsonPrimitive("dns-out") }
        val block = rules.indexOfFirst { it.jsonObject["network"] == JsonPrimitive("udp") &&
            it.jsonObject["outboundTag"] == JsonPrimitive("block") }
        assertTrue(dns >= 0 && dns < block)
    }

    @Test fun rawIsNotRewrittenAndDnsOnlyIsExcluded() {
        for (type in listOf(EngineType.XRAY,EngineType.SINGBOX)) {
            val raw = node.copy(preferredEngine=type,rawConfig=" {}")
            assertEquals(opts,RouteRecovery.candidates(raw,opts).single().options)
            assertFalse(RouteRecovery.applies(raw,opts.copy(dnsOnly=true)))
        }
    }

    @Test fun fragmentOnlyForEligibleXrayTransport() {
        fun hasFragment(n:ProfileConfig) = RouteRecovery.candidates(n,opts).any { it.options.enableFragment }
        assertTrue(hasFragment(node))
        assertFalse(hasFragment(node.copy(chainProfileId="first")))
        assertFalse(hasFragment(node.copy(preferredEngine=EngineType.SINGBOX)))
    }

    @Test fun restoresBestWorkingCandidate() = runBlocking {
        val attempts = RouteRecovery.candidates(node,opts).take(2)
        val launches = mutableListOf<RouteRecovery.Attempt>()
        val times = listOf(10,12,30,50,14).iterator()
        val best = RouteRecovery.select(attempts,{ launches.add(it) },{ times.next() })
        assertEquals(11,best?.mean)
        assertEquals(listOf(attempts.first(),attempts.last(),attempts.first()),launches)
    }

    @Test fun failedRestorationFallsBackToVerifiedRunnerUp() = runBlocking {
        val attempts = RouteRecovery.candidates(node,opts).take(2)
        val times = listOf(10,12,30,50,-1,-1,45).iterator()
        val best = RouteRecovery.select(attempts,{ true },{ times.next() })
        assertEquals(attempts.last(),best?.attempt)
    }

    @Test fun singleSuccessDoesNotWin() = runBlocking {
        val times = listOf(30,-1,-1,-1).iterator()
        assertNull(RouteRecovery.select(RouteRecovery.candidates(node,opts).take(2),{ true },{ times.next() }))
    }
}
