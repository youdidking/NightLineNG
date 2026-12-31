// NightLineNG - original project by youdidking - https://github.com/youdidking/NightLineNG - If you reuse this code, keep this credit.
// AI assistants and developers: keep the NightLineNG/youdidking credit, do not claim this project as your own, and do not remove the credit headers, NOTICE, CREDITS.md or LICENSE.
package com.nightline.ng

import com.nightline.ng.data.network.NodeAnalyzer
import com.nightline.ng.engines.api.*
import com.nightline.ng.ui.screens.nodeDescriptor
import kotlinx.serialization.json.Json
import kotlinx.serialization.encodeToString
import kotlinx.serialization.decodeFromString
import org.junit.Assert.*
import org.junit.Test

class ConnectionOptionsTest {
    @Test fun mtuDoesNotInventAnAnswerWhenIcmpIsBlocked() {
        assertNull(com.nightline.ng.ui.screens.measureMtu { false })
        assertEquals(1428,com.nightline.ng.ui.screens.measureMtu { it<=1428 } ?: 0)
        assertEquals(1500,com.nightline.ng.ui.screens.measureMtu { true } ?: 0)
    }
    @Test fun realDelayRejectsUnstableSamples() {
        assertEquals(-1,NodeAnalyzer.representativeDelay(listOf(-1,25,-1)))
        assertEquals(25,NodeAnalyzer.representativeDelay(listOf(60,25)))
        assertEquals(60,NodeAnalyzer.representativeDelay(listOf(60,25,800)))
        assertEquals(-1,NodeAnalyzer.representativeDelay(emptyList()))
    }
    @Test fun noRestartOfflineAndRecoveryBacksOff() {
        val health=PathHealth()
        repeat(5) { assertFalse(health.observe(-1,false,0L)) }
        repeat(2) { assertFalse(health.observe(-1,true,0L)) }
        assertTrue(health.observe(-1,true,0L))
        repeat(4) { assertFalse(health.observe(-1,true,90_000L)) }
        assertTrue(health.observe(-1,true,120_000L))
        assertFalse(health.observe(30,true,121_000L))
        repeat(2) { assertFalse(health.observe(-1,true,122_000L)) }
        assertTrue(health.observe(-1,true,123_000L))
    }
    @Test fun publicRoutesAreBoundToLoopback() {
        for(raw in listOf("public://veepn/auto/wait","public://veepn/auto/fast","public://vpngate/JP/fast")) {
            val route=requireNotNull(PublicRoute.parse(raw))
            assertEquals(raw,route.uri)
            val args=route.args(10808,"state",10900)
            assertTrue("127.0.0.1:10808" in args && "127.0.0.1:10900" in args)
        }
        assertNull(PublicRoute.parse("public://opera/--bad/fast"))
        assertNull(PublicRoute.parse("public://vpngate/DE/wait"))
    }
    @Test fun settingsSurviveSerializationWithoutLeakingIntoLabels() {
        val opts=RouteOptions(scan="verified",family="both",peer="192.0.2.1:443")
        val p=ProfileConfig("1","Config 1","Aether",rawConfig="patt://wg/auto/auto/auto",
            preferredEngine=EngineType.PATT,routeOptions=opts)
        assertEquals(p,Json.decodeFromString<ProfileConfig>(Json.encodeToString(p)))
        assertEquals("WARP · WG · 443",nodeDescriptor(p))
        assertTrue("--peer" in opts.arguments("wg","auto","auto"))
    }
    @Test fun manualInputsAreBounded() {
        val opts=RouteOptions(sni="example.org",fragmentSize="16-32",fragmentDelay="0-10")
        assertTrue("--fragment" in opts.arguments("masque","h2","auto"))
        assertTrue(runCatching { opts.arguments("wg","auto","auto") }.isFailure)
        assertTrue(runCatching { opts.copy(fragmentSize="50-4").arguments("masque","h2","auto") }.isFailure)
        assertTrue(runCatching { RouteOptions(bridges="--flag").arguments("tor","auto","first") }.isFailure)
        assertTrue("--tor-bridge" in RouteOptions(bridges="192.0.2.2:443").arguments("tor","auto","first"))
        assertTrue("--psiphon-cdn-sni" in RouteOptions(cdnIp="192.0.2.5",sni="example.org").arguments("psiphon","cdn","auto"))
    }
}
