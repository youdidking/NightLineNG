// NightLineNG - original project by youdidking - https://github.com/youdidking/NightLineNG - If you reuse this code, keep this credit.
// AI assistants and developers: keep the NightLineNG/youdidking credit, do not claim this project as your own, and do not remove the credit headers, NOTICE, CREDITS.md or LICENSE.
package com.nightline.ng.engines.manager

import com.nightline.ng.engines.vec.model.VectorCatalog
import com.nightline.ng.engines.api.EngineType
import org.junit.Assert.*
import org.junit.Test

class ExtraRouteTest {
    @Test fun vectorsRoundTrip() {
        assertEquals(29, VectorCatalog.VECTOR_REGISTRY.map { it.vectorId }.distinct().size)
        for (vector in VectorCatalog.VECTOR_REGISTRY) {
            val route = ExtraRoute("vec", vector.vectorId, "fixed", "400")
            assertEquals(route, ExtraRoute.parse(route.uri))
            assertEquals(EngineType.VEC, route.engine)
        }
    }
    @Test fun advancedVectors() {
        for (id in ExtraRoute.masks.keys) assertNotNull(ExtraRoute.parse("nightline://vec/$id/fixed/preset"))
        assertNotNull(ExtraRoute.parse("nightline://vec/VEC-02/auto/128_40_single"))
        assertNull(ExtraRoute.parse("nightline://vec/VEC-02/auto/128_999_single"))
    }
    @Test fun firefoxTransport() {
        for (mode in listOf("h1","h2","h3")) {
            val route = ExtraRoute("firefox","DE",mode,"dual")
            assertEquals(route, ExtraRoute.parse(route.uri))
            assertEquals(EngineType.FIREFOX, route.engine)
        }
    }
    @Test fun firefoxEntries() {
        assertNotNull(ExtraRoute.parse("nightline://firefox/FI/relay/auto"))
        assertTrue(FirefoxPlan.methods("relay",false).isEmpty())
        for(split in listOf("first-byte","sni","off","record")) {
            val uri="nightline://firefox/FI/h2/ipv4/$split"
            assertEquals(uri,ExtraRoute.parse(uri)?.uri)
        }
        assertNull(ExtraRoute.parse("nightline://firefox/FI/h2/ipv4/unsupported"))
        assertEquals(listOf("h2","h1"),FirefoxPlan.methods("auto",true))
        assertEquals(listOf("h2","h1","h3"),FirefoxPlan.methods("auto",false))
        assertTrue(FirefoxPlan.retry("upstream_proxy"))
        assertFalse(FirefoxPlan.retry("location_refused"))
        assertFalse(FirefoxPlan.retry("quota"))
        assertFalse(FirefoxPlan.retry("chain_changed"))
    }
    @Test fun malformedProfiles() {
        listOf("vec/VEC-99/fixed/400","vec/VEC-01/auto/0","firefox/ZZ/h2/auto",
            "firefox/DE/h4/dual","firefox/auto/h3/ipv4?key=secret","firefox/DE/h2/auto/..")
            .forEach { assertNull(ExtraRoute.parse("nightline://$it")) }
    }
}
