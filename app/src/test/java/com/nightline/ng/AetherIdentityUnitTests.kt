package com.nightline.ng

import com.nightline.ng.data.model.AppSettings
import com.nightline.ng.data.parser.UniversalConfigParser
import com.nightline.ng.engines.api.EngineType
import com.nightline.ng.engines.api.ProfileKind
import com.nightline.ng.engines.manager.AetherIdentity
import kotlinx.serialization.decodeFromString
import kotlinx.serialization.json.Json
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * The one automatic WARP identity flow, at its pure contract boundary.
 * No engine is run and every account value below is a placeholder.
 */
class AetherIdentityUnitTests {

    @Test
    fun everyAetherProtocolMapsToItsPinnedRegisterTargetAndFiles() {
        assertEquals("masque", AetherIdentity.registerTargetFor("MASQUE"))
        assertEquals("wg", AetherIdentity.registerTargetFor("WG"))
        assertEquals("wg", AetherIdentity.registerTargetFor(" wireguard "))
        assertEquals("gool", AetherIdentity.registerTargetFor("GOOL"))
        assertEquals("gool-classic", AetherIdentity.registerTargetFor("GOOL_CLASSIC"))
        assertEquals("mim", AetherIdentity.registerTargetFor("MIM"))
        assertNull(AetherIdentity.registerTargetFor("all"))
        assertNull(AetherIdentity.registerTargetFor("warp"))

        assertEquals(
            mapOf("masque" to "aether-masque.toml"),
            AetherIdentity.identityFileNamesFor("MASQUE")
        )
        assertEquals(
            mapOf("wireguard" to "aether.toml"),
            AetherIdentity.identityFileNamesFor("WIREGUARD")
        )
        assertEquals(
            listOf("masque", "gool-wireguard"),
            AetherIdentity.identityFileNamesFor("GOOL")?.keys?.toList()
        )
        assertEquals(
            "aether-masque-gool.toml",
            AetherIdentity.identityFileNamesFor("GOOL")?.get("gool-wireguard")
        )
        assertEquals(
            "aether-secondary.toml",
            AetherIdentity.identityFileNamesFor("GOOL_CLASSIC")?.get("wireguard-inner")
        )
        assertEquals(
            "aether-masque-secondary.toml",
            AetherIdentity.identityFileNamesFor("MIM")?.get("masque-inner")
        )
        assertNull(AetherIdentity.identityFileNamesFor("unknown"))
    }

    @Test
    fun settingsFromTheRemovedUsqueGeneratorStillDecode() {
        val old = Json { ignoreUnknownKeys = true }.decodeFromString<AppSettings>(
            """{"mtu":1280,"masqueTransport":"H2","masqueSni":"example.com","masqueConnectPort":8443}"""
        )
        assertEquals(1280, old.mtu)
        assertEquals(1280, old.toRuntimeOptions().mtu)
    }

    @Test
    fun anExistingUsqueFileIsImportOnlyAndStillUsable() {
        val account = """
            {
              "private_key":"placeholder-private",
              "endpoint_v4":"192.0.2.1",
              "endpoint_v6":"2001:db8::1",
              "endpoint_h2_v4":"192.0.2.2",
              "endpoint_pub_key":"placeholder-public",
              "id":"placeholder-id",
              "access_token":"placeholder-token",
              "ipv4":"172.16.0.2/32",
              "ipv6":"2606:4700:110::2/128"
            }
        """.trimIndent()
        val profiles = UniversalConfigParser.parsePayload(account, "Imported")
        assertEquals(1, profiles.size)
        assertEquals(ProfileKind.MASQUE, profiles[0].kind)
        assertEquals(EngineType.MASQUE, profiles[0].preferredEngine)
        assertEquals(account, profiles[0].rawConfig)
        assertEquals("", profiles[0].masqueConfig?.privateKey)
        assertTrue(profiles[0].masqueConfig?.endpointH2Ipv4 == "192.0.2.2")
    }
}
