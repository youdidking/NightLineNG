package com.nightline.ng

import android.content.Context
import android.content.Intent
import com.nightline.ng.data.store.NightLineStore
import com.nightline.ng.engines.api.ProfileConfig
import com.nightline.ng.network.vpn.NightLineVpnService
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.buildJsonObject
import kotlinx.serialization.json.put
import java.io.File
import java.util.UUID

/**
 * The one place a session intent is built, shared by Home and the Quick
 * Settings tile so the tile can never start a session Home would refuse:
 * the latest stored profile, the chain checked first (a broken chain is an
 * error, never dropped), full settings as RuntimeOptions, and the real
 * chain profile travelling with it.
 */
object SessionLauncher {

    private val json = Json { encodeDefaults = true }

    data class Prepared(val intent: Intent, val proxyOnly: Boolean)

    fun prepare(
        context: Context,
        store: NightLineStore,
        profile: ProfileConfig,
        forceFragment: Boolean = false
    ): Result<Prepared> = runCatching {
        prepareInternal(context, store, profile, forceFragment)
    }.getOrElse { err ->
        // Encoding a stored profile must be a refused session the caller
        // can show, never a crash in a click handler, tile or boot receiver.
        Result.failure(err)
    }

    private fun prepareInternal(
        context: Context,
        store: NightLineStore,
        profile: ProfileConfig,
        forceFragment: Boolean
    ): Result<Prepared> {
        val latest = store.profiles.value.find { it.id == profile.id } ?: profile
        store.chainError(latest.id)?.let { return Result.failure(IllegalStateException(it)) }
        val chainProfile = latest.chainProfileId?.let { hopId ->
            store.profiles.value.find { it.id == hopId }
        }
        if (latest.chainProfileId != null && chainProfile == null) {
            return Result.failure(IllegalStateException("The chain node no longer exists."))
        }
        var options = store.settings.value.toRuntimeOptions(latest.chainProfileId)
        if (forceFragment) options = options.copy(enableFragment = true)
        val profileJson = json.encodeToString(latest)
        val optionsJson = json.encodeToString(options)
        val chainJson = chainProfile?.let { json.encodeToString(it) }
        val intent = Intent(context, NightLineAppVpnService::class.java).apply {
            action = NightLineVpnService.ACTION_START
            // Binder caps a transaction near 1 MiB process-wide; a large raw
            // JSON profile in extras crashed the caller with
            // TransactionTooLargeException. Big requests go through an
            // app-private file the service reads once and deletes.
            if (profileJson.length + optionsJson.length + (chainJson?.length ?: 0) > 131_072) {
                val dir = File(context.filesDir, "session-requests").apply { mkdirs() }
                // A request nobody consumed (process death) must not pile up
                // profile secrets on disk.
                dir.listFiles()?.forEach { old ->
                    if (System.currentTimeMillis() - old.lastModified() > 3_600_000L) old.delete()
                }
                val file = File(dir, "request-${UUID.randomUUID()}.json")
                file.writeText(
                    buildJsonObject {
                        put("profile", profileJson)
                        put("options", optionsJson)
                        if (chainJson != null) put("chain", chainJson)
                    }.toString()
                )
                putExtra(NightLineVpnService.EXTRA_REQUEST_FILE, file.absolutePath)
            } else {
                putExtra(NightLineVpnService.EXTRA_PROFILE_JSON, profileJson)
                putExtra(NightLineVpnService.EXTRA_OPTIONS_JSON, optionsJson)
                if (chainJson != null) {
                    putExtra(NightLineVpnService.EXTRA_CHAIN_PROFILE_JSON, chainJson)
                }
            }
        }
        return Result.success(Prepared(intent, options.operatingMode == "PROXY_ONLY"))
    }
}
