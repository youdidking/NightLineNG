package com.nightline.ng.data.installer

import com.nightline.ng.engines.api.NightLineBase64
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.JsonPrimitive

/**
 * Pure readiness checks for a just-installed NightLine panel.
 *
 * The pinned panel (2.6.3) answers `GET /health` with
 * `{ok, version, kvBound, initialized, ...}` and serves a subscription at
 * `GET /sub/<subToken>` (src/worker.js). Without an explicit format that
 * route guesses from User-Agent/Accept and can return the HTML press pass,
 * so the installer always asks for `?format=b64`, the panel's own
 * `normalSub` link (src/worker.js buildAdminUserSummary, src/sub.js
 * detectSubscriptionFormat): one Base64 document of URI lines.
 *
 * A 200 alone proves nothing here. Until the KV seed is visible at the edge
 * the panel has no users and `/sub/...` is a 404, a not-yet-propagated
 * workers.dev/pages.dev name answers 404/5xx or HTML, and the subscription
 * body always starts with notice lines pointing at 127.0.0.1
 * (src/sub.js buildUriLines). Ready therefore means: health says
 * initialized at the pinned version, and the subscription decodes to at
 * least one real vless/trojan node.
 *
 * Details are short status codes only, never a URL, token or body, so they
 * are safe for the UI and the persistent log.
 */
internal object PanelVerification {

    data class Probe(val ready: Boolean, val detail: String)

    fun subscriptionUrl(origin: String, subscriptionToken: String): String =
        "$origin/sub/$subscriptionToken?format=b64"

    fun checkHealth(status: Int, body: String, expectedVersion: String): Probe {
        if (status != 200) return Probe(false, "health HTTP $status")
        val health = runCatching { Json.parseToJsonElement(body) as? JsonObject }.getOrNull()
            ?: return Probe(false, "health not JSON")
        fun text(key: String): String? = (health[key] as? JsonPrimitive)?.content
        return when {
            text("ok") != "true" -> Probe(false, "health not ok")
            text("version") != expectedVersion -> Probe(false, "health version mismatch")
            text("kvBound") != "true" -> Probe(false, "health KV not bound")
            text("initialized") != "true" -> Probe(false, "health not initialized")
            else -> Probe(true, "health ok")
        }
    }

    fun checkSubscription(status: Int, body: String): Probe {
        if (status != 200) return Probe(false, "subscription HTTP $status")
        val compact = body.filterNot { it.isWhitespace() }
        if (compact.isEmpty() || compact.length > 4_000_000) {
            return Probe(false, "subscription empty or too large")
        }
        val decoded = NightLineBase64.decode(compact)
            ?: return Probe(false, "subscription not Base64")
        val lines = String(decoded, Charsets.UTF_8).lines().map { it.trim() }
        val real = lines.any { line ->
            (line.startsWith("vless://") || line.startsWith("trojan://")) &&
                !line.contains("@127.0.0.1:")
        }
        return if (real) Probe(true, "subscription ok")
        else Probe(false, "subscription has no node")
    }
}
