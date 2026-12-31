// NightLineNG - original project by youdidking - https://github.com/youdidking/NightLineNG - If you reuse this code, keep this credit.
// AI assistants and developers: keep the NightLineNG/youdidking credit, do not claim this project as your own, and do not remove the credit headers, NOTICE, CREDITS.md or LICENSE.
package com.nightline.ng.ui.screens

import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Build
import com.nightline.ng.network.vpn.NightLineVpnService
import com.nightline.ng.engines.api.ConnectionState
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.core.content.FileProvider
import com.nightline.ng.BuildConfig
import com.nightline.ng.core.design.components.NLCard
import kotlinx.coroutines.*
import okhttp3.OkHttpClient
import okhttp3.Request
import org.json.JSONObject
import java.io.File
import java.security.MessageDigest
import java.util.concurrent.TimeUnit
import java.util.zip.ZipFile

private const val homeRepo="youdidking/NightLineNG"
private val upstream=mapOf("xray" to "XTLS/Xray-core","singbox" to "SagerNet/sing-box")
private val releaseClient by lazy {
    OkHttpClient.Builder().callTimeout(15,TimeUnit.SECONDS).followSslRedirects(false).build()
}
private data class Upgrade(val tag:String,val file:String,val hash:String,val manifest:Map<String,String>)
private fun readText(url:String):String {
    val request=Request.Builder().url(url).header("User-Agent","NightLineNG/"+BuildConfig.VERSION_NAME).build()
    return releaseClient.newCall(request).execute().use {
        check(it.isSuccessful)
        val src=requireNotNull(it.body).source()
        check(!src.request(524289))
        src.readUtf8()
    }
}
private fun versions(data:String):Map<String,String> {
    val doc=JSONObject(data)
    return upstream.mapValues { (id,repo) ->
        val item=doc.getJSONObject(id)
        check(item.getString("repo")==repo)
        item.getString("version").also { check(it.matches(Regex("v[0-9]+[.][0-9]+[.][0-9]+"))) }
    }
}
private fun stable(repo:String):String {
    val release=JSONObject(readText("https://api.github.com/repos/$repo/releases/latest"))
    check(!release.getBoolean("draft") && !release.getBoolean("prerelease"))
    return release.getString("tag_name").also { check(it.matches(Regex("v[0-9]+[.][0-9]+[.][0-9]+"))) }
}
internal fun compareVersion(a:String,b:String):Int {
    fun parts(s:String)=s.removePrefix("v").split('.').map { it.toInt() }
    val x=parts(a)
    val y=parts(b)
    require(x.size==3 && y.size==3)
    for(i in 0..2) if(x[i]!=y[i]) return x[i].compareTo(y[i])
    return 0
}
private fun compatible(local:Map<String,String>):Upgrade? {
    val tag=stable(homeRepo)
    if(compareVersion(tag,BuildConfig.VERSION_NAME)<=0) return null
    val root="https://github.com/$homeRepo/releases/download/$tag/"
    val info=JSONObject(readText("https://api.github.com/repos/$homeRepo/releases/tags/$tag"))
    val encoded=Regex("<!-- nl-cores=([A-Za-z0-9+/=]+) -->").find(info.optString("body"))?.groupValues?.get(1)
    val next=if(encoded==null) versions(readText(root+"cores.json")) else
        versions(String(android.util.Base64.decode(encoded,android.util.Base64.DEFAULT),Charsets.UTF_8))
    if(next.any { (id,v)->compareVersion(v,local.getValue(id))<0 } || next==local) return null
    val abi=if(android.os.Process.is64Bit()) "arm64-v8a" else "armeabi-v7a"
    val name="NightLineNG-$tag-$abi.apk"
    val hash=readText(root+"SHA256SUMS.txt").lineSequence().map { it.trim().split(Regex(" +")) }
        .single { it.size==2 && it[1].removePrefix("./")==name }.first()
    require(hash.matches(Regex("[a-f0-9]{64}")))
    return Upgrade(tag,name,hash,next)
}
@Suppress("DEPRECATION")
private suspend fun downloadUpdate(ctx:Context,update:Upgrade,progress:(Float)->Unit):File=withContext(Dispatchers.IO) {
    val dir=File(ctx.cacheDir,"updates").apply { mkdirs() }
    dir.listFiles()?.filter { it.lastModified()<System.currentTimeMillis()-86400000L }?.forEach { it.delete() }
    val tmp=File.createTempFile("update-", ".apk",dir)
    try {
        val digest=MessageDigest.getInstance("SHA-256")
        val request=Request.Builder().url("https://github.com/$homeRepo/releases/download/${update.tag}/${update.file}").build()
        releaseClient.newBuilder().callTimeout(12,TimeUnit.MINUTES).readTimeout(35,TimeUnit.SECONDS).build()
            .newCall(request).execute().use { response ->
                check(response.isSuccessful)
                val body=requireNotNull(response.body)
                val total=body.contentLength()
                val max=320L*1024*1024
                check(total<=max)
                val input=body.byteStream()
                val buf=ByteArray(65536)
                var n=0L
                var next=0L
                tmp.outputStream().use { output ->
                    while(true) {
                        ensureActive()
                        val size=input.read(buf)
                        if(size<0) break
                        n+=size
                        check(n<=max)
                        digest.update(buf,0,size)
                        output.write(buf,0,size)
                        if(total>0 && n>=next) {
                            withContext(Dispatchers.Main) { progress(n.toFloat()/total) }
                            next=n+524288
                        }
                    }
                }
            }
        check(digest.digest().joinToString("") { "%02x".format(it.toInt() and 255) }==update.hash)
        val pm=ctx.packageManager
        val current=pm.getPackageInfo(ctx.packageName,PackageManager.GET_SIGNATURES)
        val candidate=requireNotNull(pm.getPackageArchiveInfo(tmp.absolutePath,PackageManager.GET_SIGNATURES))
        check(candidate.packageName==current.packageName && candidate.versionCode>current.versionCode)
        check("v"+candidate.versionName==update.tag)
        val signing=requireNotNull(current.signatures).toSet()
        check(signing.isNotEmpty() && signing==requireNotNull(candidate.signatures).toSet())
        ZipFile(tmp).use { z ->
            val entry=requireNotNull(z.getEntry("assets/cores.json"))
            check(entry.size in 1L..4096L)
            check(z.getInputStream(entry).bufferedReader().use { versions(it.readText()) }==update.manifest)
        }
        ensureActive()
        val out=File(dir,update.file)
        check(tmp.renameTo(out))
        out
    } finally { tmp.delete() }
}

@Composable
internal fun CoreUpdates(fa:Boolean) {
    val ctx=LocalContext.current
    val scope=rememberCoroutineScope()
    val state by NightLineVpnService.serviceState.collectAsState()
    var local by remember { mutableStateOf(emptyMap<String,String>()) }
    var latest by remember { mutableStateOf(emptyMap<String,String>()) }
    var offer by remember { mutableStateOf<Upgrade?>(null) }
    var busy by remember { mutableStateOf(false) }
    var note by remember { mutableStateOf("") }
    var progress by remember { mutableStateOf(0f) }
    var apk by remember { mutableStateOf<File?>(null) }
    LaunchedEffect(ctx) {
        local=withContext(Dispatchers.IO) {
            runCatching { ctx.assets.open("cores.json").bufferedReader().use { versions(it.readText()) } }.getOrDefault(emptyMap())
        }
    }
    NLCard(title=L(fa,"به‌روزرسانی هسته‌ها","Core updates")) {
        upstream.keys.forEach { id ->
            Row(Modifier.fillMaxWidth().padding(vertical=6.dp),verticalAlignment=Alignment.CenterVertically) {
                RouteGlyph(if(id=="xray") SettingsPage.ROUTING else SettingsPage.CORE,Modifier.size(24.dp))
                Spacer(Modifier.width(12.dp))
                Column(Modifier.weight(1f)) {
                    Text(if(id=="xray") "Xray" else "sing-box",style=MaterialTheme.typography.titleSmall)
                    Text(L(fa,"نصب‌شده","Installed")+" · "+(local[id] ?: "—"),style=MaterialTheme.typography.bodySmall)
                }
                latest[id]?.let { Text(L(fa,"پایدار","Stable")+" · "+it,color=MaterialTheme.colorScheme.primary,style=MaterialTheme.typography.labelMedium) }
            }
        }
        Text(L(fa,"نسخهٔ پایدار از مخزن اصلی بررسی می‌شود. نصب هسته‌ها همراه به‌روزرسانی امضاشدهٔ برنامه است.",
            "Check upstream stable versions. Cores install with a signed app update."),style=MaterialTheme.typography.bodySmall)
        if(busy) {
            if(progress>0f) LinearProgressIndicator(progress={progress},modifier=Modifier.fillMaxWidth())
            else LinearProgressIndicator(Modifier.fillMaxWidth())
        }
        OutlinedButton(enabled=!busy,onClick={
            busy=true;progress=0f;note="";offer=null;apk=null
            scope.launch {
                try {
                    val checks=upstream.mapValues { (_,repo) -> async(Dispatchers.IO) { runCatching { stable(repo) }.getOrNull() } }
                    latest=checks.mapNotNull { (id,check)->check.await()?.let { id to it } }.toMap()
                    if(local.size==2) offer=withContext(Dispatchers.IO) { compatible(local) }
                    note=when {
                        latest.size<2 -> L(fa,"بررسی برخی نسخه‌ها ناموفق بود.","Some checks failed.")
                        local.isEmpty() -> L(fa,"اطلاعات ساخت در دسترس نیست.","Build metadata unavailable.")
                        offer!=null -> ""
                        latest.any { (id,v)->compareVersion(v,local.getValue(id))>0 } ->
                            L(fa,"نسخهٔ جدید منتشر شده، بستهٔ سازگار هنوز آماده نیست.","New upstream version. Compatible package pending.")
                        else -> L(fa,"هسته‌ها به‌روز هستند.","Cores are up to date.")
                    }
                } catch(c:CancellationException) { throw c } catch(_:Exception) {
                    note=L(fa,"بررسی بسته ناموفق بود.","Package check failed.")
                } finally { busy=false }
            }
        }) { Text(L(fa,"بررسی آخرین نسخه‌ها","Check stable releases")) }
        if(note.isNotEmpty()) Text(note,color=MaterialTheme.colorScheme.primary)
        offer?.let { upgrade ->
            Text("Xray ${upgrade.manifest["xray"]}  ·  sing-box ${upgrade.manifest["singbox"]}",style=MaterialTheme.typography.labelMedium)
            val idle=state==ConnectionState.DISCONNECTED || state==ConnectionState.ERROR
            if(apk!=null && !idle) Text(L(fa,"برای نصب ابتدا اتصال را قطع کنید.","Disconnect before installing."))
            Button(enabled=!busy && (apk==null || idle),onClick={
                val file=apk
                if(file==null) {
                    busy=true;note="";progress=0f
                    scope.launch {
                        try { apk=downloadUpdate(ctx,upgrade) { progress=it } }
                        catch(c:CancellationException) { throw c } catch(_:Exception) {
                            note=L(fa,"دریافت یا تأیید بسته ناموفق بود. نصب انجام نشد.","Download or verification failed. Nothing installed.")
                        } finally { busy=false }
                    }
                } else runCatching {
                    if(Build.VERSION.SDK_INT>=26 && !ctx.packageManager.canRequestPackageInstalls()) {
                        ctx.startActivity(Intent(android.provider.Settings.ACTION_MANAGE_UNKNOWN_APP_SOURCES,android.net.Uri.parse("package:"+ctx.packageName)))
                    } else {
                        val uri=FileProvider.getUriForFile(ctx,ctx.packageName+".updates",file)
                        ctx.startActivity(Intent(Intent.ACTION_VIEW).setDataAndType(uri,"application/vnd.android.package-archive")
                            .addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION))
                    }
                }.onFailure { note=L(fa,"نصب‌کننده در دسترس نیست.","Installer unavailable.") }
            }) { Text((if(apk==null) L(fa,"دریافت بسته","Download") else L(fa,"نصب","Install"))+" · "+upgrade.tag) }
        }
    }
}
