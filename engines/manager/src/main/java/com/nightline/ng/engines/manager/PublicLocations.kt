// NightLineNG - original project by youdidking - https://github.com/youdidking/NightLineNG - If you reuse this code, keep this credit.
// AI assistants and developers: keep the NightLineNG/youdidking credit, do not claim this project as your own, and do not remove the credit headers, NOTICE, CREDITS.md or LICENSE.
package com.nightline.ng.engines.manager

import android.content.Context
import com.nightline.ng.engines.api.PublicRoute
import java.io.File
import kotlinx.coroutines.*
import org.json.JSONObject
import kotlin.concurrent.thread

object PublicLocations {
    suspend fun load(context:Context,provider:String):List<Pair<String,String>> = withContext(Dispatchers.IO) {
        require(provider in setOf("vpngate","riseup","veepn"))
        val folder=File(context.noBackupFilesDir,"public-$provider").apply { mkdirs() }
        val bin=File(context.applicationInfo.nativeLibraryDir,"libfree.so")
        val pb=ProcessBuilder(bin.path,provider,"--locations","--dir",folder.path)
            .directory(folder).redirectErrorStream(true)
        pb.environment()["SSL_CERT_DIR"]="/apex/com.android.conscrypt/cacerts:/system/etc/security/cacerts"
        val proc=pb.start()
        val result=CompletableDeferred<List<Pair<String,String>>>()
        try {
            thread(isDaemon=true,name="Locations") {
                try {
                    proc.inputStream.bufferedReader().useLines { lines ->
                        for(line in lines) {
                            val event=runCatching { JSONObject(line) }.getOrNull() ?: continue
                            if(event.optString("type")!="locations") continue
                            val rows=event.getJSONArray("locations")
                            result.complete((0 until minOf(rows.length(),500)).mapNotNull { idx ->
                                val row=rows.getJSONObject(idx)
                                val code=row.getString("code")
                                if(PublicRoute.parse("public://$provider/$code/fast")==null) null
                                else code to row.optString("name").ifBlank { code }.take(80)
                            }.distinctBy { it.first })
                            break
                        }
                    }
                } catch(_:Exception) {
                    // Provider text can contain private information.
                } finally { result.complete(emptyList()) }
            }
            withTimeoutOrNull(20000L) { result.await() }.orEmpty()
        } finally {
            proc.destroy()
            runCatching { proc.inputStream.close() }
        }
    }
}
