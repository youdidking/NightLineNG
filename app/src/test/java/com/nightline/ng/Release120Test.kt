// NightLineNG - original project by youdidking - https://github.com/youdidking/NightLineNG - If you reuse this code, keep this credit.
// AI assistants and developers: keep the NightLineNG/youdidking credit, do not claim this project as your own, and do not remove the credit headers, NOTICE, CREDITS.md or LICENSE.
package com.nightline.ng

import com.nightline.ng.data.parser.*
import com.nightline.ng.engines.api.*
import com.nightline.ng.ui.screens.compareVersion
import com.nightline.ng.ui.screens.describeRoute
import org.junit.Assert.*
import org.junit.Test

class Release120Test {
    @Test fun versionNumbersCompareNumerically() {
        assertTrue(compareVersion("v1.14.11","1.14.9")>0)
        assertTrue(compareVersion("v26.12.22","v27.1.1")<0)
        assertEquals(0,compareVersion("1.2.0","v1.2.0"))
    }
    @Test fun routeNamesAreSpecific() {
        for((mode,title) in mapOf("tor" to "Tor","psiphon" to "Psiphon","wg" to "WARP","masque" to "WARP")) {
            val p=ProfileConfig("id","Server",preferredEngine=EngineType.PATT,rawConfig="patt://$mode/auto/auto/auto")
            assertEquals(title,describeRoute(p).core)
        }
    }
    @Test fun mixedSubscriptionKeepsBothNodes() {
        val raw="""{"type":"http","server":"127.0.0.1","server_port":8021}"""
        val link="trojan://demo@example.org:443#Sample"
        val items=listOf(raw,link).map { requireNotNull(UniversalConfigParser.parsePayload(it).single().portableLink()) }
        assertEquals(2,UniversalConfigParser.parsePayload(sharePayload(items)).size)
        assertNull(ProfileConfig("id","empty",rawConfig="""{"outbounds":[]}""").portableLink())
    }
    @Test fun wireGuardExportContainsTheActualKeys() {
        val keys=WireGuardParams(NightLineBase64.encode(ByteArray(32){-1}),NightLineBase64.encode(ByteArray(32){42}),
            "192.0.2.2/32","192.0.2.1:51820",reserved="1,2,3")
        val profile=ProfileConfig("id","تهران",preferredEngine=EngineType.SINGBOX,wireGuard=keys,rawConfig="")
        val link=requireNotNull(profile.portableLink())
        val result=requireNotNull(UniversalConfigParser.parsePayload(link).single().wireGuard)
        assertEquals(keys.privateKey,result.privateKey)
        assertEquals(keys.publicKey,result.publicKey)
        assertEquals(keys.reserved,result.reserved)
        assertNull(profile.copy(wireGuard=keys.copy(privateKey="")).portableLink())
    }
}
