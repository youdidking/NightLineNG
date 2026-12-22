package com.nightline.ng.ui.screens

import android.webkit.WebResourceRequest
import android.webkit.WebResourceResponse
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import androidx.compose.ui.window.SecureFlagPolicy
import com.alan.ripdpi.model.VectorCatalog
import com.nightline.ng.core.design.components.NLCard
import com.nightline.ng.data.store.NightLineStore
import com.nightline.ng.engines.api.*
import com.nightline.ng.engines.manager.ExtraRoute
import com.nightline.ng.engines.manager.FirefoxCore
import java.io.ByteArrayInputStream
import java.util.UUID
import kotlinx.coroutines.*

@Composable
internal fun ExtraSettings(store:NightLineStore,fa:Boolean,fox:Boolean) {
    val saved by store.profiles.collectAsState()
    val selected by store.selectedProfileId.collectAsState()
    val vectors=VectorCatalog.VECTOR_REGISTRY
    var choice by remember(fox) { mutableStateOf(if(fox) "auto" else vectors.first().vectorId) }
    var mode by remember(fox) { mutableStateOf(if(fox) "h2" else "fixed") }
    var param by remember(fox) { mutableStateOf(if(fox) "auto" else "400") }
    var mask by remember(fox) { mutableStateOf("off") }
    var jitter by remember(fox) { mutableStateOf("20") }
    var tls by remember(fox) { mutableStateOf("normal") }
    var pick by remember { mutableStateOf(false) }
    var credits by remember { mutableStateOf(false) }
    var accounts by remember { mutableStateOf(false) }
    var status by remember(choice,mode,param,mask,jitter,tls) { mutableStateOf("") }
    val uri=LocalUriHandler.current
    val route=when {
        fox -> ExtraRoute("firefox",choice,mode,param)
        mask!="off" -> ExtraRoute("vec",mask,"fixed","preset")
        else -> ExtraRoute("vec",choice,mode,if(jitter=="20" && tls=="normal") param else "${param}_${jitter}_$tls")
    }
    NLCard {
        if(fox) {
            Text(L(fa,"برای اتصال، با حساب Mozilla وارد شوید. وضعیت سهمیه و موقعیت‌های در دسترس را در پنل حساب ببینید.",
                "Sign in with a Mozilla account. Check your allowance and available locations in the account panel."))
            OutlinedButton(onClick={accounts=true}) { Text(L(fa,"ورود و مدیریت حساب‌ها","Sign in and manage accounts")) }
            Text(L(fa,"موقعیت","Location"))
            ChoiceChips(listOf("auto" to L(fa,"پیشنهادی","Recommended"),"fastest" to L(fa,"سریع‌ترین","Fastest")),choice) { choice=it }
            CountryMenu(fa,choice.takeIf { it.length==2 }.orEmpty()) { choice=it.ifEmpty { "auto" } }
            Text(L(fa,"پروتکل انتقال","Transport"))
            ChoiceChips(listOf("h2" to "HTTP/2","h3" to "HTTP/3","h1" to "HTTP/1.1"),mode) { mode=it }
            Text(L(fa,"نسخهٔ IP سرور","Upstream IP version"))
            ChoiceChips(listOf("auto" to "Auto","dual" to "Dual","ipv4" to "IPv4","ipv6" to "IPv6",
                "ipv6_first" to L(fa,"اول IPv6","Prefer IPv6")),param) { param=it }
            Text(L(fa,"برای استفاده از مسیر ورودی، پس از ذخیره از منوی نود «زنجیره» را بزنید.",
                "To add an entry proxy, save first and choose Chain in the node menu."))
        } else {
            Text(L(fa,"این روش ترافیک TCP را مستقیماً از اینترنت شما عبور می‌دهد و به‌تنهایی IP شما را مخفی نمی‌کند.",
                "This method uses your own TCP connection. By itself it does not hide your IP."))
            Text(L(fa,"روش پردازش TCP","TCP handling"))
            ChoiceChips(listOf("off" to "VEC / OOB","FM-TLS" to "FinalMask TLS","FM-STRICT" to "FinalMask Strict",
                "FM-TCP" to "FinalMask TCP"),mask) { mask=it }
            if(mask=="off") {
            val active=VectorCatalog.findVector(choice)
            OutlinedButton(onClick={pick=true}) { Text(active.vectorId+" · "+active.codeName) }
            Text(L(fa,"انتخاب روش","Method selection"))
            ChoiceChips(listOf("fixed" to L(fa,"فقط روش منتخب","Selected only"),"auto" to L(fa,"با جایگزین","Allow alternatives")),mode) { mode=it }
            Text(L(fa,"اندازهٔ گام (بایت)","Stride in bytes"))
            ChoiceChips(listOf("128","256","400","512","768").map { it to it },param) { param=it }
            Text(L(fa,"تغییر تصادفی گام (بایت)","Stride jitter in bytes"))
            ChoiceChips(listOf("0","10","20","40").map { it to it },jitter) { jitter=it }
            ChoiceChips(listOf("normal" to L(fa,"TLS عادی","Default TLS"),"single" to L(fa,"یک رکورد TLS","Single TLS record")),tls) { tls=it }
            }
            TextButton(onClick={credits=true}) { Text(L(fa,"سازنده و مجوز VEC","VEC credits and licence")) }
        }
        Button(onClick={
            val id=saved.find { it.rawConfig==route.uri }?.id ?: UUID.randomUUID().toString()
            if(saved.none { it.id==id }) store.addProfile(ProfileConfig(id,nextConfigName(saved,fa),"Built-in",
                preferredEngine=route.engine,rawConfig=route.uri))
            store.selectProfile(id)
            status=if(store.selectedProfileId.value==id) L(fa,"انتخاب شد. از خانه متصل شوید.","Selected. Connect from Home.")
                else L(fa,"ذخیره نشد","Save failed")
        }) { Text(L(fa,"ذخیره و انتخاب","Save and select")) }
        if(status.isNotEmpty()) Text(status)
    }
    saved.filter { it.preferredEngine==route.engine }.forEach { p ->
        TextButton(onClick={
            ExtraRoute.parse(p.rawConfig)?.let {
                mask=it.choice.takeIf { key -> key in ExtraRoute.masks } ?: "off"
                if(mask=="off") {
                    choice=it.choice
                    mode=it.mode
                    val parts=it.param.split('_')
                    param=if(fox) it.param else parts.first()
                    jitter=parts.getOrNull(1) ?: "20"
                    tls=parts.getOrNull(2) ?: "normal"
                }
             }
            store.selectProfile(p.id)
        }) { Text((if(selected==p.id) "✓ " else "")+p.label+" · "+nodeDescriptor(p,fa)+when { fox -> " · "+p.rawConfig.substringAfterLast('/'); p.rawConfig.endsWith("/preset") -> ""; else -> " · "+p.rawConfig.substringAfterLast('/').replace("_"," / ") }) }
    }
    if(pick) {
        var query by remember { mutableStateOf("") }
        AlertDialog(onDismissRequest={pick=false},confirmButton={TextButton(onClick={pick=false}) { Text(L(fa,"بستن","Close")) }},
            text={Column {
                OutlinedTextField(query,{query=it},singleLine=true,label={Text(L(fa,"نام یا شمارهٔ روش","Name or number"))})
                LazyColumn(Modifier.heightIn(max=380.dp)) {
                    items(vectors.filter { "${it.vectorId} ${it.family} ${it.codeName}".contains(query.trim(),true) },key={it.vectorId}) { v ->
                        TextButton(onClick={choice=v.vectorId;pick=false}) { Text(v.vectorId+" · "+v.codeName) }
                    }
                }
            }})
    }
    if(credits) AlertDialog(onDismissRequest={credits=false},title={Text("VEC · AGPL-3.0")},
        text={Column {
            Text("Alan-RIP-Dpi VEC Engine by DrAlanK")
            Text(L(fa,"نسخهٔ تطبیق‌یافته برای NightLineNG","Adapted for NightLineNG"))
            TextButton(onClick={runCatching { uri.openUri("https://github.com/DrAlanK/Alan-RIP-Dpi-Android") }}) { Text("DrAlanK (Alan-RIP-Dpi)") }
            TextButton(onClick={runCatching { uri.openUri("https://github.com/youdidking/NightLineNG") }}) { Text("NightLineNG · Source") }
        }},confirmButton={TextButton(onClick={credits=false}) { Text(L(fa,"بستن","Close")) }})
    if(accounts) FirefoxAccounts(fa) { accounts=false }
}

@Composable
private fun FirefoxAccounts(fa:Boolean,close:()->Unit) {
    val ctx=LocalContext.current.applicationContext
    var page by remember { mutableStateOf<String?>(null) }
    var failed by remember { mutableStateOf(false) }
    LaunchedEffect(Unit) {
        try { page=FirefoxCore.accountPage(ctx) }
        catch(e:CancellationException) { throw e } catch(e:Exception) { failed=true }
        finally { try { awaitCancellation() } finally { withContext(NonCancellable) { FirefoxCore.releasePage() } } }
    }
    Dialog(onDismissRequest=close,properties=DialogProperties(usePlatformDefaultWidth=false,securePolicy=SecureFlagPolicy.SecureOn)) {
        Surface(Modifier.fillMaxSize()) {
            Column(Modifier.safeDrawingPadding()) {
                TextButton(onClick=close) { Text(L(fa,"بازگشت به تنظیمات","Back to settings")) }
                val url=page
                if(failed) Text(L(fa,"پنل محلی باز نشد. وضعیت هسته را بررسی کنید.","Local panel unavailable. Check core status."))
                else if(url==null) LinearProgressIndicator(Modifier.fillMaxWidth())
                else AndroidView(modifier=Modifier.fillMaxWidth().weight(1f),factory={ context ->
                    val port=android.net.Uri.parse(url).port
                    WebView(context).apply {
                        settings.allowFileAccess=false
                        settings.allowContentAccess=false
                        settings.javaScriptEnabled=true
                        settings.cacheMode=android.webkit.WebSettings.LOAD_NO_CACHE
                        settings.setSupportMultipleWindows(false)
                        webViewClient=object:WebViewClient() {
                            private fun allowed(r:WebResourceRequest):Boolean {
                                val u=r.url
                                if(u.scheme!="http" || u.host!="127.0.0.1" || u.port!=port || u.userInfo!=null || !FirefoxCore.alive()) return false
                                val path=u.path ?: return false
                                if(r.isForMainFrame) return r.method=="GET" && path.startsWith("/app/")
                                if(r.method=="GET") return path.startsWith("/app/") || path.startsWith("/api/") || path.startsWith("/flags/")
                                return path=="/api/signin" || path.startsWith("/api/signin/") || path.startsWith("/api/accounts/") || path=="/api/locations/ping"
                            }
                            override fun shouldOverrideUrlLoading(view:WebView,request:WebResourceRequest)=!allowed(request)
                            override fun shouldInterceptRequest(view:WebView,request:WebResourceRequest):WebResourceResponse? =
                                if(allowed(request)) null else WebResourceResponse("text/plain","UTF-8",403,"Blocked",emptyMap(),ByteArrayInputStream(byteArrayOf()))
                        }
                        loadUrl(url)
                    }
                },onReset=null,onRelease={it.stopLoading();it.clearHistory();it.destroy()},update={})
            }
        }
    }
}
