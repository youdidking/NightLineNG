package com.nightline.ng.data.installer

import android.content.Context
import com.nightline.ng.engines.api.LogBus
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.withContext
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.JsonArray
import kotlinx.serialization.json.JsonElement
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.JsonPrimitive
import kotlinx.serialization.json.buildJsonObject
import kotlinx.serialization.json.put
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.MultipartBody
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.RequestBody
import okhttp3.RequestBody.Companion.toRequestBody
import java.io.IOException
import java.net.URLEncoder
import java.security.MessageDigest
import java.security.SecureRandom
import java.util.concurrent.TimeUnit

/**
 * In-app NightLine panel installer (Cloudflare Workers and Pages).
 *
 * Call order and payloads follow the pinned upstream src/installer.js
 * runInstallation() — see the pinned constants below for the commit and the deliberate
 * deviations (bundled pinned bundle instead of downloading main, account
 * picker instead of "token must see exactly one account", retry-in-place
 * instead of delete-on-error). The app never contacts the hosted installer
 * site and never sends the token anywhere except api.cloudflare.com.
 *
 * The token is a plain parameter: it is not stored in this class, not
 * written to disk, not logged, and is redacted out of Cloudflare error
 * text before an error is thrown.
 */
class CloudflarePanelInstaller(private val context: Context) {

    data class Account(val id: String, val name: String)

    enum class Step { ACCOUNT, PACKAGE, STORAGE, SECURITY, WORKER, PUBLISH, VERIFY }

    enum class Target { WORKERS, PAGES }

    data class Progress(val step: Step, val percent: Int, val done: Boolean = false)

    data class Result(
        val panelUrl: String,
        val adminPassword: String,
        /** Extra vs upstream: the panel's own /sub/<subToken>?format=b64 link. */
        val subscriptionUrl: String,
        val scriptName: String,
        val kvTitle: String,
        val version: String,
        /** True only when /health and the real subscription both answered. */
        val verified: Boolean,
        /** Short status code when not verified; never a URL or a secret. */
        val verifyDetail: String = ""
    )

    data class Verification(val verified: Boolean, val detail: String)

    /**
     * [message] is for the UI only and may quote Cloudflare's own error
     * text; [logCode] is a fixed literal (plus an HTTP status where there
     * is one) and is the only part that may reach the persistent log.
     */
    class InstallException(message: String, val logCode: String = "install-error") :
        Exception(message)

    /**
     * One install attempt, generated once and reused by every retry in the
     * same screen session. Reusing the names and the exact state bytes is
     * what makes a retry idempotent: the KV title is found instead of
     * duplicated, an already-seeded state is recognised byte-for-byte, and
     * re-PUTting the same script/subdomain is a no-op in effect.
     *
     * Memory only, on purpose: it contains the admin password and the
     * subscription token. If the process dies after KV was seeded, the
     * password is gone and the honest recovery is deleting that Worker/KV
     * in the dashboard and installing again — never a persisted secret.
     */
    class Attempt internal constructor(val target: Target) {
        internal val script: String =
            "nightline-free-" + randomHex(6) // upstream: 12 hex chars
        internal val subdomainCandidate: String = "nightline-free-" + randomHex(4)
        internal val seed = NightLineInitialState.generate(pages = target == Target.PAGES)
        internal var kvAttempted = false
        internal var namespaceId: String? = null
        internal var uploadAttempted = false
        internal var projectAttempted = false
        val kvTitle: String get() = "$script-kv"
    }

    fun newAttempt(target: Target): Attempt = Attempt(target)

    private val http = OkHttpClient.Builder()
        .connectTimeout(15, TimeUnit.SECONDS)
        .readTimeout(60, TimeUnit.SECONDS)
        .writeTimeout(60, TimeUnit.SECONDS)
        .build()

    /** Local validation, same rules as upstream readInput(). Null = usable. */
    fun tokenProblem(raw: String): String? {
        val token = raw.trim()
        return when {
            Regex("^(?:gh[pousr]_|github_pat_)").containsMatchIn(token) ->
                "github-token"
            !Regex("^[A-Za-z0-9_-]{20,512}$").matches(token) -> "malformed-token"
            else -> null
        }
    }

    /**
     * GET /accounts. Upstream asks per_page=2 and refuses anything but one
     * account; the app shows a picker instead, so it asks for a page and
     * the UI must say the list may be truncated if it comes back full.
     */
    suspend fun loadAccounts(token: String): List<Account> = withContext(Dispatchers.IO) {
        try {
            val result = cf(token, "/accounts?per_page=50") as? JsonArray
                ?: throw InstallException("Cloudflare returned no account list.", "accounts-no-list")
            result.mapNotNull { element ->
                val obj = element as? JsonObject ?: return@mapNotNull null
                val id = obj.string("id")?.takeIf { Regex("^[a-f0-9]{32}$").matches(it) }
                    ?: return@mapNotNull null
                Account(id, obj.string("name").orEmpty().ifBlank { id })
            }.ifEmpty { throw InstallException("This token cannot see any Cloudflare account.", "accounts-none") }
        } catch (e: InstallException) {
            LogBus.log("PanelInstaller", "accounts failed code=${e.logCode}", "ERROR")
            throw e
        }
    }

    suspend fun install(
        token: String,
        account: Account,
        attempt: Attempt,
        onProgress: (Progress) -> Unit
    ): Result {
        // No token, password or subscription link
        // ever reaches the persistent log (LogBus redacts again anyway).
        LogBus.log("PanelInstaller", "install started target=${attempt.target}")
        return try {
            installAttempt(token, account, attempt, onProgress).also {
                LogBus.log(
                    "PanelInstaller",
                    "install published target=${attempt.target} verified=${it.verified} ${it.verifyDetail}".trim()
                )
            }
        } catch (e: InstallException) {
            // Fixed code only: the UI message may quote Cloudflare text
            // and never belongs in a persistent log.
            LogBus.log("PanelInstaller", "install failed target=${attempt.target} code=${e.logCode}", "ERROR")
            throw e
        }
    }

    private suspend fun installAttempt(
        token: String,
        account: Account,
        attempt: Attempt,
        onProgress: (Progress) -> Unit
    ): Result = withContext(Dispatchers.IO) {
        val accountId = account.id

        // 1. workers.dev subdomain: keep an existing one, register only if
        //    the account has none (account-wide, hard to change later).
        onProgress(Progress(Step.ACCOUNT, 3))
        val pages = attempt.target == Target.PAGES
        // Pages needs no workers.dev subdomain and must not register one.
        var subdomain: String? = null
        if (!pages) {
        subdomain = (cf(token, "/accounts/$accountId/workers/subdomain", allowMissing = true)
            as? JsonObject)?.string("subdomain")
        if (subdomain.isNullOrBlank()) {
            subdomain = (cf(
                token, "/accounts/$accountId/workers/subdomain", method = "PUT",
                body = jsonBody(buildJsonObject { put("subdomain", attempt.subdomainCandidate) })
            ) as? JsonObject)?.string("subdomain")
        }
        if (subdomain == null || !Regex("^[a-z0-9-]+$").matches(subdomain)) {
            throw InstallException("workers.dev is not available on this account; check it in the dashboard.", "workers-subdomain-unavailable")
        }
        }
        onProgress(Progress(Step.ACCOUNT, 14, done = true))

        // 2. Bundled, hash-pinned panel bundle (no network, no GitHub).
        onProgress(Progress(Step.PACKAGE, 16))
        val source = loadPinnedBundle()
        onProgress(Progress(Step.PACKAGE, 25, done = true))

        // 3. Dedicated KV namespace, found again on retry instead of duplicated.
        onProgress(Progress(Step.STORAGE, 28))
        val namespaceId = attempt.namespaceId ?: run {
            val existing = listNamespaces(token, accountId).firstOrNull { it.second == attempt.kvTitle }
            when {
                existing != null && attempt.kvAttempted -> existing.first
                existing != null -> throw InstallException(
                    "A KV namespace named ${attempt.kvTitle} already exists and was not created by this attempt; not touching it.", "kv-name-taken"
                )
                else -> {
                    attempt.kvAttempted = true
                    (cf(
                        token, "/accounts/$accountId/storage/kv/namespaces", method = "POST",
                        body = jsonBody(buildJsonObject { put("title", attempt.kvTitle) })
                    ) as? JsonObject)?.string("id")
                        ?: throw InstallException("Cloudflare did not return a KV namespace id.", "kv-id-missing")
                }
            }
        }.also { attempt.namespaceId = it }
        onProgress(Progress(Step.STORAGE, 38, done = true))

        // 4. Seed admin state BEFORE the Worker exists, so the panel is
        //    never publicly claimable. SETUP_LOCKED below is the second lock.
        onProgress(Progress(Step.SECURITY, 40))
        val statePath = "/accounts/$accountId/storage/kv/namespaces/$namespaceId/values/" +
            URLEncoder.encode(NightLineInitialState.STATE_KEY, "UTF-8")
        val current = cfRaw(token, statePath) // raw bytes, null on 404
        when {
            current == null -> cf(
                token, statePath, method = "PUT",
                body = attempt.seed.stateJson.toRequestBody("text/plain; charset=utf-8".toMediaType())
            )
            // Retry after a lost response, including a seed the panel has
            // already rewritten itself; a foreign state is still refused.
            NightLineInitialState.isOwnState(current, attempt.seed) -> Unit
            else -> throw InstallException(
                "That KV namespace already holds a different panel state; refusing to overwrite it.", "kv-foreign-state"
            )
        }
        onProgress(Progress(Step.SECURITY, 50, done = true))

        val origin = if (pages) {
            installPages(token, accountId, attempt, namespaceId, source, onProgress)
        } else {
            // 5. Upload the Worker: multipart metadata + module, exactly the
            //    upstream bindings. No secrets, no cron, no routes, no DO.
            onProgress(Progress(Step.WORKER, 53))
            if (!attempt.uploadAttempted) {
                val scripts = cf(token, "/accounts/$accountId/workers/scripts") as? JsonArray
                if (scripts?.any { (it as? JsonObject)?.string("id") == attempt.script } == true) {
                    throw InstallException(
                        "A Worker named ${attempt.script} already exists and was not created by this attempt; not overwriting it.", "worker-name-taken"
                    )
                }
            }
            val metadata = buildJsonObject {
                put("main_module", "worker.js")
                put("compatibility_date", COMPATIBILITY_DATE)
                put("bindings", JsonArray(listOf(
                    buildJsonObject {
                        put("type", "kv_namespace"); put("name", "KV"); put("namespace_id", namespaceId)
                    },
                    buildJsonObject {
                        put("type", "plain_text"); put("name", "SETUP_LOCKED"); put("text", "true")
                    }
                )))
            }
            val form = MultipartBody.Builder().setType(MultipartBody.FORM)
                .addFormDataPart("metadata", null, metadata.toString().toRequestBody("application/json".toMediaType()))
                .addFormDataPart(
                    "worker.js", "worker.js",
                    source.toRequestBody("application/javascript+module".toMediaType())
                )
                .build()
            attempt.uploadAttempted = true
            cf(token, "/accounts/$accountId/workers/scripts/${attempt.script}", method = "PUT", body = form)
            onProgress(Progress(Step.WORKER, 72, done = true))

            // 6. Publish on workers.dev, previews off.
            onProgress(Progress(Step.PUBLISH, 75))
            cf(
                token, "/accounts/$accountId/workers/scripts/${attempt.script}/subdomain",
                method = "POST",
                body = jsonBody(buildJsonObject { put("enabled", true); put("previews_enabled", false) })
            )
            onProgress(Progress(Step.PUBLISH, 87, done = true))
            "https://${attempt.script}.$subdomain.workers.dev"
        }

        // 7. Wait for the panel to really answer, subscription included.
        //    Upstream probes /health three times in about a second and
        //    hands over no subscription; doing that here was the reported
        //    "Sync failed: HTTP ..." bug. A fresh workers.dev/pages.dev
        //    name and an eventually consistent KV seed (Cloudflare: up to
        //    60 s or more) routinely need longer, the panel caches an
        //    uninitialized fallback in the isolate for 15 s
        //    (src/storage.js CACHE_TTL_MS), and until the seed is visible
        //    /sub/... is a 404 because there are no users yet. So poll the
        //    real subscription (that route force-refreshes KV) and then
        //    /health, for minutes, and report the last status code.
        onProgress(Progress(Step.VERIFY, 90))
        val subscriptionUrl =
            PanelVerification.subscriptionUrl(origin, attempt.seed.subscriptionToken)
        val verification = pollPanel(origin, subscriptionUrl, VERIFY_WAIT_MS) { fraction ->
            onProgress(Progress(Step.VERIFY, 90 + (fraction * 9).toInt().coerceIn(0, 9)))
        }
        onProgress(Progress(Step.VERIFY, 100, done = true))

        Result(
            panelUrl = "$origin/panel",
            adminPassword = attempt.seed.adminPassword,
            subscriptionUrl = subscriptionUrl,
            scriptName = attempt.script,
            kvTitle = attempt.kvTitle,
            version = PANEL_VERSION,
            verified = verification.verified,
            verifyDetail = if (verification.verified) "" else verification.detail
        )
    }

    /**
     * Re-check an installed panel without reinstalling or touching
     * Cloudflare: the same subscription-then-health poll, used by the
     * screen's recheck button and before a subscription is stored, so a
     * still-propagating panel never becomes a dead stored subscription.
     */
    suspend fun verifyPanel(
        panelUrl: String,
        subscriptionUrl: String,
        waitMillis: Long = RECHECK_WAIT_MS
    ): Verification = withContext(Dispatchers.IO) {
        val origin = panelUrl.removeSuffix("/panel").trimEnd('/')
        pollPanel(origin, subscriptionUrl, waitMillis, null).also {
            LogBus.log("PanelInstaller", "panel recheck verified=${it.verified} ${it.detail}".trim())
        }
    }

    private suspend fun pollPanel(
        origin: String,
        subscriptionUrl: String,
        waitMillis: Long,
        onFraction: ((Double) -> Unit)?
    ): Verification {
        val started = System.nanoTime()
        var detail = "no answer"
        var rounds = 0
        while (true) {
            rounds++
            // Subscription first: it force-refreshes KV in the panel, so it
            // sees the seed as soon as the edge does, while /health can
            // still be serving the isolate's cached uninitialized state.
            val separator = if ('?' in subscriptionUrl) "&" else "?"
            val subscription = probe("$subscriptionUrl${separator}_install=${randomHex(8)}", "subscription") {
                PanelVerification.checkSubscription(it.first, it.second)
            }
            detail = subscription.detail
            if (subscription.ready) {
                val health = probe("$origin/health?_install=${randomHex(8)}", "health") {
                    PanelVerification.checkHealth(it.first, it.second, PANEL_VERSION)
                }
                if (health.ready) return Verification(true, "rounds=$rounds")
                detail = health.detail
            }
            val elapsed = (System.nanoTime() - started) / 1_000_000
            if (elapsed >= waitMillis) break
            onFraction?.invoke(elapsed.toDouble() / waitMillis)
            delay(minOf(VERIFY_INTERVAL_MS, waitMillis - elapsed))
        }
        return Verification(false, "$detail · rounds=$rounds")
    }

    /** One GET against the panel itself; network failure is a status, not a throw. */
    private fun probe(
        url: String,
        label: String,
        check: (Pair<Int, String>) -> PanelVerification.Probe
    ): PanelVerification.Probe {
        val request = Request.Builder()
            .url(url)
            .header("Cache-Control", "no-store")
            .header("User-Agent", "NightLineNG/1.0.0")
            .build()
        return try {
            http.newBuilder().callTimeout(15, TimeUnit.SECONDS).build()
                .newCall(request).execute().use { response ->
                    val body = response.body
                    if (body != null && body.contentLength() > 4_000_000L) {
                        PanelVerification.Probe(false, "$label too large")
                    } else {
                        check(response.code to body?.string().orEmpty())
                    }
                }
        } catch (e: IOException) {
            // DNS not propagated, TLS or a filtered workers.dev/pages.dev
            // name all land here; the class name is the honest detail and
            // carries no host or token (exception messages can).
            PanelVerification.Probe(false, "$label ${e.javaClass.simpleName}")
        }
    }

    /**
     * Pages Advanced Mode, following upstream src/installer.js and the
     * official Direct Upload API: create the project with production and
     * preview KV + SETUP_LOCKED, then one deployment with an empty asset
     * manifest and the standalone ESM as _worker.js (the bundle carries its
     * UI, so there are no static assets to upload), then poll the stage.
     * Deviations, as on Workers: retry in place instead of upstream's
     * delete-on-error, a project this attempt did not create is never
     * touched, and the origin uses the subdomain the API returned.
     */
    private suspend fun installPages(
        token: String,
        accountId: String,
        attempt: Attempt,
        namespaceId: String,
        source: ByteArray,
        onProgress: (Progress) -> Unit
    ): String {
        onProgress(Progress(Step.WORKER, 53))
        val projectPath = "/accounts/$accountId/pages/projects/${attempt.script}"
        var project = cf(token, projectPath, allowMissing = true) as? JsonObject
        if (project != null && !attempt.projectAttempted) {
            throw InstallException(
                "A Pages project named ${attempt.script} already exists and was not created by this attempt; not touching it.", "pages-name-taken"
            )
        }
        if (project != null) {
            // Retry after a lost response: only reuse it if it is bound to
            // this attempt's KV, never on name alone.
            val bound = (((project["deployment_configs"] as? JsonObject)
                ?.get("production") as? JsonObject)
                ?.get("kv_namespaces") as? JsonObject)
                ?.get("KV") as? JsonObject
            if (bound?.string("namespace_id") != namespaceId) {
                throw InstallException(
                    "Pages project ${attempt.script} exists but is not bound to this attempt's KV; check it in the dashboard.", "pages-kv-mismatch"
                )
            }
        } else {
            val config = buildJsonObject {
                put("compatibility_date", COMPATIBILITY_DATE)
                put("kv_namespaces", buildJsonObject {
                    put("KV", buildJsonObject { put("namespace_id", namespaceId) })
                })
                put("env_vars", buildJsonObject {
                    put("SETUP_LOCKED", buildJsonObject {
                        put("type", "plain_text"); put("value", "true")
                    })
                })
            }
            attempt.projectAttempted = true
            project = cf(
                token, "/accounts/$accountId/pages/projects", method = "POST",
                body = jsonBody(buildJsonObject {
                    put("name", attempt.script)
                    put("production_branch", "main")
                    put("deployment_configs", buildJsonObject {
                        put("production", config); put("preview", config)
                    })
                })
            ) as? JsonObject
            if (project?.string("name") != attempt.script) {
                throw InstallException("Cloudflare did not confirm the Pages project name.", "pages-name-unconfirmed")
            }
        }
        val host = project?.string("subdomain")?.takeIf {
            Regex("^[a-z0-9-]+\\.pages\\.dev$").matches(it)
        } ?: "${attempt.script}.pages.dev"
        onProgress(Progress(Step.WORKER, 72, done = true))

        onProgress(Progress(Step.PUBLISH, 75))
        val form = MultipartBody.Builder().setType(MultipartBody.FORM)
            .addFormDataPart("manifest", "{}")
            .addFormDataPart("branch", "main")
            .addFormDataPart(
                "_worker.js", "_worker.js",
                source.toRequestBody("application/javascript+module".toMediaType())
            )
            .build()
        var deployment = cf(token, "$projectPath/deployments", method = "POST", body = form)
            as? JsonObject
        val deploymentId = deployment?.string("id")?.takeIf {
            Regex("^[a-zA-Z0-9-]{1,100}$").matches(it)
        } ?: throw InstallException("Cloudflare did not return a Pages deployment id.", "pages-deployment-id-missing")
        // A Pages deployment can sit in initialize/build well past the
        // upstream 10 x 1.5 s; the verify poll after this is the backstop.
        for (tryIndex in 0 until 30) {
            val stage = deployment?.get("latest_stage") as? JsonObject
            val status = stage?.string("status")
            if (status == "failure" || status == "canceled") {
                throw InstallException("Pages deployment failed; check the project log in the dashboard. Retry redeploys the same project.", "pages-deployment-failed")
            }
            if (stage?.string("name") == "deploy" && status == "success") break
            if (tryIndex == 29) break // still pending: the verify poll decides
            delay(3000)
            deployment = cf(token, "$projectPath/deployments/$deploymentId") as? JsonObject
        }
        onProgress(Progress(Step.PUBLISH, 87, done = true))
        return "https://$host"
    }

    private fun listNamespaces(token: String, accountId: String): List<Pair<String, String>> {
        val result = cf(token, "/accounts/$accountId/storage/kv/namespaces?per_page=1000") as? JsonArray
            ?: return emptyList()
        return result.mapNotNull {
            val obj = it as? JsonObject ?: return@mapNotNull null
            val id = obj.string("id") ?: return@mapNotNull null
            id to obj.string("title").orEmpty()
        }
    }

    private fun loadPinnedBundle(): ByteArray {
        val bytes = try {
            context.assets.open(BUNDLE_ASSET).use { it.readBytes() }
        } catch (e: IOException) {
            throw InstallException("This build does not contain the NightLine panel bundle ($BUNDLE_ASSET).", "bundle-missing")
        }
        if (bytes.size !in 1_000..8 * 1024 * 1024) {
            throw InstallException("Bundled panel file has an implausible size; not installing it.", "bundle-size")
        }
        val hash = MessageDigest.getInstance("SHA-256").digest(bytes)
            .joinToString("") { "%02x".format(it.toInt() and 0xff) }
        if (hash != BUNDLE_SHA256) {
            throw InstallException("Bundled panel file does not match its pinned SHA-256; not installing it.", "bundle-hash")
        }
        return bytes
    }

    // ------------------------------------------------------------ Cloudflare

    private fun jsonBody(obj: JsonObject): RequestBody =
        obj.toString().toRequestBody("application/json".toMediaType())

    /** Envelope call: returns result, null only for an allowed 404. */
    private fun cf(
        token: String,
        path: String,
        method: String = "GET",
        body: RequestBody? = null,
        allowMissing: Boolean = false
    ): JsonElement? {
        val (status, text) = execute(token, path, method, body)
        if (allowMissing && status == 404) return null
        val data = runCatching { Json.parseToJsonElement(text) as? JsonObject }.getOrNull()
        if (status !in 200..299 || (data?.get("success") as? JsonPrimitive)?.content != "true") {
            throw InstallException(cloudflareError(token, status, data), "cloudflare-http-$status")
        }
        return data?.get("result")
    }

    /** KV value read: Cloudflare returns the raw value, not the envelope. */
    private fun cfRaw(token: String, path: String): String? {
        val (status, text) = execute(token, path, "GET", null)
        if (status == 404) return null
        if (status !in 200..299) {
            val data = runCatching { Json.parseToJsonElement(text) as? JsonObject }.getOrNull()
            throw InstallException(cloudflareError(token, status, data), "cloudflare-http-$status")
        }
        return text
    }

    private fun execute(token: String, path: String, method: String, body: RequestBody?): Pair<Int, String> {
        val request = Request.Builder()
            .url(API + path)
            .header("Authorization", "Bearer $token")
            .header("Accept", "application/json")
            .method(method, body)
            .build()
        // Reads only may repeat: a lost write response may still have
        // created the resource, and the attempt-level retry is the
        // idempotent path for those. 429 always stops, it is never looped on.
        val tries = if (method == "GET") 3 else 1
        var last: IOException? = null
        for (tryIndex in 0 until tries) {
            if (tryIndex > 0) Thread.sleep(1_000L * tryIndex)
            try {
                val answer = http.newCall(request).execute()
                    .use { it.code to it.body?.string().orEmpty() }
                if (answer.first !in listOf(502, 503, 504) || tryIndex == tries - 1) return answer
            } catch (e: IOException) {
                last = e
            }
        }
        throw InstallException(
            "Could not reach the Cloudflare API (${last?.javaClass?.simpleName ?: "IOException"}). Retry reuses the same names.",
            "cloudflare-network"
        )
    }

    private fun cloudflareError(token: String, status: Int, data: JsonObject?): String {
        val hint = when (status) {
            401 -> "token rejected; create a fresh token from the template link"
            403 -> "not enough permission; check the template permissions and account resources"
            429 -> "Cloudflare rate/quota limit; wait, then retry"
            else -> "check permissions, quota and account state"
        }
        val detail = (data?.get("errors") as? JsonArray).orEmpty().take(2).joinToString(" · ") {
            val obj = it as? JsonObject
            "${(obj?.get("code") as? JsonPrimitive)?.content.orEmpty()} ${obj?.string("message").orEmpty()}".trim()
        }.replace(token, "[REDACTED]").take(220)
        return "Cloudflare HTTP $status — $hint" + if (detail.isNotBlank()) " ($detail)" else ""
    }

    private fun JsonObject.string(key: String): String? =
        (this[key] as? JsonPrimitive)?.takeIf { it.isString }?.content

    companion object {
        private const val API = "https://api.cloudflare.com/client/v4"

        // Pinned upstream panel. Move all four together, together.
        const val PANEL_VERSION = "2.6.3"
        const val UPSTREAM_COMMIT = "07b5cf84b20b956af79ea032a66b253c04d2d113"
        const val BUNDLE_SHA256 = "0b3705aa2b7c693ada92265bf31c0867e8f91c39d2a318f622951d33d52a493f"
        const val BUNDLE_ASSET = "nightline/worker-single-file.js"
        private const val COMPATIBILITY_DATE = "2026-04-01"

        // KV propagation is up to 60 s or more and a new workers.dev or
        // pages.dev name can take longer; three quick probes proved nothing.
        private const val VERIFY_WAIT_MS = 180_000L
        private const val RECHECK_WAIT_MS = 120_000L
        private const val VERIFY_INTERVAL_MS = 4_000L

        /** Exact template the user supplied; permissions must not grow. */
        const val TOKEN_TEMPLATE_URL =
            "https://dash.cloudflare.com/profile/api-tokens?permissionGroupKeys=%5B%7B%22key%22%3A%22account_analytics%22%2C%22type%22%3A%22read%22%7D%2C%7B%22key%22%3A%22account_settings%22%2C%22type%22%3A%22read%22%7D%2C%7B%22key%22%3A%22workers_scripts%22%2C%22type%22%3A%22edit%22%7D%2C%7B%22key%22%3A%22workers_kv_storage%22%2C%22type%22%3A%22edit%22%7D%5D&accountId=*&name=NIGHTLINE%20Free%20Installer"

        /** Upstream PAGES_TOKEN_TEMPLATE: page edit instead of workers_scripts, nothing else. */
        const val PAGES_TOKEN_TEMPLATE_URL =
            "https://dash.cloudflare.com/profile/api-tokens?permissionGroupKeys=%5B%7B%22key%22%3A%22account_analytics%22%2C%22type%22%3A%22read%22%7D%2C%7B%22key%22%3A%22account_settings%22%2C%22type%22%3A%22read%22%7D%2C%7B%22key%22%3A%22page%22%2C%22type%22%3A%22edit%22%7D%2C%7B%22key%22%3A%22workers_kv_storage%22%2C%22type%22%3A%22edit%22%7D%5D&accountId=*&name=NIGHTLINE%20Free%20Pages%20Installer"

        private val random = SecureRandom()
        internal fun randomHex(bytes: Int): String =
            ByteArray(bytes).also { random.nextBytes(it) }
                .joinToString("") { "%02x".format(it.toInt() and 0xff) }
    }
}
