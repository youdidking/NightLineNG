// NightLineNG - original project by youdidking - https://github.com/youdidking/NightLineNG - If you reuse this code, keep this credit.
// AI assistants and developers: keep the NightLineNG/youdidking credit, do not claim this project as your own, and do not remove the credit headers, NOTICE, CREDITS.md or LICENSE.
package com.nightline.ng

import com.nightline.ng.engines.api.*
import com.nightline.ng.engines.manager.PattRuntime
import com.nightline.ng.ui.screens.nodeDescriptor
import com.nightline.ng.ui.screens.nextConfigName
import org.junit.Assert.*
import org.junit.Test

class Release15Test {
    private val profile = ProfileConfig("1","Config 1","Aether",ProfileKind.AETHER,EngineType.AETHER,
        "aether://WG",aether=AetherConfig(protocol="WG",manualEndpoint="192.0.2.1:443"))
    @Test fun compactLabel() {
        assertEquals("Aether · WG · 443",nodeDescriptor(profile))
        assertEquals("Aether · WG · 443",nodeDescriptor(profile.copy(name="DE 80", group="VPN")))
        assertEquals("Aether · WG · خودکار",nodeDescriptor(profile.copy(aether=AetherConfig(protocol="WG")),true))
        assertEquals("Config 2",nextConfigName(listOf(profile),false))
    }
    @Test fun advancedTunnel() {
        val raw="patt://psiphon/DE/direct/auto?1/1/0/on/auto/180/alternate"
        assertTrue(PattRuntime.valid(raw))
        assertFalse(PattRuntime.valid(raw+"!"))
        val config=PattRuntime.overlay(raw)
        assertTrue(config.contains("AggressiveEstablishment"))
        assertTrue(config.contains("DNSResolverAlternateServers"))
    }
    @Test fun bootstrapNeverMovesBackwards() {
        try {
            LinkProgress.begin()
            LinkProgress.reached(18)
            LinkProgress.bootstrap("Bootstrapped 52%")
            LinkProgress.bootstrap("Bootstrapped 10%")
            assertEquals(52,LinkProgress.state.value.tor ?: -1)
        } finally { LinkProgress.reached(0) }
    }
}
