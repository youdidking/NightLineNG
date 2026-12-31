// NightLineNG - original project by youdidking - https://github.com/youdidking/NightLineNG - If you reuse this code, keep this credit.
// AI assistants and developers: keep the NightLineNG/youdidking credit, do not claim this project as your own, and do not remove the credit headers, NOTICE, CREDITS.md or LICENSE.
package com.nightline.ng.ui.screens

import com.nightline.ng.engines.api.label
import com.nightline.ng.data.parser.portableLink
import com.nightline.ng.data.parser.warpLink
import com.nightline.ng.data.parser.warpWireGuard
import com.nightline.ng.engines.api.displayLabel
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.border
import androidx.compose.ui.draw.clip
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.PushPin
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.journeyapps.barcodescanner.ScanContract
import com.journeyapps.barcodescanner.ScanOptions
import com.nightline.ng.core.design.components.NLCard
import com.nightline.ng.core.design.components.PingChip
import com.nightline.ng.core.design.theme.LocalStatusColors
import com.nightline.ng.core.design.theme.MonoSmallStyle
import com.nightline.ng.core.design.theme.MonoStyle
import com.nightline.ng.core.design.theme.NL
import com.nightline.ng.data.model.AppSettings
import com.nightline.ng.data.network.NodeAnalyzer
import com.nightline.ng.data.parser.UniversalConfigParser
import com.nightline.ng.data.store.NightLineStore
import com.nightline.ng.engines.api.ProfileConfig
import com.nightline.ng.engines.manager.MultiCoreEngineManager
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.delay
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.NonCancellable
import kotlinx.coroutines.withTimeoutOrNull
import com.nightline.ng.network.vpn.NightLineVpnService
import com.nightline.ng.engines.api.ConnectionState
import com.nightline.ng.engines.api.EngineType
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import kotlinx.coroutines.withContext
import java.util.concurrent.atomic.AtomicBoolean

private const val REAL_BATCH_LIMIT = 12

/**
 * Nodes has one job: pick a node. The list is the page; adding is one menu,
 * tests and housekeeping are one menu, and everything about a single node is
 * in that node's own menu (the v2rayNG/NekoBox layout). Tapping a row selects
 * it. Country comes from the stored profile, filled in at import; there is no
 * country button. Editing and QR export are opt-in within a secure window.
 */
@Composable
@OptIn(androidx.compose.foundation.ExperimentalFoundationApi::class)
fun NodesScreen(
    store: NightLineStore,
    settings: AppSettings,
    profiles: List<ProfileConfig>,
    selectedProfileId: String?,
    engineManager: MultiCoreEngineManager,
    onStartTest:((ProfileConfig)->Unit)?=null
) {
    val isFa = settings.isPersian
    val clipboard = LocalClipboardManager.current
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    var query by androidx.compose.runtime.saveable.rememberSaveable { mutableStateOf("") }
    var group by androidx.compose.runtime.saveable.rememberSaveable { mutableStateOf<String?>(null) }
    var pinnedOnly by androidx.compose.runtime.saveable.rememberSaveable { mutableStateOf(false) }
    var failedOnly by androidx.compose.runtime.saveable.rememberSaveable { mutableStateOf(false) }
    var multi by remember { mutableStateOf(false) }
    var batch by remember { mutableStateOf(emptySet<String>()) }
    fun toggle(id:String) { batch=if(id in batch) batch-id else batch+id }
    var qrNode by remember { mutableStateOf<ProfileConfig?>(null) }
    qrNode?.let { node -> ShareNodeQr(node,isFa) { qrNode=null } }
    var shareRows by remember { mutableStateOf(emptyList<ProfileConfig>()) }
    var copyNote by remember { mutableStateOf("") }
    if(shareRows.isNotEmpty()) {
        val snapshot=shareRows
        val exporting=rememberCoroutineScope()
        var working by remember(snapshot) { mutableStateOf(false) }
        val rawJson=remember(snapshot) { snapshot.any { it.preferredEngine in setOf(EngineType.XRAY,EngineType.SINGBOX) &&
            (it.rawConfig.trimStart().startsWith("{") || it.rawConfig.startsWith("nlo://")) } }
        fun copyLinks(encoded:Boolean,send:Boolean=false) {
            if(working) return
            working=true
            exporting.launch {
                val links=withContext(Dispatchers.IO) {
                    snapshot.mapNotNull {
                        runCatching { if(it.warpWireGuard()) it.warpLink(context) else it.portableLink() }.getOrNull()
                    }.filter { it.isNotBlank() && (rawJson || !it.startsWith("{")) }.distinct()
                }
                if(links.isNotEmpty()) {
                    val text=withContext(Dispatchers.Default) { com.nightline.ng.data.parser.sharePayload(links) }
                    val value=if(encoded) com.nightline.ng.engines.api.NightLineBase64.encode(text.toByteArray()) else text
                    if(value.toByteArray().size>300000) {
                        copyNote=L(isFa,"خروجی بزرگ است. نودهای کمتری انتخاب کنید.","Select fewer nodes for this export.")
                        shareRows=emptyList()
                        return@launch
                    }
                    val result=runCatching {
                    if(send) {
                        val intent=android.content.Intent(android.content.Intent.ACTION_SEND).apply {
                            type="text/plain"
                            putExtra(android.content.Intent.EXTRA_TEXT,value)
                        }
                        context.startActivity(android.content.Intent.createChooser(intent,null))
                    } else {
                    val clip=android.content.ClipData.newPlainText("NightLineNG",value)
                    if(android.os.Build.VERSION.SDK_INT>=33) clip.description.extras=android.os.PersistableBundle().apply {
                        putBoolean(android.content.ClipDescription.EXTRA_IS_SENSITIVE,true)
                    }
                    requireNotNull(context.getSystemService(android.content.ClipboardManager::class.java)).setPrimaryClip(clip)
                    }
                    }
                    if(result.isFailure) {
                        copyNote=L(isFa,"انتقال انجام نشد.","Transfer failed.")
                        shareRows=emptyList()
                        return@launch
                    }
                }
                copyNote=if(links.isEmpty()) L(isFa,"لینک قابل انتقال یا کلید ثبت‌شده پیدا نشد.","No portable links or registered keys.")
                    else (if(send) L(isFa,"آمادهٔ ارسال","Ready to share") else L(isFa,"کپی شد","Copied"))+" · "+links.size+"/"+snapshot.size
                shareRows=emptyList()
            }
        }
        AlertDialog(onDismissRequest={shareRows=emptyList()},
            title={Text(L(isFa,"کپی اطلاعات اتصال","Copy connection details"))},
            text={Text(L(isFa,"خروجی شامل رمز یا کلید خصوصی است. Base64 رمزگذاری نیست. فقط مسیرهای قابل انتقال کپی می‌شوند. مقصد خودکار WARP با نشانی پیش‌فرض ارائه می‌شود.",
                "Includes passwords or private keys. Base64 is not encryption. Only portable profiles are copied. Automatic WARP uses the default endpoint."))},
            confirmButton={Column {
                TextButton(enabled=!working,onClick={copyLinks(false,true)}) { Text(L(isFa,"اشتراک‌گذاری","Share")) }
                if(snapshot.size==1) TextButton(enabled=!working,onClick={qrNode=snapshot.first();shareRows=emptyList()}) { Text("QR") }
                TextButton(enabled=!working,onClick={copyLinks(false)}) { Text(if(rawJson) "JSON" else L(isFa,"کپی لینک","Copy URI")) }
                if(!rawJson) TextButton(enabled=!working,onClick={copyLinks(true)}) { Text("Base64") }
            }},
            dismissButton={TextButton(onClick={shareRows=emptyList()}) { Text(L(isFa,"لغو","Cancel")) }})
    }
    var inspecting by remember { mutableStateOf<ProfileConfig?>(null) }
    inspecting?.let { node ->
        NodeEditor(node,store,isFa) { inspecting=null }
    }
    var copyIds by remember { mutableStateOf(emptySet<String>()) }
    var sortMode by androidx.compose.runtime.saveable.rememberSaveable { mutableStateOf("TEST") }
    var banner by remember { mutableStateOf<String?>(null) }
    var testJob by remember { mutableStateOf<kotlinx.coroutines.Job?>(null) }
    var busy by remember { mutableStateOf(false) }
    var showImport by remember { mutableStateOf(false) }
    var importInput by remember { mutableStateOf("") }
    var editId by remember { mutableStateOf<String?>(null) }
    var dpiId by remember { mutableStateOf<String?>(null) }
    dpiId?.let { id ->
        AlertDialog(onDismissRequest={dpiId=null},confirmButton={TextButton(onClick={dpiId=null}) { Text(L(isFa,"بستن","Close")) }},
            text={ androidx.compose.foundation.lazy.LazyColumn { item { ExtraSettings(store,isFa,false,id) { dpiId=null } } } })
    }
    var chainId by remember { mutableStateOf<String?>(null) }
    var deleteId by remember { mutableStateOf<String?>(null) }
    var confirmDuplicates by remember { mutableStateOf(false) }
    // QR/file text is untrusted: parsed and previewed by name/engine only,
    // imported solely on explicit confirmation, never auto-connected.
    var pendingImport by remember { mutableStateOf<String?>(null) }
    var showManual by remember { mutableStateOf(false) }
    var autoRunning by remember { mutableStateOf(false) }
    val autoCancel = remember { AtomicBoolean(false) }
    val qrLauncher = rememberLauncherForActivityResult(ScanContract()) { result ->
        val text = result.contents
        if (!text.isNullOrBlank()) pendingImport = text.take(1_000_000)
    }
    val fileLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.OpenDocument()
    ) { uri ->
        if (uri != null) {
            scope.launch {
                val text = withContext(Dispatchers.IO) {
                    runCatching {
                        context.contentResolver.openInputStream(uri)?.use { input ->
                            val out = java.io.ByteArrayOutputStream()
                            val buffer = ByteArray(16 * 1024)
                            var total = 0
                            while (true) {
                                val read = input.read(buffer)
                                if (read < 0) break
                                total += read
                                if (total > 1_000_000) return@runCatching null
                                out.write(buffer, 0, read)
                            }
                            String(out.toByteArray(), Charsets.UTF_8)
                        }
                    }.getOrNull()
                }
                if (text.isNullOrBlank()) {
                    banner = L(isFa, "فایل خوانده نشد.", "The file could not be read.")
                } else {
                    pendingImport = text
                }
            }
        }
    }

    if (showManual) {
        ManualProfileScreen(
            store = store,
            isFa = isFa,
            onBack = { showManual = false },
            onSaved = { message ->
                showManual = false
                banner = message
            }
        )
        return
    }

    androidx.activity.compose.BackHandler(enabled=multi || query.isNotBlank() || failedOnly || pinnedOnly || group!=null) {
        when {
            multi -> { multi=false; batch=emptySet() }
            query.isNotBlank() -> query=""
            failedOnly || pinnedOnly -> { failedOnly=false; pinnedOnly=false }
            else -> group=null
        }
    }
    fun groupKey(p:ProfileConfig) = if(p.group=="PattNG" && p.rawConfig.startsWith("patt://")) "Built-in" else p.group
    val counts = remember(profiles) { profiles.groupingBy { groupKey(it) }.eachCount() }
    val groups = remember(counts) { counts.keys.sorted() }
    val activeGroup = group?.takeIf { it in groups }
    val visible = remember(profiles, activeGroup, query, sortMode,pinnedOnly,failedOnly,isFa) {
        val q = query.trim().lowercase()
        val filtered = profiles.filter { profile ->
            (!pinnedOnly || profile.pinned) && (!failedOnly || profile.lastPingMs == -1) &&
                (activeGroup == null || groupKey(profile) == activeGroup) &&
                (q.isEmpty() || profile.name.lowercase().contains(q) ||
                    groupKey(profile).lowercase().contains(q) ||
                    nodeDescriptor(profile,isFa).lowercase().contains(q))
        }
        when (sortMode) {
            "MANUAL" -> filtered.toList()
            "NAME" -> filtered.sortedWith(
                compareByDescending<ProfileConfig> { it.pinned }.thenBy { it.name.lowercase() }
            )
            "GROUP" -> filtered.sortedWith(
                compareBy<ProfileConfig> { groupKey(it).lowercase() }.thenBy { it.name.lowercase() }
            )
            else -> NodeAnalyzer.sortByTestResults(filtered)
        }
    }

    val targetsInView=if(multi) visible.filter { it.id in batch } else visible
    if(copyIds.isNotEmpty()) {
        var label by remember { mutableStateOf("") }
        androidx.compose.material3.AlertDialog(onDismissRequest={copyIds=emptySet()},
            title={Text(L(isFa,"کپی در گروه","Copy to group")+" · "+copyIds.size)},
            text={OutlinedTextField(value=label,onValueChange={label=it.take(60)},singleLine=true,
                label={Text(L(isFa,"نام گروه محلی","Local group name"))})},
            confirmButton={androidx.compose.material3.TextButton(enabled=label.isNotBlank(),onClick={
                val count=store.copyToGroup(copyIds,label)
                copyIds=emptySet()
                banner=L(isFa,"تعداد کپی","Copied")+" · "+count
            }) { Text(L(isFa,"کپی","Copy")) }})
    }

    fun imported(count: Int) {
        banner = if (count > 0) L(isFa, "$count نود اضافه شد.", "Imported $count node(s).")
        else L(isFa, "کانفیگ معتبر تازه‌ای نبود.", "No new valid config.")
    }

    fun tcpTest(source:List<ProfileConfig> = targetsInView) {
        if(busy) return
        val targets=source.filter { !NodeAnalyzer.isUdpOnly(it) && it.chainProfileId==null && NodeAnalyzer.extractHostPort(it)!=null }
        if(targets.isEmpty()) { banner=L(isFa,"مقصد مناسب TCP نیست","No TCP endpoints"); return }
        busy = true
        banner = L(isFa, "پینگ TCP…", "TCP ping…")
        testJob=scope.launch {
            try {
                withContext(Dispatchers.IO) {

                    store.saveBatch(targets, NodeAnalyzer.measureTcpPings(targets, concurrency = testWorkers(context,Runtime.getRuntime().availableProcessors().coerceIn(2,8))), "TCP")
                }
                banner = L(isFa,"آزمون TCP پایان یافت","TCP test complete")+" · "+targets.size
            } catch (ex: Exception) {
                if (ex is kotlinx.coroutines.CancellationException) throw ex
                banner = L(isFa, "آزمون کامل نشد", "Test interrupted")
            } finally { busy = false }
        }
    }

    val liveNode by NightLineVpnService.runningProfile.collectAsStateWithLifecycle()
    val state by NightLineVpnService.serviceState.collectAsStateWithLifecycle()
    fun live(p:ProfileConfig)=NightLineVpnService.serviceState.value==ConnectionState.CONNECTED &&
        NightLineVpnService.runningProfile.value?.let { node -> node.id==p.id && node.preferredEngine==p.preferredEngine && node.rawConfig==p.rawConfig &&
            node.dpiRoute==p.dpiRoute && node.psiphonMode==p.psiphonMode && node.chainProfileId==p.chainProfileId && node.routeOptions==p.routeOptions && node.aether==p.aether && node.tor==p.tor }==true && p.preferredEngine!=EngineType.AMNEZIAWG && p.rawConfig!="nightline:dns"
    fun canStart(p:ProfileConfig)=onStartTest!=null && state in setOf(ConnectionState.DISCONNECTED,ConnectionState.ERROR) &&
        p.preferredEngine!=EngineType.AMNEZIAWG && p.rawConfig!="nightline:dns"
    fun testTunnel(p:ProfileConfig,start:Boolean) {
        if(busy || (start && !canStart(p))) return
        busy=true
        testJob=scope.launch {
            try {
                if(start) {
                    banner=L(isFa,"اتصال برای تست؛ بعد از تست متصل می‌مانید","Connecting for a test. The connection will stay on.")
                    onStartTest?.invoke(p)
                    val ready=withTimeoutOrNull(370_000L) {
                        var seen=false
                        val began=android.os.SystemClock.elapsedRealtime()
                        while(!live(p)) {
                            if(state==ConnectionState.CONNECTING || state==ConnectionState.VERIFYING_DATAPATH) seen=true
                            if(seen && state in setOf(ConnectionState.DISCONNECTED,ConnectionState.ERROR)) return@withTimeoutOrNull false
                            if(!seen && android.os.SystemClock.elapsedRealtime()-began>30000L) return@withTimeoutOrNull false
                            if(state==ConnectionState.CONNECTED && !live(p)) return@withTimeoutOrNull false
                            delay(200)
                        }
                        true
                    }
                    if(ready!=true) { banner=L(isFa,"اتصال برقرار نشد","Connection did not start");return@launch }
                }
                val since=NightLineVpnService.connectedSince.value
                val count=NightLineVpnService.recoveryCount.value
                val port=NightLineVpnService.runningPort.value
                if(port==null || !live(p)) { banner=null;return@launch }
                banner=L(isFa,"سنجش از تونل فعال","Testing active tunnel")
                val opts=store.settings.value.toRuntimeOptions()
                val ms=NodeAnalyzer.measureRealHttp204Delay(port,opts.realDelayUrl,opts.probeMs,opts.probeSamples)
                if(!live(p) || since!=NightLineVpnService.connectedSince.value || count!=NightLineVpnService.recoveryCount.value) {
                    banner=L(isFa,"مسیر عوض شد؛ نتیجه ذخیره نشد","Route changed. Result discarded.")
                    return@launch
                }
                withContext(Dispatchers.IO) { store.saveBatch(listOf(p),mapOf(p.id to ms),"HTTP") }
                banner=if(ms>0) "HTTP 204 · $ms ms" else L(isFa,"پاسخ ۲۰۴ دریافت نشد","No 204 response")
            } catch (e: kotlinx.coroutines.CancellationException) {
                throw e
            } catch (_: Exception) {
                banner=L(isFa,"آزمون مسیر کامل نشد","Tunnel test interrupted")
            } finally { busy=false }
        }
    }

    fun realTest(source:List<ProfileConfig> = targetsInView) {
        if(busy) return
        val queue = source.filter { !isUntestableRawJson(it) && it.chainProfileId == null && !live(it) && it.rawConfig!="nightline:dns" }
        val running=source.firstOrNull { live(it) }
        val managed=source.filter { p ->
            p.rawConfig!="nightline:dns" && !live(p) && p.preferredEngine in setOf(
                EngineType.PATT,EngineType.PUBLIC,EngineType.PSIPHON,EngineType.AETHER,
                EngineType.TOR,EngineType.FIREFOX,EngineType.VEC) && p.chainProfileId==null
        }
        val direct=source.filter { it.preferredEngine==EngineType.AMNEZIAWG }
        val countExtra=managed.size+direct.size
        if(countExtra==0 && queue.isEmpty() && running!=null) { testTunnel(running,false); return }
        if(queue.isEmpty() && countExtra==0 && source.size==1 && canStart(source.single())) {
            testTunnel(source.single(),true)
            return
        }
        if (queue.isEmpty() && countExtra==0) {
            banner = L(isFa, "برای تست از منوی نود، «اتصال و تست» را بزنید. تونل مستقیم و حالت فقط DNS تست HTTP ندارند.", "Use Connect & test in the node menu. Direct tunnels and DNS-only have no HTTP test.")
            return
        }
        busy = true
        banner = L(isFa, "تست واقعی ${queue.size} نود…", "Real delay, ${queue.size} node(s)…")
        testJob=scope.launch {
            try {
                var completed=0
                var passed=0
                var best:Int?=null
                if(running!=null) {
                    val port=NightLineVpnService.runningPort.value
                    val epoch=NightLineVpnService.connectedSince.value
                    val recovery=NightLineVpnService.recoveryCount.value
                    if(port!=null) {
                        val opts=store.settings.value.toRuntimeOptions()
                        val ms=NodeAnalyzer.measureRealHttp204Delay(port,opts.realDelayUrl,opts.probeMs,opts.probeSamples)
                        if(live(running) && epoch==NightLineVpnService.connectedSince.value && recovery==NightLineVpnService.recoveryCount.value) {
                            withContext(Dispatchers.IO) { store.saveBatch(listOf(running),mapOf(running.id to ms)) }
                            completed++
                            if(ms>0) { passed++;best=ms }
                        }
                    }
                }
                val total=queue.size+completed+countExtra
                fun available()=NightLineVpnService.serviceState.value in setOf(ConnectionState.DISCONNECTED,ConnectionState.ERROR)
                for(p in direct+managed) {
                    ensureActive()
                    if(!available()) break
                    val endpoint=p.preferredEngine==EngineType.AMNEZIAWG
                    val method=if(endpoint) "ICMP" else "HTTP"
                    banner="$method · ${completed+1}/$total · ${p.label}"
                    val opts=store.settings.value.toRuntimeOptions()
                    val ms=withContext(Dispatchers.IO) {
                        if(endpoint) return@withContext endpointEcho(p)
                        val port=findFreeTestPort(opts.socksPort) ?: return@withContext -1
                        val temp=MultiCoreEngineManager(context.applicationContext)
                        try {
                            withTimeoutOrNull(if(p.preferredEngine==EngineType.FIREFOX) 230000L else 105000L) {
                                val isolated=opts.copy(socksPort=port,chainProfileId="",routingPreset="ALL_PROXY",
                                    customBlock="",customDirect="",customProxy="")
                                if(!available() || temp.startSession(p,isolated,port,null).isFailure || !available()) -1
                                else NodeAnalyzer.measureRealHttp204Delay(port,opts.realDelayUrl,opts.probeMs,opts.probeSamples)
                            } ?: -1
                        } catch(c:kotlinx.coroutines.CancellationException) { throw c } catch(_:Exception) { -1 } finally { withContext(NonCancellable) { temp.stopSession() } }
                    }
                    ensureActive()
                    if(!available()) break
                    if(ms>0 || !endpoint) withContext(Dispatchers.IO) { store.saveBatch(listOf(p),mapOf(p.id to ms),method) }
                    completed++
                    if(ms>0) { passed++; if(!endpoint) best=minOf(best ?: ms,ms) }
                    banner=if(endpoint) {
                        if(ms>0) "ICMP · $ms ms" else L(isFa,"مقصد به ICMP پاسخ نداد.","Endpoint did not respond to ICMP.")
                    } else L(isFa,"پاسخ معتبر","Passed")+" · $passed/$completed"
                }
                if(countExtra>0 && !available()) banner=L(isFa,"برای تست مستقل مسیرهای دیگر، اتصال فعلی را قطع کنید.","Disconnect to test other managed routes.")

                for(targets in queue.chunked(REAL_BATCH_LIMIT)) {
                    banner="HTTP 204 · $completed / $total"
                    val current = store.settings.value
                    val base = withContext(Dispatchers.IO) {
                        findFreeTestPortBlock(targets.size, current.socksPort)
                    }
                    if (base == null) {
                        banner = L(isFa, "پورت آزاد برای تست پیدا نشد.", "No free test ports found.")
                        break
                    } else {
                        val options = current.toRuntimeOptions()
                        val results = engineManager.testProfiles(
                            profiles = targets,
                            options = options,
                            firstPort = base,
                            concurrency = testWorkers(context,current.probeWorkers.coerceIn(1,4)),
                            probe = { _, port ->
                                NodeAnalyzer.measureRealHttp204Delay(port, options.realDelayUrl,options.probeMs,options.probeSamples)
                            }
                        )
                        withContext(Dispatchers.IO) { store.saveBatch(targets, results) }
                        completed+=targets.size
                        val valid=results.values.filter { it>0 }
                        passed+=valid.size
                        best=listOfNotNull(best,valid.minOrNull()).minOrNull()
                        banner=L(isFa,"موفق","Passed")+" $passed / $completed"+
                            (best?.let { " · "+L(isFa,"بهترین","Best")+" $it ms" } ?: "")
                    }
                }
            } catch (ex: Exception) {
                if (ex is kotlinx.coroutines.CancellationException) throw ex
                banner = L(isFa, "آزمون مسیر کامل نشد", "Path check interrupted")
            } finally { busy = false }
        }
    }

    fun autoSelect() {
        if(busy) return
        if(targetsInView.none { !isUntestableRawJson(it) && it.chainProfileId==null && it.rawConfig!="nightline:dns" }) {
            realTest()
            return
        }
        autoCancel.set(false)
        busy = true
        autoRunning = true
        scope.launch {
            try {
                val outcome = runAutoSelect(
                    store = store,
                    engineManager = engineManager,
                    profiles = targetsInView.filter { it.rawConfig!="nightline:dns" },
                    shouldCancel = { autoCancel.get() },
                    onProgress = { done, total ->
                        banner = L(isFa, "تست واقعی $done از $total…", "Real delay $done of $total…")
                    }
                )
                banner = when {
                    outcome.cancelled -> L(isFa, "لغو شد.", "Cancelled.")
                    outcome.noPorts ->
                        L(isFa, "پورت آزاد برای تست پیدا نشد.", "No free test ports found.")
                    outcome.selectedName != null -> "${outcome.selectedName} · ${outcome.delayMs} ms"
                    outcome.tested == 0 -> L(isFa, "نود قابل تست نیست.", "No node can be tested.")
                    else -> L(isFa, "هیچ نودی جواب نداد.", "No node answered.")
                }
            } finally {
                busy = false
                autoRunning = false
            }
        }
    }

    Column(
        modifier = Modifier.fillMaxSize().padding(NL.pagePadding),
        verticalArrangement = Arrangement.spacedBy(NL.space12)
    ) {
        PageHeader(L(isFa, "نودها", "Nodes")) {
            IconMenu(
                icon = Icons.Rounded.Add,
                description = L(isFa, "افزودن نود", "Add node"),
                entries = listOf(
                    MenuEntry(L(isFa, "کلیپ‌بورد", "Clipboard")) {
                        val clip = clipboard.getText()?.text.orEmpty()
                        imported(if (clip.isBlank()) 0 else store.importRawText(clip))
                    },
                    MenuEntry("QR") {
                        qrLauncher.launch(
                            ScanOptions().setDesiredBarcodeFormats(ScanOptions.QR_CODE)
                                .setCaptureActivity(com.nightline.ng.PortraitScanner::class.java)
                                .setOrientationLocked(false).setBeepEnabled(false)
                                .setPrompt(L(isFa,"کد را داخل مربع نگه دارید","Center the QR code in the square"))
                        )
                    },
                    MenuEntry(L(isFa, "فایل", "File")) {
                        fileLauncher.launch(arrayOf("text/*", "application/json", "*/*"))
                    },
                    MenuEntry(L(isFa, "متن کانفیگ", "Config text")) { showImport = true },
                    null,
                    MenuEntry(L(isFa, "ساخت دستی", "By hand")) { showManual = true }
                )
            )
            OverflowMenu(
                description = L(isFa, "ابزار نودها", "Node tools"),
                entries = listOf(
                    MenuEntry(L(isFa,"انتخاب چندتایی","Multi-select"),checked=multi) { batch=emptySet(); multi=!multi },
                    MenuEntry(L(isFa,"فقط پین‌شده","Pinned only"),checked=pinnedOnly) { pinnedOnly=!pinnedOnly },
                    MenuEntry(L(isFa,"آخرین تست ناموفق","Last test failed"),checked=failedOnly) { failedOnly=!failedOnly },
                    MenuEntry(L(isFa,"کپی نتایج در گروه","Copy results to group"),enabled=targetsInView.isNotEmpty()) {
                        copyIds=targetsInView.map { it.id }.toSet()
                    },
                    MenuEntry("TCP", enabled = !busy && targetsInView.isNotEmpty()) { tcpTest() },
                    MenuEntry(
                        L(isFa, "پینگ و تست مسیرها", "Test route latency"),
                        enabled = !busy && targetsInView.isNotEmpty()
                    ) { realTest() },
                    MenuEntry(
                        L(isFa, "انتخاب خودکار", "Auto-select"),
                        enabled = !busy && targetsInView.isNotEmpty()
                    ) { autoSelect() },
                    null,
                    MenuEntry(L(isFa,"ترتیب دستی","Manual order"),checked=sortMode=="MANUAL") { sortMode="MANUAL" },
                    MenuEntry(
                        L(isFa, "مرتب‌سازی: تست", "Sort: test results"),
                        checked = sortMode == "TEST"
                    ) { sortMode = "TEST" },
                    MenuEntry(
                        L(isFa, "مرتب‌سازی: نام", "Sort: name"),
                        checked = sortMode == "NAME"
                    ) { sortMode = "NAME" },
                    MenuEntry(
                        L(isFa, "مرتب‌سازی: گروه", "Sort: group"),
                        checked = sortMode == "GROUP"
                    ) { sortMode = "GROUP" },
                    null,
                    MenuEntry(
                        L(isFa, "خروجی کانفیگ‌ها", "Export configs"),
                        enabled = targetsInView.isNotEmpty()
                    ) { shareRows=targetsInView },
                    MenuEntry(
                        L(isFa, "حذف تکراری‌ها", "Remove duplicates"),
                        enabled = profiles.isNotEmpty()
                    ) { confirmDuplicates = true }
                )
            )
        }

        SearchField(
            value = query,
            placeholder = L(isFa, "جست‌وجو", "Search"),
            clearDescription = L(isFa, "پاک کردن جست‌وجو", "Clear search"),
            onValueChange = { query = it }
        )

        if (groups.size > 1) {
            LazyRow(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(NL.space8)
            ) {
                item { FilterChip(
                    selected = activeGroup == null,
                    onClick = { group = null },
                    label = { Text(L(isFa, "همه", "All")+" · "+profiles.size) }
                ) }
                items(groups,key={it}) { name ->
                    FilterChip(
                        selected = activeGroup == name,
                        onClick = { group = name },
                        label = { Text((if(name=="Built-in") L(isFa,"داخلی","Built-in") else name.displayLabel())+" · "+counts[name], maxLines = 1, softWrap = false) }
                    )
                }
            }
        }

        if(pinnedOnly || failedOnly) TextButton(onClick={pinnedOnly=false;failedOnly=false}) {
            Text(L(isFa,"پاک کردن فیلتر","Clear filters")+" · "+visible.size)
        }
        if(multi && targetsInView.isNotEmpty()) Row {
            TextButton(onClick={shareRows=targetsInView}) { Text(L(isFa,"کپی لینک‌ها","Copy links")) }
            TextButton(onClick={
                val pin=targetsInView.any { !it.pinned }
                store.setPins(targetsInView.map { it.id }.toSet(),pin)
            }) { Text(if(targetsInView.any { !it.pinned }) L(isFa,"پین","Pin") else L(isFa,"برداشتن پین","Unpin")) }
        }
        if(multi) Row {
            TextButton(onClick={batch=visible.map { it.id }.toSet()}) { Text(L(isFa,"انتخاب همه","Select all")+" · "+targetsInView.size) }
            TextButton(onClick={multi=false; batch=emptySet()}) { Text(L(isFa,"پایان","Done")) }
        }
        if (busy) LinearProgressIndicator(modifier = Modifier.fillMaxWidth())
        if(copyNote.isNotEmpty()) SignalNote(copyNote) { copyNote="" }
        if(!busy && !autoRunning) banner?.let { SignalNote(it) { banner=null } }
        if (banner != null && (busy || autoRunning)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    banner!!,
                    style = MaterialTheme.typography.bodySmall,
                    modifier = Modifier.weight(1f)
                )
                if (autoRunning) {
                    TextButton(onClick = { autoCancel.set(true) }) {
                        Text(L(isFa, "لغو", "Cancel"))
                    }
                } else if(busy && testJob?.isActive==true) {
                    TextButton(onClick={testJob?.cancel();banner=null}) { Text(L(isFa,"لغو","Cancel")) }
                } else if (!busy) {
                    IconButton(onClick = { banner = null }) {
                        Icon(
                            Icons.Rounded.Close,
                            contentDescription = L(isFa, "بستن", "Close"),
                            modifier = Modifier.size(20.dp)
                        )
                    }
                }
            }
        }

        if (profiles.isEmpty()) {
            Column(
                modifier = Modifier.fillMaxWidth().padding(top = NL.space48),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(NL.space12)
            ) {
                Text(
                    L(isFa, "نودی نیست", "No nodes"),
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Button(
                    onClick = {
                        val clip = clipboard.getText()?.text.orEmpty()
                        if (clip.isBlank()) showImport = true else imported(store.importRawText(clip))
                    },
                    modifier = Modifier.heightIn(min = 52.dp)
                ) { Text(L(isFa, "افزودن کانفیگ", "Add a config")) }
            }
        } else if (visible.isEmpty()) {
            Text(
                L(isFa, "نودی نیست.", "No nodes."),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(top = NL.space24)
            )
        } else {
            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(NL.space8),
                modifier = Modifier.fillMaxSize()
            ) {
                items(visible, key = { it.id }) { profile ->
                    val selected = profile.id == selectedProfileId
                    val chainError = store.chainError(profile.id)
                    val shape = RoundedCornerShape(NL.cardRadius)
                    val marked = if (multi) profile.id in batch else selected
                    val outline = if (marked) Modifier.border(2.dp, MaterialTheme.colorScheme.primary, shape) else Modifier
                    NLCard(modifier = outline.clip(shape).combinedClickable(
                        onClick = { if(multi) toggle(profile.id) else if(!selected) store.selectProfile(profile.id) },
                        onLongClickLabel = L(isFa,"انتخاب چندتایی","Multi-select"),
                        onLongClick = { multi=true; toggle(profile.id) }
                    )) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            if(multi) androidx.compose.material3.Checkbox(profile.id in batch,{ toggle(profile.id) })

                            Column(modifier = Modifier.weight(1f).padding(end = NL.space8)) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Text(
                                        profile.label,
                                        style = MaterialTheme.typography.titleMedium,
                                        maxLines = 1,
                                        softWrap = false,
                                        overflow = TextOverflow.Ellipsis,
                                        modifier = Modifier.weight(1f, fill = false)
                                    )
                                    if (profile.pinned) {
                                        Icon(
                                            Icons.Rounded.PushPin,
                                            contentDescription = L(isFa, "پین", "Pinned"),
                                            tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                            modifier = Modifier.padding(start = 6.dp).size(16.dp)
                                        )
                                    }
                                }
                                Text(
                                    remember(profile,isFa) { nodeDescriptor(profile,isFa) },
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    maxLines = 1,
                                    softWrap = false,
                                    overflow = TextOverflow.Ellipsis
                                )
                                if (profile.chainProfileId != null) {
                                    Text(
                                        L(isFa, "زنجیره: ", "Chain: ") +
                                            (profiles.find { it.id == profile.chainProfileId }?.label
                                                ?: "--"),
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                                        maxLines = 1,
                                        softWrap = false,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                }
                            }
                            Column {
                                PingChip(ms = profile.lastPingMs)
                                profile.lastTestType?.let { Text(it,style=MaterialTheme.typography.labelSmall) }
                            }
                            if (selected && !multi) {
                                Icon(
                                    Icons.Rounded.CheckCircle,
                                    contentDescription = L(isFa, "انتخاب‌شده", "Selected"),
                                    tint = LocalStatusColors.current.success,
                                    modifier = Modifier.padding(start = 6.dp)
                                )
                            }
                            if(!multi) OverflowMenu(
                                description = profile.label,
                                entries = listOf(
                                    MenuEntry(L(isFa,"جزئیات و ویرایش","Details & edit")) { inspecting=profile },
                                    if(sortMode=="MANUAL") MenuEntry(L(isFa,"بالا بردن","Move up")) {
                                        visible.getOrNull(visible.indexOf(profile)-1)?.let { store.moveNode(profile.id,it.id) }
                                    } else null,
                                    if(sortMode=="MANUAL") MenuEntry(L(isFa,"پایین بردن","Move down")) {
                                        visible.getOrNull(visible.indexOf(profile)+1)?.let { store.moveNode(profile.id,it.id) }
                                    } else null,
                                    if(state==ConnectionState.CONNECTED && liveNode?.id==profile.id && live(profile)) MenuEntry(L(isFa,"پینگ تونل فعال","Test active tunnel"),enabled=!busy) { testTunnel(profile,false) }
                                    else if(profile.preferredEngine==EngineType.AMNEZIAWG)
                                        MenuEntry(L(isFa,"پینگ مقصد · ICMP","Endpoint ping · ICMP"),enabled=!busy && canProbeIdle(state)) { realTest(listOf(profile)) }
                                    else if(isUntestableRawJson(profile) && profile.chainProfileId==null && canStart(profile) &&
                                        profile.preferredEngine in setOf(EngineType.PATT,EngineType.PUBLIC,EngineType.PSIPHON,EngineType.AETHER,EngineType.TOR,EngineType.FIREFOX,EngineType.VEC))
                                        MenuEntry(L(isFa,"پینگ مسیر · HTTP 204","Route delay · HTTP 204"),enabled=!busy) { realTest(listOf(profile)) }
                                    else if(!isUntestableRawJson(profile) && profile.chainProfileId==null && profile.rawConfig!="nightline:dns")
                                        MenuEntry("HTTP 204",enabled=!busy) { realTest(listOf(profile)) }
                                    else if(canStart(profile)) MenuEntry(L(isFa,"اتصال و تست (اتصال حفظ می‌شود)","Connect & test (stay connected)"),enabled=!busy) { testTunnel(profile,true) }
                                    else MenuEntry(L(isFa,"تست HTTP در دسترس نیست","HTTP test unavailable"),enabled=false) {},
                                    if(!NodeAnalyzer.isUdpOnly(profile) && profile.chainProfileId==null && remember(profile) { NodeAnalyzer.extractHostPort(profile)!=null })
                                        MenuEntry("TCP",enabled=!busy) { tcpTest(listOf(profile)) } else null,
                                    if(profile.warpWireGuard() || profile.preferredEngine in setOf(EngineType.XRAY,EngineType.SINGBOX)) MenuEntry(L(isFa,"اشتراک‌گذاری","Share")) { shareRows=listOf(profile) } else null,
                                    MenuEntry(L(isFa,"کپی در گروه","Copy to group")) { copyIds=setOf(profile.id) },
                                    MenuEntry(
                                        if (profile.pinned) L(isFa, "برداشتن پین", "Unpin")
                                        else L(isFa, "پین", "Pin")
                                    ) { store.setPinned(profile.id, !profile.pinned) },
                                    MenuEntry(L(isFa, "تغییر نام", "Rename")) {
                                        editId = profile.id
                                    },
                                    if(profile.supportsDpi || profile.dpiRoute!=null) MenuEntry(L(isFa,"پردازش TCP · VEC","TCP processing · VEC")) { dpiId=profile.id } else null,
                                    if(profile.dpiRoute==null) MenuEntry(L(isFa, "زنجیره", "Chain")) { chainId = profile.id } else null,
                                    null,
                                    MenuEntry(L(isFa, "حذف", "Delete")) { deleteId = profile.id }
                                )
                            )
                        }
                        if (chainError != null) {
                            Text(
                                chainError,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.error
                            )
                        }
                    }
                }
            }
        }
    }

    if (showImport) {
        AlertDialog(
            onDismissRequest = { showImport = false },
            title = { Text(L(isFa, "افزودن کانفیگ", "Add a config")) },
            text = {
                OutlinedTextField(
                    value = importInput,
                    onValueChange = { importInput = it },
                    label = { Text("URI / Base64 / JSON / WireGuard") },
                    textStyle = MonoStyle,
                    minLines = 4,
                    maxLines = 8,
                    modifier = Modifier.fillMaxWidth()
                )
            },
            confirmButton = {
                TextButton(
                    enabled = importInput.isNotBlank(),
                    onClick = {
                        imported(store.importRawText(importInput))
                        importInput = ""
                        showImport = false
                    }
                ) { Text(L(isFa, "افزودن", "Add")) }
            },
            dismissButton = {
                TextButton(onClick = { showImport = false }) { Text(L(isFa, "لغو", "Cancel")) }
            }
        )
    }

    val pending = pendingImport
    if (pending != null) {
        var preview by remember(pending) { mutableStateOf<List<ProfileConfig>?>(null) }
        androidx.compose.runtime.LaunchedEffect(pending) {
            preview=withContext(Dispatchers.Default) { UniversalConfigParser.parsePayload(pending) }
        }
        val parsed=preview.orEmpty()
        AlertDialog(
            onDismissRequest = { pendingImport = null },
            title = { Text(L(isFa, "افزودن نود", "Add nodes")) },
            text = {
                Column(
                    modifier = Modifier.verticalScroll(rememberScrollState()),
                    verticalArrangement = Arrangement.spacedBy(NL.space4)
                ) {
                    if (preview==null) LinearProgressIndicator() else if (parsed.isEmpty()) {
                        Text(
                            L(isFa, "کانفیگ معتبری نیست.", "No valid config."),
                            style = MaterialTheme.typography.bodyMedium
                        )
                    } else {
                        Text(
                            L(isFa, "${parsed.size} نود", "${parsed.size} node(s)"),
                            style = MaterialTheme.typography.titleSmall
                        )
                        parsed.take(10).forEach { profile ->
                            Text(
                                "${profile.label} · ${nodeDescriptor(profile)}",
                                style = MonoSmallStyle,
                                maxLines = 1,
                                softWrap = false,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    }
                }
            },
            confirmButton = {
                TextButton(
                    enabled = parsed.isNotEmpty(),
                    onClick = {
                        scope.launch { imported(withContext(Dispatchers.IO) { store.importRawText(pending) }) }
                        pendingImport = null
                    }
                ) { Text(L(isFa, "افزودن", "Add")) }
            },
            dismissButton = {
                TextButton(onClick = { pendingImport = null }) { Text(L(isFa, "لغو", "Cancel")) }
            }
        )
    }

    if (confirmDuplicates) {
        AlertDialog(
            onDismissRequest = { confirmDuplicates = false },
            title = { Text(L(isFa, "حذف تکراری‌ها", "Remove duplicates")) },
            confirmButton = {
                TextButton(onClick = {
                    val removed = store.removeDuplicateProfiles()
                    banner = L(isFa, "$removed تکراری حذف شد.", "Removed $removed duplicate(s).")
                    confirmDuplicates = false
                }) { Text(L(isFa, "حذف", "Remove")) }
            },
            dismissButton = {
                TextButton(onClick = { confirmDuplicates = false }) {
                    Text(L(isFa, "لغو", "Cancel"))
                }
            }
        )
    }

    val editing = profiles.find { it.id == editId }
    if (editing != null) {
        var name by remember(editing.id) { mutableStateOf(editing.name) }
        AlertDialog(
            onDismissRequest = { editId = null },
            title = { Text(L(isFa, "تغییر نام", "Rename")) },
            text = {
                OutlinedTextField(
                    value = name,
                    onValueChange = { name = it },
                    label = { Text(L(isFa, "نام", "Name")) },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
            },
            confirmButton = {
                TextButton(
                    enabled = name.isNotBlank(),
                    onClick = {
                        store.updateProfile(editing.copy(name = name.trim()))
                        editId = null
                    }
                ) { Text(L(isFa, "ذخیره", "Save")) }
            },
            dismissButton = {
                TextButton(onClick = { editId = null }) { Text(L(isFa, "لغو", "Cancel")) }
            }
        )
    }

    val chaining = profiles.find { it.id == chainId }
    if (chaining != null) {
        AlertDialog(
            onDismissRequest = { chainId = null },
            title = { Text(L(isFa, "زنجیره", "Chain")) },
            text = {
                Column(
                    modifier = Modifier.verticalScroll(rememberScrollState()),
                    verticalArrangement = Arrangement.spacedBy(NL.space4)
                ) {
                    Text(
                        chaining.label,
                        style = MaterialTheme.typography.titleSmall,
                        maxLines = 1,
                        softWrap = false,
                        overflow = TextOverflow.Ellipsis
                    )
                    TextButton(
                        onClick = {
                            banner = store.setChainProfile(chaining.id, null)
                            chainId = null
                        },
                        modifier = Modifier.fillMaxWidth().heightIn(min = NL.touch)
                    ) { Text(L(isFa, "بدون زنجیره", "No chain")) }
                    profiles.filter { it.id != chaining.id }.forEach { hop ->
                        TextButton(
                            onClick = {
                                banner = store.setChainProfile(chaining.id, hop.id)
                                chainId = null
                            },
                            modifier = Modifier.fillMaxWidth().heightIn(min = NL.touch)
                        ) {
                            Text(
                                (if (chaining.chainProfileId == hop.id) L(isFa, "انتخاب‌شده · ", "Selected · ") else "") +
                                    "${hop.label} · ${nodeDescriptor(hop,isFa)}",
                                maxLines = 1,
                                softWrap = false,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    }
                }
            },
            confirmButton = {
                TextButton(onClick = { chainId = null }) { Text(L(isFa, "بستن", "Close")) }
            }
        )
    }

    val deleting = profiles.find { it.id == deleteId }
    if (deleting != null) {
        AlertDialog(
            onDismissRequest = { deleteId = null },
            title = { Text(L(isFa, "حذف نود", "Delete node")) },
            text = { Text(deleting.label, style = MaterialTheme.typography.bodyMedium) },
            confirmButton = {
                TextButton(onClick = {
                    store.deleteProfile(deleting.id)
                    deleteId = null
                }) { Text(L(isFa, "حذف", "Delete")) }
            },
            dismissButton = {
                TextButton(onClick = { deleteId = null }) { Text(L(isFa, "لغو", "Cancel")) }
            }
        )
    }
}

private fun canProbeIdle(state:ConnectionState)=state==ConnectionState.DISCONNECTED || state==ConnectionState.ERROR

// Direct TUN profiles expose no SOCKS listener. ICMP only describes the endpoint.
internal fun endpointEcho(profile:ProfileConfig):Int = runCatching {
    val host=profile.wireGuard?.endpoint?.substringBeforeLast(':')?.removeSurrounding("[","]") ?: return -1
    require(host.matches(Regex("[a-zA-Z0-9:][a-zA-Z0-9.:-]{0,252}")))
    val bin=if(':' in host) "/system/bin/ping6" else "/system/bin/ping"
    val task=ProcessBuilder(bin,"-n","-c","1","-w","4",host).redirectErrorStream(true).start()
    try {
        val response=task.inputStream.bufferedReader().use { it.readText() }
        val value=Regex("time[=<]([0-9.]+)").find(response)?.groupValues?.get(1)?.toDoubleOrNull() ?: return -1
        kotlin.math.ceil(value).toInt().coerceAtLeast(1)
    } finally { task.destroy() }
}.getOrDefault(-1)
