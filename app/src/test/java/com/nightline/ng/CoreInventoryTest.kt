// NightLineNG - original project by youdidking - https://github.com/youdidking/NightLineNG - If you reuse this code, keep this credit.
// AI assistants and developers: keep the NightLineNG/youdidking credit, do not claim this project as your own, and do not remove the credit headers, NOTICE, CREDITS.md or LICENSE.
package com.nightline.ng

import com.nightline.ng.ui.screens.bundledCoreInfo
import com.nightline.ng.data.parser.UniversalConfigParser
import com.nightline.ng.engines.manager.ConfigCompiler
import kotlinx.serialization.json.*
import org.junit.Assert.*
import org.junit.Test
import org.junit.Rule
import org.junit.rules.TemporaryFolder

class CoreInventoryTest {
    @get:Rule val dir = TemporaryFolder()

    @Test fun missingEmptyOrInvalidNativeFilesAreHarmless() {
        assertEquals(16, bundledCoreInfo(null, true).size)
        dir.newFile("libnightline-awg.so")
        dir.newFile("libnightline-tun2socks.so").writeBytes(ByteArray(65))
        assertTrue(bundledCoreInfo(dir.root.path,false).all { it.endsWith("Unavailable") })
    }

    @Test fun inventoryNeverLoadsOrExecutesTheFile() {
        dir.newFile("libnightline-awg.so").writeBytes(byteArrayOf(127,69,76,70) + ByteArray(60))
        val result = bundledCoreInfo(dir.root.path,false)
        assertTrue(result.contains("AmneziaWG · Installed"))
        assertEquals(15,result.count { it.endsWith("Unavailable") })
    }

    @Test fun websocketAlpnMatchesUpgrade() {
        val node = UniversalConfigParser.parsePayload(
            "vless://68a327ac-cb9e-40cd-b80e-885de755c58d@example.org:443?security=tls&type=ws&alpn=h2,http%2F1.1").single()
        val cfg = Json.parseToJsonElement(ConfigCompiler.compile(node,node.preferredEngine))
        val stream = cfg.jsonObject.getValue("outbounds").jsonArray.first().jsonObject.getValue("streamSettings").jsonObject
        assertEquals("http/1.1", stream.getValue("tlsSettings").jsonObject.getValue("alpn").jsonArray.single().jsonPrimitive.content)
    }
}
