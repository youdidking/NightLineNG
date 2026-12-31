// NightLineNG - original project by youdidking - https://github.com/youdidking/NightLineNG - If you reuse this code, keep this credit.
// AI assistants and developers: keep the NightLineNG/youdidking credit, do not claim this project as your own, and do not remove the credit headers, NOTICE, CREDITS.md or LICENSE.
package com.nightline.ng.engines.manager

import com.nightline.ng.engines.api.PsiphonOptions
import com.nightline.ng.engines.api.PsiphonSettings
import com.nightline.ng.engines.api.PsiphonProtocols
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.jsonArray
import kotlinx.serialization.json.jsonObject
import kotlinx.serialization.json.jsonPrimitive
import org.junit.Assert.*
import org.junit.Test

class Psiphon127Test {

    @Test fun protocolCatalogMatchesShir() {
        assertEquals(25, PsiphonProtocols.all.size)
        assertEquals(25, PsiphonProtocols.all.distinct().size)
        assertEquals(
            listOf("SSH", "FRONTED-MEEK-CDN-OSSH"),
            PsiphonProtocols.parse(listOf("fronted-meek-cdn-ossh", "SSH", "SSH", "BOGUS"))
        )
    }

    @Test fun optionsNormalizeAndValidate() {
        val o = PsiphonOptions(
            beastWorkers = 999, tactics = "bogus", establishTimeoutSeconds = 42,
            conduitTimeoutSeconds = 600, cdnIps = "1.1.1.1\n999.1.1.1\n1.1.1.1",
            cdnSnis = "Example.COM\nnot a host"
        ).normalized()
        assertEquals(250, o.beastWorkers)
        assertEquals("auto", o.tactics)
        assertEquals(180, o.establishTimeoutSeconds)
        assertEquals(600, o.conduitTimeoutSeconds)
        assertEquals("1.1.1.1", o.cdnIps)
        assertEquals("example.com", o.cdnSnis)
    }

    @Test fun overlayCarriesEveryParameter() {
        val options = PsiphonOptions(
            beastMode = true, beastWorkers = 60, disableTimeouts = true,
            tactics = "off", establishTimeoutSeconds = 300, conduitTimeoutSeconds = 300,
            customProtocols = listOf("SSH", "INPROXY-WEBRTC-OSSH"),
            cdnIps = "1.1.1.1", cdnSnis = "example.com", alternateDns = true
        )
        val json = Json.parseToJsonElement(
            PattRuntime.overlay("patt://psiphon/auto/auto/auto", stored = options)
        ).jsonObject
        assertEquals(
            listOf("SSH", "INPROXY-WEBRTC-OSSH"),
            json.getValue("LimitTunnelProtocols").jsonArray.map { it.jsonPrimitive.content }
        )
        assertEquals("true", json.getValue("DisableTactics").jsonPrimitive.content)
        assertEquals("true", json.getValue("AggressiveEstablishment").jsonPrimitive.content)
        assertEquals("60", json.getValue("ConnectionWorkerPoolSize").jsonPrimitive.content)
        assertEquals("60", json.getValue("ConnectionWorkerPoolMaxSize").jsonPrimitive.content)
        assertEquals("0.1", json.getValue("NetworkLatencyMultiplierLambda").jsonPrimitive.content)
        assertEquals("300", json.getValue("EstablishTunnelTimeoutSeconds").jsonPrimitive.content)
        assertTrue(json.containsKey("InproxyRejectProxyCountryCodes"))
        assertTrue(json.containsKey("FrontedMeekCDNScanSpec"))
        assertTrue(json.containsKey("DNSResolverAlternateServers"))
        assertEquals("true", json.getValue("EmitDiagnosticNotices").jsonPrimitive.content)
        assertEquals("true", json.getValue("EmitDiagnosticNetworkParameters").jsonPrimitive.content)
    }

    @Test fun conduitOverlayUsesConduitTimeoutAndPreset() {
        val json = Json.parseToJsonElement(
            PattRuntime.overlay(
                "patt://psiphon/auto/conduit/auto",
                stored = PsiphonOptions(conduitTimeoutSeconds = 120)
            )
        ).jsonObject
        assertEquals("120", json.getValue("EstablishTunnelTimeoutSeconds").jsonPrimitive.content)
        assertEquals(
            11,
            json.getValue("LimitTunnelProtocols").jsonArray.size
        )
        assertFalse(json.containsKey("DisableTactics"))
    }

    @Test fun legacyExtrasStillHonoured() {
        val o = PattRuntime.psiphonOptions("patt://psiphon/auto/cdn/auto?1/1/1/off/auto/90/alternate")
        assertTrue(o.beastMode)
        assertTrue(o.disableTimeouts)
        assertTrue(o.fetchServerListOnConnect)
        assertEquals("off", o.tactics)
        assertEquals(90, o.establishTimeoutSeconds)
        assertTrue(o.alternateDns)
    }

    @Test fun logShowsStageProtocolAndDestination() {
        val dial = PsiphonLog.fromEngineLine(
            """[psiphon] ConnectingServer {"ipAddress":"203.0.113.7","tunnelProtocol":"FRONTED-MEEK-CDN-OSSH","region":"NL"}"""
        )
        assertEquals("Dialling server 203.0.113.7 · protocol FRONTED-MEEK-CDN-OSSH · region NL", dial?.text)

        val scan = PsiphonLog.fromMessage(
            "cdn fronting scan progress (attempts: 40, candidates: 200, working: 2)"
        )
        assertEquals("CDN scan in progress · tried 40/200 · working 2", scan?.text)

        val found = PsiphonLog.fromMessage(
            """cdn fronting scan found (ip: 203\.0\.113\.9, sni: example.com)"""
        )
        assertEquals("CDN route found · IP 203.0.113.9 · SNI example.com", found?.text)

        val conduit = PsiphonLog.fromMessage(
            "tunnel connected via Conduit relay (protocol: INPROXY-WEBRTC-OSSH, country: DE)"
        )
        assertEquals("Connected via Conduit · protocol INPROXY-WEBRTC-OSSH · country DE", conduit?.text)
        assertTrue(conduit!!.ready)

        val inproxy = PsiphonLog.fromDiagnosticMessage(
            """Info: {"message":"inproxy-dial: ICE gathering OK","duration":"320ms","attempt":"3"}"""
        )
        assertEquals("Conduit #3 ICE gathering OK (320ms)", inproxy?.text)
    }

    @Test fun regionCatalogIsCompleteAndPickerNeverShrinks() {
        assertEquals(49, PsiphonSettings.REGION_CATALOG.size)
        assertEquals(49, PsiphonSettings.REGION_CATALOG.distinct().size)
        assertTrue(PsiphonSettings.REGION_CATALOG.all(PsiphonSettings::validRegion))
        // Before any core announcement the full catalogue is offered.
        assertEquals(
            PsiphonSettings.REGION_CATALOG.sorted(),
            PsiphonSettings.pickerRegions(emptyList())
        )
        // A partial announcement never removes catalogue countries.
        val picker = PsiphonSettings.pickerRegions(listOf("NL", "DE"))
        assertEquals(49, picker.size)
        assertTrue(picker.containsAll(listOf("AE", "GB", "US", "ZA")))
        // A reported code outside the catalogue is kept, not dropped.
        assertTrue(PsiphonSettings.pickerRegions(listOf("IS", "LU")).contains("LU"))
    }

    @Test fun exitRegionsLogIsCompleteWithCount() {
        val all = PsiphonSettings.REGION_CATALOG
        val notice = PsiphonLog.fromNotice(
            "AvailableEgressRegions",
            Json.parseToJsonElement(
                "{\"regions\":[" + all.joinToString(",") { "\"$it\"" } + ",\"NL\"]}"
            ).jsonObject
        )
        assertEquals(
            "Exit regions available (49): " + all.sorted().joinToString(" "),
            notice?.text
        )
        val line = PsiphonLog.fromMessage(
            "psiphon can leave from: US, DE, NL, DE"
        )
        assertEquals("Exit regions available (3): DE NL US", line?.text)
    }

    @Test fun logRedactsSecrets() {
        val event = PsiphonLog.fromMessage(
            "psiphon dial failed SponsorId=SECRETVALUE123 at 203.0.113.7:443"
        )
        assertNotNull(event)
        assertFalse(event!!.text.contains("SECRETVALUE123"))
        assertTrue(event.text.contains("203.0.113.7"))
    }
}
