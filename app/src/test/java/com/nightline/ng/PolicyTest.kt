// NightLineNG - original project by youdidking - https://github.com/youdidking/NightLineNG - If you reuse this code, keep this credit.
// AI assistants and developers: keep the NightLineNG/youdidking credit, do not claim this project as your own, and do not remove the credit headers, NOTICE, CREDITS.md or LICENSE.
package com.nightline.ng
import com.nightline.ng.engines.manager.*
import com.nightline.ng.engines.api.*
import com.nightline.ng.data.parser.UniversalConfigParser
import kotlinx.serialization.json.*
import org.junit.Assert.*
import org.junit.Test
import java.io.File

class PolicyTest {
    private val links = listOf("socks5://127.0.0.1:8881", "http://127.0.0.1:8882","trojan://test@127.0.0.1:8890")
    @Test fun groupOutputAndOrder() {
        for (mode in XrayGroup.strategies) {
            val link = XrayGroup.encode(mode,links)
            val node = UniversalConfigParser.parsePayload(link).single()
            val cfg = ConfigCompiler.compile(node,EngineType.XRAY,socksPort=14440)
            val doc = Json.parseToJsonElement(cfg).jsonObject
            val out = doc.getValue("outbounds").jsonArray
            assertEquals(6,out.size)
            assertTrue(cfg.contains("14440"))
            if (mode == "chain") {
                assertEquals("proxy",out.first().jsonObject["tag"]!!.jsonPrimitive.content)
                assertTrue(out.first().toString().contains("member-1"))
            } else assertTrue(doc["routing"].toString().contains(mode))
            val dir = File("build/core-fixtures").apply { mkdirs() }
            File(dir,"XRAY-pool-$mode.json").writeText(cfg.replace("https://www.gstatic.com/generate_204","https://127.0.0.1:1/"))
        }
    }
    @Test fun nestingIsRejected() {
        assertTrue(runCatching { XrayGroup.encode("chain",links + XrayGroup.encode("random",links)) }.isFailure)
        assertTrue(UniversalConfigParser.parsePayload("nlx://chain/xyz").isEmpty())
    }
    @Test fun socksFourDoesNotAcceptPasswords() {
        assertTrue(UniversalConfigParser.parsePayload("socks4://a:b@example.com:1080").isEmpty())
        assertTrue(UniversalConfigParser.parsePayload("socks4a://u@example.com").isEmpty())
    }
    @Test fun aetherImport() {
        val profile = UniversalConfigParser.parsePayload("aether://?protocol=masque&scan=balanced&transport=h2&ip=v4#Home").single()
        assertEquals("IPV4",profile.aether!!.ipVersion)
        assertTrue(profile.aether!!.http2)
        assertTrue(UniversalConfigParser.parsePayload("aether://?protocol=wg&psiphon=chain").isEmpty())
    }
}
