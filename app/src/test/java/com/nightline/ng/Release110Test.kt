// NightLineNG - original project by youdidking - https://github.com/youdidking/NightLineNG - If you reuse this code, keep this credit.
// AI assistants and developers: keep the NightLineNG/youdidking credit, do not claim this project as your own, and do not remove the credit headers, NOTICE, CREDITS.md or LICENSE.
package com.nightline.ng

import com.nightline.ng.engines.api.PublicRoute
import com.nightline.ng.engines.api.RouteOptions
import com.nightline.ng.engines.manager.BridgeCatalog
import org.junit.Assert.*
import org.junit.Test

class Release110Test {
    @Test fun directoryUsesTransportFromEachLine() {
        val snow = "snowflake 192.0.2.3:80 url=https://example.org/"
        val web = "webtunnel 192.0.2.5:443 url=https://example.net/"
        val rows = BridgeCatalog.parse("""{"new":["$snow","Bridge $snow","$web","obfs4 192.0.2.1:8000","unknown 1.2.3.4:80"]}""")
        assertEquals(listOf(snow,web), rows)
        assertThrows(IllegalArgumentException::class.java) { BridgeCatalog.parse("""{"bad":["invalid"]}""") }
        assertNull(BridgeCatalog.normalize("$snow\nSocksPort 8080"))
    }

    @Test fun manualAndLiveBridgesAreExclusive() {
        val live = RouteOptions(bridgeSource="snowflake")
        live.arguments("tor","auto","first")
        assertThrows(IllegalArgumentException::class.java) { live.arguments("tor","auto","never") }
        assertThrows(IllegalArgumentException::class.java) {
            live.copy(bridges="obfs4 192.0.2.3:80").arguments("tor","auto","first")
        }
    }

    @Test fun publicPortRoundTrip() {
        val raw = "public://riseup/DE/fast/udp/443"
        assertEquals(raw,PublicRoute.parse(raw)?.uri)
        assertNull(PublicRoute.parse("public://riseup/DE/fast/udp/65536"))
        assertNull(PublicRoute.parse("public://opera/EU/fast/udp/443"))
    }
}
