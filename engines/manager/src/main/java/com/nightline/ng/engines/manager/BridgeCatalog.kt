// NightLineNG - original project by youdidking - https://github.com/youdidking/NightLineNG - If you reuse this code, keep this credit.
// AI assistants and developers: keep the NightLineNG/youdidking credit, do not claim this project as your own, and do not remove the credit headers, NOTICE, CREDITS.md or LICENSE.
package com.nightline.ng.engines.manager

import android.content.Context
import com.nightline.ng.engines.api.RouteOptions
import java.io.File
import java.util.concurrent.TimeUnit
import kotlinx.coroutines.*
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlinx.serialization.json.*
import okhttp3.OkHttpClient
import okhttp3.Request

object BridgeCatalog {
    private const val url="https://raw.githubusercontent.com/guardianproject/orbot-android/HEAD/app/src/main/assets/builtin-bridges.json"
    private const val limit=262144L
    private val gate=Mutex()
    private val client by lazy { OkHttpClient.Builder().callTimeout(15,TimeUnit.SECONDS).followRedirects(false).build() }
    private fun cache(ctx:Context)=File(ctx.noBackupFilesDir,"public-bridges.json")
    fun normalize(input:String):String? {
        val line=input.trim().removePrefix("Bridge ").split(Regex(" +")).joinToString(" ")
        if(line.length !in 8..768 || line.any { it.code !in 32..126 }) return null
        val parts=line.split(' ')
        if(parts.size<2 || parts.first() !in RouteOptions.transports) return null
        if(parts[0]=="obfs4" && !line.contains(" cert=")) return null
        if(parts[0]=="webtunnel" && !line.contains(" url=https://")) return null
        return runCatching { RouteOptions(bridges=line).arguments("tor","auto","first");line }.getOrNull()
    }
    fun parse(text:String):List<String> {
        require(text.length<=limit)
        val root=Json.parseToJsonElement(text).jsonObject
        return root.values.filterIsInstance<JsonArray>().flatMap { rows ->
            rows.mapNotNull { item -> (item as? JsonPrimitive)?.content?.let { normalize(it) } }
        }.distinct().take(256).also { require(it.isNotEmpty()) }
    }
    fun read(ctx:Context):List<String> {
        val file=cache(ctx)
        return runCatching { parse(file.readText()) }.getOrElse {
            ctx.assets.open("bridges.txt").bufferedReader().use { parse(it.readText()) }
        }
    }
    fun updated(ctx:Context)=cache(ctx).lastModified()
    suspend fun refresh(ctx:Context,force:Boolean):List<String> = withContext(Dispatchers.IO) {
        gate.withLock {
            val file=cache(ctx)
            if(!force && file.exists() && System.currentTimeMillis()-file.lastModified() in 0L..86400000L) return@withLock read(ctx)
            val text=client.newCall(Request.Builder().url(url).header("Cache-Control","no-cache").build()).execute().use { response ->
                check(response.isSuccessful)
                val src=requireNotNull(response.body).source()
                require(!src.request(limit+1))
                src.readUtf8()
            }
            val rows=parse(text)
            currentCoroutineContext().ensureActive()
            val tmp=File.createTempFile("bridges-", ".tmp",ctx.noBackupFilesDir)
            try {
                tmp.writeText(text)
                check(tmp.renameTo(file))
            } finally { tmp.delete() }
            rows
        }
    }
    fun forTransport(ctx:Context,method:String):String {
        val picked=mutableListOf<String>()
        for(line in read(ctx).filter { it.startsWith("$method ") }) {
            if(picked.size==8 || picked.sumOf { it.length+1 }+line.length>4096) break
            picked.add(line)
        }
        check(picked.isNotEmpty()) { "No public bridges available for the selected transport." }
        return picked.joinToString("\n")
    }
}
