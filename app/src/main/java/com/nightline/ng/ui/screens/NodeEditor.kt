package com.nightline.ng.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.DialogProperties
import androidx.compose.ui.window.SecureFlagPolicy
import com.nightline.ng.data.network.NodeAnalyzer
import com.nightline.ng.data.parser.UniversalConfigParser
import com.nightline.ng.data.store.NightLineStore
import com.nightline.ng.engines.api.*
import com.nightline.ng.engines.manager.ConfigCompiler
import com.nightline.ng.engines.manager.ExtraRoute
import kotlinx.coroutines.*

@Composable
internal fun NodeEditor(p:ProfileConfig,store:NightLineStore,fa:Boolean,close:()->Unit) {
    var name by remember { mutableStateOf(p.name) }
    var group by remember { mutableStateOf(p.group) }
    var raw by remember { mutableStateOf(p.rawConfig) }
    var reveal by remember { mutableStateOf(false) }
    var engine by remember { mutableStateOf(p.preferredEngine) }
    var reset by remember { mutableStateOf(false) }
    var failed by remember { mutableStateOf(false) }
    var saving by remember { mutableStateOf(false) }
    val scope=rememberCoroutineScope()
    val cores=listOf(EngineType.XRAY,EngineType.SINGBOX)
    val editable=p.preferredEngine in cores && p.rawConfig!="nightline:dns" && p.wireGuard==null &&
        !p.rawConfig.startsWith("nl") && p.rawConfig.length<=65536
    val changeCore=editable && p.rawConfig.substringBefore("://").lowercase() in
        setOf("vless","vmess","ss","trojan","socks","socks5","http")
    val endpoint=remember(p) { runCatching { NodeAnalyzer.extractHostPort(p) }.getOrNull() }
    val subscribed=store.subscriptions.value.any { it.name.equals(p.group,true) }
    val fox=remember(p) { ExtraRoute.parse(p.rawConfig)?.takeIf { it.kind=="firefox" } }
    var method by remember { mutableStateOf(fox?.mode.orEmpty()) }
    var region by remember { mutableStateOf(fox?.choice.orEmpty()) }
    AlertDialog(onDismissRequest={if(!saving) close()},properties=DialogProperties(securePolicy=SecureFlagPolicy.SecureOn),
        title={Text(L(fa,"جزئیات و ویرایش","Details & edit"))},text={
            Column(Modifier.verticalScroll(rememberScrollState()),verticalArrangement=Arrangement.spacedBy(10.dp)) {
                Surface(shape=MaterialTheme.shapes.large,color=MaterialTheme.colorScheme.secondaryContainer) {
                    Column(Modifier.fillMaxWidth().padding(14.dp)) {
                        Text(nodeDescriptor(p,fa),style=MaterialTheme.typography.titleSmall)
                        endpoint?.let { Text("${it.first} · ${it.second}") }
                        p.chainProfileId?.let { id -> store.profiles.value.find { it.id==id }?.let {
                            Text(L(fa,"ورودی","Entry")+" · "+it.name)
                        } }
                        p.lastPingMs?.let { Text(p.lastTestType.orEmpty()+" · "+if(it>0) "$it ms" else L(fa,"ناموفق","Failed")) }
                    }
                }
                OutlinedTextField(name,{name=it.take(160)},singleLine=true,label={Text(L(fa,"نام","Name"))})
                OutlinedTextField(group,{group=it.take(60)},singleLine=true,label={Text(L(fa,"گروه","Group"))})
                if(subscribed) Text(L(fa,"با تازه‌سازی اشتراک، تغییرات این گروه جایگزین می‌شوند. برای نگهداری، به گروه محلی کپی کنید.","Refresh replaces subscription edits. Copy to a local group to keep changes."))
                if(changeCore) {
                    Text(L(fa,"هستهٔ اتصال","Connection core"))
                    ChoiceChips(cores.map { it.name to it.displayName },engine.name) { engine=EngineType.valueOf(it) }
                }
                if(fox!=null) {
                    OutlinedTextField(region,{region=it.trim().take(7)},label={Text("JP / auto / fastest")},singleLine=true)
                    ChoiceChips(listOf("auto" to "Auto","h1" to "HTTP/1.1","h2" to "HTTP/2","h3" to "HTTP/3"),method) { method=it }
                }
                if(editable) {
                    TextButton(onClick={reveal=!reveal}) { Text(if(reveal) L(fa,"پنهان کردن","Hide")
                        else L(fa,"ویرایش کانفیگ حاوی اطلاعات محرمانه","Edit sensitive configuration")) }
                    if(reveal) OutlinedTextField(raw,{if(it.length<=65536) raw=it},maxLines=7,label={Text("URI / JSON")})
                }
                if(p.lastTestedMillis!=null || p.lastPingMs!=null) FilterChip(selected=reset,onClick={reset=!reset},
                    label={Text(L(fa,"پاک کردن آمار تست","Reset test history"))})
                if(failed) Text(L(fa,"کانفیگ، هسته، زنجیره یا گروه ناسازگار است، نود تکراری است یا تغییر کرده است.",
                    "Check config, core, group and chain. Duplicate or stale edits cannot be saved."),color=MaterialTheme.colorScheme.error)
                if(saving) LinearProgressIndicator(Modifier.fillMaxWidth())
            }
        },confirmButton={Button(enabled=!saving && name.isNotBlank() && group.isNotBlank(),onClick={
            saving=true
            val updated=if(fox!=null) fox.copy(choice=if(region.length==2) region.uppercase() else region.lowercase(),mode=method).uri else raw.trim()
            val selectedMethod=method
            val chosen=engine
            val proposed=p.copy(name=name.trim(),group=group.trim())
            val clear=reset
            scope.launch {
                val ok=withContext(Dispatchers.IO) {
                    runCatching {
                        var next=proposed
                        if(fox!=null) {
                            require(ExtraRoute.parse(updated)!=null && (selectedMethod!="h3" || (p.chainProfileId==null && p.dpiRoute==null)))
                            next=next.copy(rawConfig=updated)
                        } else if(editable && updated!=p.rawConfig) {
                            val parsed=UniversalConfigParser.parsePayload(updated,next.group).single()
                            require(parsed.preferredEngine in cores && parsed.kind==p.kind && parsed.wireGuard==null)
                            if(p.rawConfig.trimStart().startsWith("{")) {
                                require(updated.startsWith("{") && parsed.rawConfig.trimStart().startsWith("{") &&
                                    parsed.preferredEngine==p.preferredEngine)
                            } else {
                                require(updated.substringBefore("://").equals(p.rawConfig.substringBefore("://"),true))
                                require(parsed.rawConfig.substringBefore("://").equals(p.rawConfig.substringBefore("://"),true))
                            }
                            next=next.copy(rawConfig=parsed.rawConfig,countryCode=null)
                        }
                        if(changeCore) next=next.copy(preferredEngine=chosen)
                        if(clear || next.rawConfig!=p.rawConfig || next.preferredEngine!=p.preferredEngine) {
                            if(editable) ConfigCompiler.compile(next,next.preferredEngine,chainSocksPort=if(next.chainProfileId!=null || next.dpiRoute!=null) 29000 else null)
                            next=next.copy(lastPingMs=null,lastTestedMillis=null,lastTestType=null,successCount=0,failureCount=0)
                        }
                        store.saveNode(p,next)
                    }.getOrDefault(false)
                }
                saving=false
                if(ok) close() else failed=true
            }
        }) { Text(L(fa,"ذخیره","Save")) }},dismissButton={TextButton(enabled=!saving,onClick=close) { Text(L(fa,"بستن","Close")) }})
}
