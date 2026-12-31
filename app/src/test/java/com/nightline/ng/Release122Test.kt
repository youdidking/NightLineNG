// NightLineNG - original project by youdidking - https://github.com/youdidking/NightLineNG - If you reuse this code, keep this credit.
// AI assistants and developers: keep the NightLineNG/youdidking credit, do not claim this project as your own, and do not remove the credit headers, NOTICE, CREDITS.md or LICENSE.
package com.nightline.ng

import com.nightline.ng.engines.api.NightLineBase64
import com.nightline.ng.engines.api.PublicRoute
import com.nightline.ng.engines.api.RouteOptions
import com.nightline.ng.engines.manager.PattRuntime
import com.nightline.ng.ui.screens.ConfigFields
import com.nightline.ng.ui.screens.stableDelay
import kotlinx.serialization.json.*
import org.junit.Assert.*
import org.junit.Test

class Release122Test {
    @Test fun uriKeepsUnknownParametersAndFragment() {
        val source="vless://demo@[2001:db8::1]:443?type=ws&x=a%2Bb&x=2&host=h#name"
        val form=ConfigFields(source)
        fun index(key:String)=form.fields.indexOfFirst { it.first==key }
        assertEquals(source,form.build(emptyMap()))
        val next=form.build(mapOf(index("security") to "tls",index("sni") to "site.example",index("host") to ""))
        assertTrue(next.startsWith("vless://demo@[2001:db8::1]:443?type=ws&x=a%2Bb&x=2&"))
        assertTrue(next.contains("security=tls"))
        assertTrue(next.endsWith("sni=site.example#name"))
        assertFalse(next.contains("host=h"))
    }
    @Test fun vmessRetainsNumberAndNestedObjects() {
        val source="""{"add":"example.org","port":80,"id":"demo","other":{"flag":false}}"""
        val form=ConfigFields("vmess://"+NightLineBase64.encode(source.toByteArray()))
        val edited=form.build(mapOf(form.fields.indexOfFirst { it.first=="port" } to "443"))
        val result=Json.parseToJsonElement(String(requireNotNull(NightLineBase64.decode(edited.substringAfter("://"))),Charsets.UTF_8)).jsonObject
        assertEquals(JsonPrimitive(443),result["port"])
        assertEquals(JsonPrimitive(false),result.getValue("other").jsonObject["flag"])
    }
    @Test fun cdnPriorityAndBuiltInFallback() {
        val group=buildJsonObject { putJsonArray("IPCandidates") { add("192.0.2.1") } }
        val data=Json.parseToJsonElement(PattRuntime.overlay("patt://psiphon/auto/cdn/auto",group)).jsonObject
        assertEquals(JsonPrimitive(true),data["FrontedMeekCDNScanUseBuiltInSpec"])
        assertEquals(group,data["FrontedMeekCDNScanSpec"])
        assertTrue(runCatching { RouteOptions(cdnGroup="Akamai",cdnIp="203.0.113.0/33").arguments("psiphon","cdn","auto") }.isFailure)
        assertNull(PublicRoute.parse("public://opera/EU/fast"))
    }
    @Test fun stabilityPenalizesJitterAndTimeouts() {
        assertNull(stableDelay(listOf(2,3,-1)))
        assertEquals(105,stableDelay(listOf(105,95,100)) ?: -1)
    }
}
