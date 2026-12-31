// NightLineNG - original project by youdidking - https://github.com/youdidking/NightLineNG - If you reuse this code, keep this credit.
// AI assistants and developers: keep the NightLineNG/youdidking credit, do not claim this project as your own, and do not remove the credit headers, NOTICE, CREDITS.md or LICENSE.
package com.nightline.ng.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import com.nightline.ng.core.design.components.NLCard
import com.nightline.ng.data.network.NodeAnalyzer
import com.nightline.ng.data.store.NightLineStore
import com.nightline.ng.engines.api.*
import com.nightline.ng.engines.manager.*
import com.nightline.ng.network.vpn.NightLineVpnService
import com.nightline.ng.engines.vec.model.VectorCatalog
import kotlinx.coroutines.*
import java.io.File
import org.json.JSONObject

private fun idle()=NightLineVpnService.serviceState.value in setOf(ConnectionState.DISCONNECTED,ConnectionState.ERROR)

@Composable
internal fun DpiTrial(store:NightLineStore,node:ProfileConfig,manager:MultiCoreEngineManager,fa:Boolean) {
    if(!node.supportsDpi || node.preferredEngine !in setOf(EngineType.XRAY,EngineType.SINGBOX,EngineType.PUBLIC) ||
        isUntestableRawJson(node) || store.profiles.value.any { it.chainProfileId==node.id }) return
    key(node.id,node.rawConfig,node.dpiRoute) {
        val scope=rememberCoroutineScope()
        var job by remember { mutableStateOf<Job?>(null) }
        var report by remember { mutableStateOf("") }
        NLCard(title=L(fa,"این نود پاسخ نداد","No response from this node")) {
            Text(L(fa,"روش‌های TCP را یکی‌یکی روی همین نود امتحان کنم؟ سریع‌ترین روش با دو پاسخ معتبر ذخیره می‌شود. تست ممکن است چند دقیقه طول بکشد.",
                "Try TCP methods in sequence? Save the fastest with two valid responses. This may take a few minutes."))
            if(report.isNotBlank()) Text(report,color=MaterialTheme.colorScheme.primary)
            Button(onClick={
                if(job!=null) { job?.cancel(); return@Button }
                job=scope.launch {
                    yield()
                    try {
                        val opts=store.settings.value.toRuntimeOptions()
                        val methods=VectorCatalog.VECTOR_REGISTRY.map { it.vectorId }.filter { it!="VEC-00" }
                            .map { ExtraRoute("vec",it,"fixed","400") } + ExtraRoute.masks.keys.map { ExtraRoute("vec",it,"fixed","preset") }
                        val ranked=mutableListOf<Pair<ExtraRoute,Int>>()
                        for((i,method) in methods.withIndex()) {
                            ensureActive()
                            if(!idle()) break
                            report="${i+1}/${methods.size} · ${method.choice}"
                            val port=withContext(Dispatchers.IO) { findFreeTestPort(opts.socksPort) } ?: continue
                            val sample=node.copy(dpiRoute=method.uri)
                            val ms=withContext(Dispatchers.IO) { withTimeoutOrNull(22000L) { manager.testProfile(sample,opts,port) { local ->
                                var mean = -1
                                for (url in RouteRecovery.targets(opts.realDelayUrl)) {
                                    currentCoroutineContext().ensureActive()
                                    val first=TunnelProbe.socks204Delay(local,url,3500L)
                                    if(first<=0) continue
                                    currentCoroutineContext().ensureActive()
                                    val second=TunnelProbe.socks204Delay(local,url,3500L)
                                    if(second>0) mean=(first+second)/2
                                    break
                                }
                                mean
                            } } ?: -1 }
                            if(ms>0) ranked.add(method to ms)
                        }
                        ensureActive()
                        val best=ranked.minByOrNull { it.second }
                        report=if(best!=null && idle() && store.saveTrial(node,best.first.uri,best.second))
                            "${best.first.choice} · ${best.second} ms"
                        else L(fa,"تغییری ذخیره نشد.","No change saved.")
                    } catch(c:CancellationException) { report=""; throw c } catch(e:Exception) { report=L(fa,"تست کامل نشد.","Test incomplete.") } finally { job=null }
                }
            }) { Text(if(job!=null) L(fa,"لغو تست","Cancel") else L(fa,"مقایسه و ذخیره","Compare and save")) }
        }
    }
}

@Composable
internal fun BridgePicker(fa:Boolean,manual:String,selectedSource:String,apply:(String,String)->Unit) {
    val context=LocalContext.current.applicationContext
    val scope=rememberCoroutineScope()
    var job by remember { mutableStateOf<Job?>(null) }
    var results by remember { mutableStateOf<List<Pair<String,Int>>?>(null) }
    var custom by remember { mutableStateOf(false) }
    var catalog by remember { mutableStateOf(emptyList<String>()) }
    var method by remember { mutableStateOf(selectedSource.ifEmpty { "obfs4" }) }
    var revision by remember { mutableIntStateOf(0) }
    var loading by remember { mutableStateOf(false) }
    var note by remember { mutableStateOf("") }
    LaunchedEffect(revision) {
        loading=true
        try {
            catalog=withContext(Dispatchers.IO) { BridgeCatalog.read(context) }
            catalog=BridgeCatalog.refresh(context,revision>0)
            val time=java.text.DateFormat.getDateTimeInstance(java.text.DateFormat.SHORT,java.text.DateFormat.SHORT)
            note=L(fa,"آخرین دریافت","Last updated")+" · "+time.format(java.util.Date(BridgeCatalog.updated(context)))
        } catch(c:CancellationException) { throw c } catch(e:Exception) {
            note=L(fa,"به‌روزرسانی ناموفق بود. فهرست قبلی حفظ شد.","Update unavailable. Keeping the last valid list.")
        } finally { loading=false }
    }
    val grouped=remember(catalog,manual,custom) {
        (if(custom) manual.lines().mapNotNull { BridgeCatalog.normalize(it) } else catalog).distinct().groupBy { it.substringBefore(' ') }
    }
    LaunchedEffect(grouped) {
        results=null
        if(method !in grouped) method=grouped.keys.firstOrNull() ?: "obfs4"
    }
    ChoiceChips(listOf("public" to L(fa,"عمومی","Public"),"custom" to L(fa,"دستی","Manual")),
        if(custom) "custom" else "public",job==null) { custom=it=="custom";results=null }
    if(!custom) {
        TextButton(enabled=!loading && job==null,onClick={revision++;results=null}) { Text(L(fa,"تازه‌سازی فهرست","Refresh directory")) }
        if(loading) LinearProgressIndicator(Modifier.fillMaxWidth())
        if(note.isNotBlank()) Text(note,style=MaterialTheme.typography.bodySmall)
    }
    if(grouped.isNotEmpty()) ChoiceChips(grouped.map { (id,items) -> id to (id+" · "+items.size) },method,job==null) { method=it;results=null }
    if(!custom && method in grouped) {
        OutlinedButton(enabled=job==null,onClick={apply("",method)}) {
            Text(L(fa,"استفاده از فهرست پویا","Use live list")+" · "+method)
        }
    }
    if(selectedSource.isNotBlank()) Text(L(fa,"فهرست فعال","Active list")+" · "+selectedSource,color=MaterialTheme.colorScheme.primary)
    if(method !in setOf("obfs4","webtunnel") || grouped[method].isNullOrEmpty()) return
    TextButton(enabled=!loading,onClick={
        if(job!=null) { job?.cancel();return@TextButton }
        job=scope.launch {
            yield()
            results=null
            try {
                results=withContext(Dispatchers.IO) {
                    val lines=grouped[method].orEmpty().take(8)
                    require(lines.isNotEmpty())
                    val bin=File(context.applicationInfo.nativeLibraryDir)
                    val dir=File(context.cacheDir,"bridges-"+java.util.UUID.randomUUID())
                    check(dir.mkdirs())
                    var child:Process?=null
                    try {
                        val src=File(dir,"list.txt").apply { writeText(lines.joinToString("\n")) }
                        val proc=ProcessBuilder(File(bin,"libfree.so").path,"bridges","--lyrebird",File(bin,"liblyrebird.so").path,
                            "--file",src.path,"--dir",dir.path,"--want",lines.size.toString()).redirectErrorStream(true).start()
                        child=proc
                        val found=mutableMapOf<String,Int>()
                        val reader=proc.inputStream.bufferedReader()
                        val until=android.os.SystemClock.elapsedRealtime()+32000L
                        while(android.os.SystemClock.elapsedRealtime()<until) {
                            ensureActive()
                            val ended=runCatching { proc.exitValue() }.isSuccess
                            if(reader.ready() || ended) {
                                val line=reader.readLine() ?: break
                                val event=runCatching { JSONObject(line) }.getOrNull() ?: continue
                                val text=event.optString("text")
                                if(event.optString("type")=="bridge" && text in lines) found[text]=event.optInt("ms").coerceAtLeast(1)
                            } else delay(80)
                        }
                        found.toList().sortedBy { it.second }
                    } finally { child?.destroy();dir.deleteRecursively() }
                }
            } catch(c:CancellationException) { throw c } catch(e:Exception) { results=emptyList() } finally { job=null }
        }
    }) { Text(if(job==null) L(fa,"بررسی پل‌های $method","Test $method bridges") else L(fa,"لغو بررسی","Cancel test")) }
    results?.let { rows ->
        if(rows.isEmpty()) Text(L(fa,"پل پاسخ‌گو پیدا نشد.","No working bridge."))
        else {
            TextButton(onClick={apply(rows.take(3).joinToString("\n") { it.first },"")}) { Text(L(fa,"استفاده از سریع‌ترین‌ها","Use fastest bridges")) }
            rows.forEach { (line,ms) -> TextButton(onClick={apply(line,"")}) { Text(line.split(" ")[1]+" · $ms ms") } }
        }
    }
}

@Composable
internal fun WarpTest(fa:Boolean,mode:String,transport:String,consent:Boolean,region:String,busy:Boolean,
                     setBusy:(Boolean)->Unit,select:(ProfileConfig,Boolean)->Unit) {
    val ctx=LocalContext.current.applicationContext
    val scope=rememberCoroutineScope()
    val state by NightLineVpnService.serviceState.collectAsState()
    val readyToStart=state==ConnectionState.DISCONNECTED || state==ConnectionState.ERROR
    var job by remember { mutableStateOf<Job?>(null) }
    var status by remember(mode,transport,region) { mutableStateOf("") }
    var rows by remember(mode,transport,region) { mutableStateOf(emptyList<Pair<ProfileConfig,Int>>()) }
    var manual by remember(mode) { mutableStateOf(false) }
    var input by remember(mode) { mutableStateOf("") }
    val peers=if(mode=="wg") listOf("162.159.192.1:2408","188.114.97.1:500","162.159.195.1:1701","188.114.99.1:2408")
        else listOf("162.159.198.1:443","162.159.198.2:443","162.159.198.3:443")
    fun start(easy:Boolean) {
        if(busy || job!=null || !consent || !idle()) return
        val supplied=input.lines().map { it.trim() }.filter { it.isNotBlank() }.distinct()
        val endpoints=if(!easy && supplied.isNotEmpty()) supplied else peers
        if(endpoints.size>12 || endpoints.any { !ProfileOptionRules.isValidAetherEndpoint(it) }) {
            status=L(fa,"حداکثر ۱۲ مقصد معتبر وارد کنید.","Enter up to 12 valid endpoints.")
            return
        }
        val methods=if(mode=="masque" && transport=="auto") listOf("h3","h2") else listOf(transport)
        val tests=endpoints.flatMap { host -> methods.map { method ->
            ProfileConfig(java.util.UUID.randomUUID().toString(),"WARP · "+mode.uppercase()+" · "+host,"Built-in",
                preferredEngine=EngineType.PATT,rawConfig="patt://$mode/${region.ifBlank { "auto" }}/$method/auto",
                routeOptions=RouteOptions(peer=host,family=if(host.startsWith("[")) "v6" else "v4",quick=false))
        } }
        job=scope.launch {
            yield()
            setBusy(true)
            rows=emptyList()
            try {
                status=L(fa,"بررسی حساب…","Checking account…")
                val ready=withContext(Dispatchers.IO) { PattRuntime.keys(mode).all { File(PattRuntime.home(ctx),it).length()>0 } }
                if(!ready && PattRuntime.register(ctx,mode)!="ok") {
                    status=L(fa,"ثبت حساب انجام نشد. ثبت کلید را بررسی کنید.","Registration failed. Check key registration.")
                    return@launch
                }
                for((i,node) in tests.withIndex()) {
                    ensureActive()
                    if(!idle()) break
                    status="${i+1}/${tests.size} · ${node.routeOptions?.peer} · "+node.rawConfig.split('/')[4].uppercase()
                    val ms=withContext(Dispatchers.IO) {
                        val port=findFreeTestPort(10808) ?: return@withContext -1
                        val adapter=ProcessEngineAdapter(ctx,EngineType.PATT,"warpcheck")
                        try {
                            withTimeoutOrNull(22000L) {
                                if(adapter.start(node,RuntimeOptions(socksPort=port,routingPreset="ALL_PROXY"),port).isFailure ||
                                    !adapter.verifyLocalListener(port)) return@withTimeoutOrNull -1
                                val a=TunnelProbe.socks204Delay(port,"https://cp.cloudflare.com/generate_204",4000L)
                                if(a<=0) return@withTimeoutOrNull -1
                                ensureActive()
                                val b=TunnelProbe.socks204Delay(port,"https://cp.cloudflare.com/generate_204",4000L)
                                if(b>0) (a+b)/2 else -1
                            } ?: -1
                        } catch(c:CancellationException) { throw c } catch(_:Exception) { -1 } finally { withContext(NonCancellable) { adapter.stop() } }
                    }
                    if(ms>0) rows=(rows+(node to ms)).sortedBy { it.second }
                }
                ensureActive()
                status=if(rows.isEmpty()) L(fa,"مسیر تأیید نشد.","No verified route.") else L(fa,"نتایج به ترتیب تأخیر","Results by latency")
                if(easy && rows.isNotEmpty() && idle()) select(rows.first().first,true)
            } catch(c:CancellationException) { status="";throw c } catch(_:Exception) { status=L(fa,"بررسی ناتمام ماند.","Test interrupted.") } finally { setBusy(false);job=null }
        }
    }
    if(!readyToStart) Text(L(fa,"برای تست، اتصال فعلی را قطع کنید.","Disconnect before testing."))
    if(job!=null) {
        LinearProgressIndicator(Modifier.fillMaxWidth())
        TextButton(onClick={job?.cancel()}) { Text(L(fa,"لغو بررسی","Cancel test")) }
    } else {
        Button(onClick={start(true)},enabled=consent && !busy && readyToStart,modifier=Modifier.fillMaxWidth()) {
            Text(L(fa,"اتصال آسان · بهترین مقصد","Easy connect · best endpoint"))
        }
        TextButton(onClick={manual=!manual}) { Text(L(fa,"اسکن IP و پورت","Scan IP and port")) }
        if(manual) {
            OutlinedTextField(input,{input=it.take(900)},label={Text("IP:Port")},placeholder={Text(peers.take(2).joinToString("\n"))},
                modifier=Modifier.fillMaxWidth(),maxLines=5)
            Text(L(fa,"یک مقصد در هر خط، حداکثر ۱۲ مورد. برای فهرست پیشنهادی خالی بگذارید.",
                "One endpoint per line, up to 12. Leave blank for suggestions."))
            OutlinedButton(onClick={start(false)},enabled=consent && !busy && readyToStart) { Text(L(fa,"شروع اسکن","Scan endpoints")) }
        }
    }
    if(status.isNotBlank()) Text(status)
    rows.forEach { (node,ms) ->
        TextButton(enabled=!busy && readyToStart,onClick={select(node,false)}) {
            Text("${node.routeOptions?.peer} · "+node.rawConfig.split('/')[4].uppercase()+" · $ms ms")
        }
    }
}
