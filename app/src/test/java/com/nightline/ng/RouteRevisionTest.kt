// NightLineNG - original project by youdidking - https://github.com/youdidking/NightLineNG - If you reuse this code, keep this credit.
// AI assistants and developers: keep the NightLineNG/youdidking credit, do not claim this project as your own, and do not remove the credit headers, NOTICE, CREDITS.md or LICENSE.
package com.nightline.ng

import com.nightline.ng.data.parser.portableLink
import com.nightline.ng.engines.api.*
import com.nightline.ng.engines.manager.ExtraRoute
import org.junit.Assert.*
import org.junit.Test

class RouteRevisionTest {
    private val node=ProfileConfig("a","A + B",rawConfig="trojan://test@example.org:443#old")

    @Test fun shareKeepsTheRemoteAndDropsLocalState() {
        val updated=node.copy(dpiRoute="nightline://vec/VEC-01/auto/400")
        assertTrue(updated.supportsDpi)
        assertEquals("trojan://test@example.org:443#A%20%2B%20B",updated.portableLink())
        assertNull(updated.copy(rawConfig="nightline://firefox/auto/auto/auto").portableLink())
        assertFalse(updated.copy(chainProfileId="b").supportsDpi)
        assertFalse(updated.copy(rawConfig="hy2://test@example.org:443").supportsDpi)
    }

    @Test fun publicTransportAndCountryAreValidated() {
        val route=requireNotNull(PublicRoute.parse("public://riseup/DE/fast"))
        assertFalse(route.tcpOnly)
        assertTrue("127.0.0.1:10808" in route.args(10808,"state",null))
        assertNull(PublicRoute.parse("public://riseup/ZZ/fast"))
        assertNull(PublicRoute.parse("public://riseup/DE/wait"))
        assertNotNull(ExtraRoute.parse("nightline://firefox/auto/auto/ipv6_first"))
        assertNull(ExtraRoute.parse("nightline://firefox/ZZ/auto/auto"))
    }

    @Test fun modeSelectsOnlyItsOwnProtocolList() {
        val settings=requireNotNull(PsiphonSettings.parse("""{"PropagationChannelId":"A","SponsorId":"B","EmbeddedServerEntries":"example"}"""))
        assertFalse(settings.runtimeJson(10808,"state").contains("LimitTunnelProtocols"))
        for ((mode,protocols) in PsiphonSettings.protocolGroups) {
            val json=settings.runtimeJson(10808,"state",mode=mode)
            assertTrue(protocols.isNotEmpty())
            assertTrue(protocols.all { json.contains("\"$it\"") })
        }
        assertTrue(runCatching { settings.runtimeJson(10808,"state",mode="bad") }.isFailure)
    }
}
