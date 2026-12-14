package com.nightline.ng

import com.nightline.ng.data.manual.MasqueVariants
import com.nightline.ng.engines.api.EngineType
import com.nightline.ng.engines.api.MasqueConfig
import com.nightline.ng.engines.api.ProfileConfig
import com.nightline.ng.engines.api.ProfileKind
import com.nightline.ng.engines.api.ProfileOptionRules
import com.nightline.ng.engines.api.RuntimeOptions
import com.nightline.ng.engines.manager.ConfigCompiler
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class AdvancedEnginesUnitTests {
    @Test fun masqueVariantsAreBoundedAndKeepAccount() {
        val source = ProfileConfig(
            id = "m", name = "M", kind = ProfileKind.MASQUE,
            preferredEngine = EngineType.MASQUE, rawConfig = "{\"placeholder\":true}",
            masqueConfig = MasqueConfig(endpointHost = "192.0.2.1")
        )
        val out = MasqueVariants.build(source, MasqueVariants.Request(
            count = 4, transports = listOf("H2", "H3"), ports = listOf(443, 8443),
            snis = listOf("example.com"), enableIpv6 = true
        ))
        assertEquals(4, out.size)
        assertTrue(out.all { it.rawConfig == source.rawConfig && it.masqueConfig?.endpointHost == "192.0.2.1" })
        assertEquals(4, out.map { it.id }.distinct().size)
        assertNull(ProfileOptionRules.normalizedMasque(MasqueConfig(sni = "bad host")))
        assertNull(ProfileOptionRules.normalizedMasque(MasqueConfig(mtu = 9000)))
    }

    @Test fun advancedXrayAndSingBoxFieldsReachCores() {
        val profile = ProfileConfig(id = "v", name = "V",
            rawConfig = "vless://11111111-1111-1111-1111-111111111111@example.com:443?type=tcp&security=none&headerType=http&host=example.com")
        val opts = RuntimeOptions(blockUdp443 = true, secondaryDnsUrl = "https://8.8.8.8/dns-query",
            dnsDisableCache = true, xrayHandshakeSeconds = 10, xrayConnIdleSeconds = 300,
            httpHeaderUserAgent = "NightLine-Test/1")
        val xray = ConfigCompiler.compile(profile, EngineType.XRAY, options = opts)
        assertTrue(xray.contains("\"network\":\"udp\",\"port\":\"443\""))
        assertTrue(xray.contains("https://8.8.8.8/dns-query"))
        assertTrue(xray.contains("\"disableCache\":true"))
        assertTrue(xray.contains("\"handshake\":10"))
        assertTrue(xray.contains("NightLine-Test/1"))
        val sing = ConfigCompiler.compile(profile, EngineType.SINGBOX, options = opts)
        assertTrue(sing.contains("\"network\":\"udp\",\"port\":443,\"action\":\"reject\""))
    }
}
