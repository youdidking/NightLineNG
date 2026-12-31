// NightLineNG - original project by youdidking - https://github.com/youdidking/NightLineNG - If you reuse this code, keep this credit.
// AI assistants and developers: keep the NightLineNG/youdidking credit, do not claim this project as your own, and do not remove the credit headers, NOTICE, CREDITS.md or LICENSE.
package com.nightline.ng

import com.nightline.ng.data.network.NodeAnalyzer
import com.nightline.ng.data.network.ResolverCheck
import com.nightline.ng.data.parser.UniversalConfigParser
import com.nightline.ng.engines.api.*
import com.nightline.ng.engines.manager.*
import com.nightline.ng.ui.screens.*
import kotlinx.serialization.json.*
import org.junit.Assert.*
import org.junit.Test

class Release14Test {
    @Test fun isolatedClashNode() {
        val yaml="""
            allow-lan: true
            external-controller: 0.0.0.0:9090
            proxies:
              - {name: example, type: socks5, server: example.org, port: 1080}
              - {name: rejected, type: http, server: example.org, port: 500000}
        """.trimIndent()
        val profile=UniversalConfigParser.parsePayload(yaml).single()
        assertEquals(EngineType.CONCORD,profile.preferredEngine)
        assertEquals("example.org" to 1080,NodeAnalyzer.extractHostPort(profile))
        assertEquals(profile.rawConfig,UniversalConfigParser.parsePayload(profile.rawConfig).single().rawConfig)
        val output=Json.parseToJsonElement(ClashConfig.render(profile.rawConfig,2048)).jsonObject
        assertFalse("external-controller" in output)
        assertFalse(output.getValue("allow-lan").jsonPrimitive.boolean)
        assertEquals(2048,output.getValue("mixed-port").jsonPrimitive.int)
    }

    @Test fun noFlagFromNameOrRequestedRegion() {
        val p=UniversalConfigParser.parsePayload("patt://psiphon/US/direct/auto").single()
        assertEquals("--",profileBadge(p.copy(name="🇩🇪 DE Frankfurt")))
        assertTrue(isUntestableRawJson(p))
        assertNull(NodeAnalyzer.extractHostPort(p))
        assertFalse(PattRuntime.valid("patt://psiphon/US/direct/auto --extra"))
    }

    @Test fun noStaleOrDuplicateShortlistHits() {
        val p=ProfileConfig("1","sample",rawConfig="patt://wg/auto/auto/auto",preferredEngine=EngineType.PATT,
            lastTestType="HTTP",lastPingMs=87,lastTestedMillis=1000L)
        val group=listOf(p,p.copy(id="2"),p.copy(id="3",lastTestType="TCP"),p.copy(id="4",lastPingMs=-1))
        assertEquals(listOf(p),warpShortlist(group,2000L))
        assertTrue(warpShortlist(group,90_000_000L).isEmpty())
    }

    @Test fun dnsOnlyRejectsOtherPorts() {
        val json=ConfigCompiler.compile(SessionLauncher.dnsSession,EngineType.SINGBOX,
            options=RuntimeOptions(dnsOnly=true,dnsUrl="https://dns.google/dns-query"))
        val root=Json.parseToJsonElement(json).jsonObject
        val rules=root.getValue("route").jsonObject.getValue("rules").jsonArray
        assertEquals("hijack-dns",rules.first().jsonObject.getValue("action").jsonPrimitive.content)
        assertEquals("reject",rules.last().jsonObject.getValue("action").jsonPrimitive.content)
    }

    @Test fun dnsRequiresMatchingQuestionAndAnswer() {
        val q=NodeAnalyzer.dnsQueryExampleCom()
        val reply=q+byteArrayOf(0xc0.toByte(),12,0,1,0,1,0,0,0,60,0,4,1,2,3,4)
        reply[2]=0x81.toByte()
        reply[3]=0x80.toByte()
        reply[7]=1
        assertTrue(ResolverCheck.validReply(q,reply))
        assertFalse(ResolverCheck.validReply(q,reply.copyOf(reply.size-1)))
        reply[0]=0
        assertFalse(ResolverCheck.validReply(q,reply))
    }
}
