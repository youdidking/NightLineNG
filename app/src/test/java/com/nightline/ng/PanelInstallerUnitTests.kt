package com.nightline.ng

import com.nightline.ng.data.installer.CloudflarePanelInstaller
import com.nightline.ng.data.installer.NightLineInitialState
import com.nightline.ng.data.installer.PanelVerification
import com.nightline.ng.engines.api.NightLineBase64
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.JsonArray
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.JsonPrimitive
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test
import javax.crypto.SecretKeyFactory
import javax.crypto.spec.PBEKeySpec

/**
 * Pinned NightLine 2.6.3 panel contract (src/worker.js, src/sub.js,
 * src/storage.js, src/state-commit.js at the commit in
 * CloudflarePanelInstaller), without any network or account. Every
 * credential here is generated inside the test or made up.
 */
class PanelInstallerUnitTests {

    private fun JsonObject.obj(key: String): JsonObject = this[key] as JsonObject
    private fun JsonObject.text(key: String): String = (this[key] as JsonPrimitive).content

    @Test
    fun subscriptionLinkAsksForTheExplicitBase64Format() {
        // Bare /sub/<token> guesses a format from User-Agent/Accept in the
        // panel and can answer the HTML press pass; ?format=b64 is its own
        // normalSub link.
        assertEquals(
            "https://panel.example/sub/abc234?format=b64",
            PanelVerification.subscriptionUrl("https://panel.example", "abc234")
        )
    }

    @Test
    fun healthMustBeInitializedAtThePinnedVersionWithKv() {
        val ok = """{"ok":true,"version":"2.6.3","kvBound":true,"initialized":true,"ts":1}"""
        assertTrue(PanelVerification.checkHealth(200, ok, "2.6.3").ready)
        // The exact states a fresh install passes through: name not
        // propagated, seed not visible in KV yet, HTML from the edge.
        assertEquals("health HTTP 404", PanelVerification.checkHealth(404, "", "2.6.3").detail)
        assertFalse(
            PanelVerification.checkHealth(
                200,
                """{"ok":true,"version":"2.6.3","kvBound":true,"initialized":false}""",
                "2.6.3"
            ).ready
        )
        assertFalse(
            PanelVerification.checkHealth(
                200,
                """{"ok":true,"version":"2.6.3","kvBound":false,"initialized":true}""",
                "2.6.3"
            ).ready
        )
        assertEquals("health version mismatch", PanelVerification.checkHealth(200, ok, "9.9.9").detail)
        assertFalse(PanelVerification.checkHealth(200, "<html>edge</html>", "2.6.3").ready)
        assertFalse(PanelVerification.checkHealth(500, ok, "2.6.3").ready)
    }

    @Test
    fun subscriptionMustDecodeToARealNodeNotOnlyNotices() {
        val notice = "vless://00000000-0000-0000-0000-000000000000@127.0.0.1:443" +
            "?encryption=none&type=tcp#notice"
        val node = "vless://11111111-1111-1111-1111-111111111111@panel.example:443" +
            "?encryption=none&type=ws&security=tls&sni=panel.example#node"
        fun b64(text: String): String = NightLineBase64.encode(text.toByteArray(Charsets.UTF_8))

        assertTrue(PanelVerification.checkSubscription(200, b64("$notice\n$node\n")).ready)
        assertTrue(PanelVerification.checkSubscription(200, b64("trojan://x@panel.example:443#n")).ready)
        // Seed not visible yet: the panel has no users and answers 404.
        assertEquals(
            "subscription HTTP 404",
            PanelVerification.checkSubscription(404, """{"ok":false}""").detail
        )
        assertFalse(PanelVerification.checkSubscription(200, b64(notice)).ready)
        assertFalse(PanelVerification.checkSubscription(200, "<html>press pass</html>").ready)
        assertFalse(PanelVerification.checkSubscription(200, "").ready)
        assertFalse(PanelVerification.checkSubscription(503, b64(node)).ready)
    }

    @Test
    fun seedMatchesThePinnedFirstRunDocument() {
        val seed = NightLineInitialState.generate(nowMillis = 1_800_000_000_000L, pages = false)
        val root = Json.parseToJsonElement(seed.stateJson) as JsonObject
        assertEquals("3", root.text("version"))
        assertEquals("1", root.text("revision"))
        assertEquals("1", root.text("configRevision"))
        assertEquals("nl:state:v2", NightLineInitialState.STATE_KEY)

        val auth = root.obj("auth")
        assertEquals("10000", auth.text("iter"))
        assertEquals("1", auth.text("ver"))
        assertTrue(Regex("^[0-9a-f]{32}$").matches(auth.text("salt")))
        assertTrue(Regex("^[0-9a-f]{64}$").matches(auth.text("secret")))
        assertEquals(48, seed.adminPassword.length)
        // The hand-rolled PBKDF2 must equal the platform one the panel's
        // WebCrypto deriveBits computes, or the shown password cannot log in.
        val salt = auth.text("salt").chunked(2).map { it.toInt(16).toByte() }.toByteArray()
        val derived = SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256")
            .generateSecret(PBEKeySpec(seed.adminPassword.toCharArray(), salt, 10_000, 256))
            .encoded.joinToString("") { "%02x".format(it.toInt() and 0xff) }
        assertEquals(auth.text("hash"), derived)

        val user = (root["users"] as JsonArray).single() as JsonObject
        assertEquals(seed.subscriptionToken, user.text("subToken"))
        assertEquals(16, seed.subscriptionToken.length)
        assertEquals("true", user.text("enabled"))
        assertTrue(Regex("^[0-9a-f]{56}$").matches(user.text("trojanHash")))
        assertEquals("0", user.text("trafficLimitGB"))
        assertEquals("0", user.text("expiresAt"))

        val settings = root.obj("settings")
        assertEquals("2048", settings.text("earlyData"))
        assertEquals(
            listOf("443", "8443", "2053", "2083", "2087", "2096"),
            (settings["tlsPorts"] as JsonArray).map { (it as JsonPrimitive).content }
        )
        assertEquals("false", settings.text("enableECH"))
        assertEquals("", root.obj("cfApi").text("token"))
        assertFalse(seed.stateJson.contains(seed.adminPassword))
    }

    @Test
    fun pagesSeedUsesOnlyThePagesOverrides() {
        val seed = NightLineInitialState.generate(nowMillis = 1_800_000_000_000L, pages = true)
        val settings = (Json.parseToJsonElement(seed.stateJson) as JsonObject).obj("settings")
        assertEquals("0", settings.text("earlyData"))
        assertEquals(
            listOf("443"),
            (settings["tlsPorts"] as JsonArray).map { (it as JsonPrimitive).content }
        )
        assertEquals("http/1.1", settings.text("alpn"))
    }

    @Test
    fun retryRecognisesItsOwnRewrittenSeedAndRefusesForeignState() {
        val seed = NightLineInitialState.generate(nowMillis = 1_800_000_000_000L)
        assertTrue(NightLineInitialState.isOwnState(seed.stateJson, seed))
        // The panel rewrites revision/updatedAt on its first save; a retry
        // after that must not call its own panel somebody else's.
        val rewritten = seed.stateJson
            .replaceFirst("\"revision\":1", "\"revision\":7")
            .replaceFirst("\"updatedAt\":1800000000000", "\"updatedAt\":1800000060000")
        assertFalse(rewritten == seed.stateJson)
        assertTrue(NightLineInitialState.isOwnState(rewritten, seed))

        val foreign = NightLineInitialState.generate(nowMillis = 1_800_000_000_000L)
        assertFalse(NightLineInitialState.isOwnState(foreign.stateJson, seed))
        assertFalse(NightLineInitialState.isOwnState("not json", seed))
        assertFalse(NightLineInitialState.isOwnState("""{"users":[]}""", seed))
    }

    @Test
    fun logCodeIsFixedAndSeparateFromTheUiMessage() {
        val error = CloudflarePanelInstaller.InstallException(
            "Cloudflare HTTP 403 - quoted server text", "cloudflare-http-403"
        )
        assertEquals("cloudflare-http-403", error.logCode)
        assertFalse(error.logCode.contains("quoted"))
        assertEquals("install-error", CloudflarePanelInstaller.InstallException("x").logCode)
    }
}
