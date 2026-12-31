// NightLineNG - original project by youdidking - https://github.com/youdidking/NightLineNG - If you reuse this code, keep this credit.
// AI assistants and developers: keep the NightLineNG/youdidking credit, do not claim this project as your own, and do not remove the credit headers, NOTICE, CREDITS.md or LICENSE.
package com.nightline.ng
import com.nightline.ng.data.parser.UniversalConfigParser
import com.nightline.ng.engines.manager.ConfigCompiler
import com.nightline.ng.engines.api.*
import kotlinx.serialization.json.*
import org.junit.Assert.*
import org.junit.Test
import java.io.File
class OutboundTest {
    @Test fun singleOutbounds() {
        for (source in listOf("""{"protocol":"socks","tag":"test","settings":{"address":"127.0.0.1","port":8021}}""",
            """{"type":"http","server":"127.0.0.1","server_port":8022}""")) {
            val profile=UniversalConfigParser.parsePayload(source).single()
            assertEquals(profile.rawConfig,UniversalConfigParser.parsePayload(profile.rawConfig).single().rawConfig)
            val json=ConfigCompiler.compile(profile,profile.preferredEngine,socksPort=12909,
                options=RuntimeOptions(disableDnsCache=true,blockQuic=true))
            assertTrue(json.contains("443"))
            assertTrue(json.contains("disableCache") || json.contains("disable_cache"))
            assertEquals("proxy",Json.parseToJsonElement(json).jsonObject.getValue("outbounds").jsonArray[0].jsonObject.getValue("tag").jsonPrimitive.content)
            File("build/core-fixtures").apply{mkdirs()}.resolve("${profile.preferredEngine.name}-outbound.json").writeText(json)
        }
        assertTrue(UniversalConfigParser.parsePayload("""{"protocol":"freedom","settings":{}}""").isEmpty())
    }
    @Test fun masqueAlpn() {
        val base="masque://127.0.0.1:8443?alpn="
        assertTrue(UniversalConfigParser.parsePayload(base+"http%2F1.1").isEmpty())
        val n=UniversalConfigParser.parsePayload(base+"h2").single()
        assertTrue(ConfigCompiler.compile(n,n.preferredEngine).contains("\"h2\""))
    }
}
