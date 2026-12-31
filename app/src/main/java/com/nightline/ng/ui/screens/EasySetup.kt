// NightLineNG - original project by youdidking - https://github.com/youdidking/NightLineNG - If you reuse this code, keep this credit.
// AI assistants and developers: keep the NightLineNG/youdidking credit, do not claim this project as your own, and do not remove the credit headers, NOTICE, CREDITS.md or LICENSE.
package com.nightline.ng.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.nightline.ng.data.store.NightLineStore
import com.nightline.ng.engines.api.*
import com.nightline.ng.engines.manager.MultiCoreEngineManager
import com.nightline.ng.engines.manager.TunnelProbe
import com.nightline.ng.network.vpn.NightLineVpnService
import kotlinx.coroutines.*

internal fun stableDelay(samples:List<Int>):Int? {
    if(samples.size!=3 || samples.any { it<=0 }) return null
    val sorted=samples.sorted()
    return sorted[1]+(sorted[2]-sorted[0])/2
}

@Composable
internal fun EasySetup(store:NightLineStore,nodes:List<ProfileConfig>,fa:Boolean,busy:(Boolean)->Unit) {
    val ctx=LocalContext.current.applicationContext
    val scope=rememberCoroutineScope()
    var job by remember { mutableStateOf<Job?>(null) }
    var report by remember { mutableStateOf("") }
    var done by remember { mutableIntStateOf(0) }
    var winner by remember { mutableStateOf<ProfileConfig?>(null) }
    val paths=remember(nodes) { nodes.filter {
        it.rawConfig!="nightline:dns" && it.preferredEngine !in setOf(EngineType.AMNEZIAWG,EngineType.VEC) &&
            !isUntestableRawJson(it) && !it.rawConfig.startsWith("public://opera/")
    }.sortedByDescending { it.pinned }.distinctBy { it.preferredEngine to nodeDescriptor(it,false) }.take(12) }
    if(paths.isEmpty()) return
    fun idle()=NightLineVpnService.serviceState.value in setOf(ConnectionState.DISCONNECTED,ConnectionState.ERROR)
    Surface(Modifier.fillMaxWidth(),shape=MaterialTheme.shapes.large,color=MaterialTheme.colorScheme.surfaceVariant) {
        Column(Modifier.padding(14.dp),verticalArrangement=Arrangement.spacedBy(6.dp)) {
            Text(L(fa,"تنظیم آسان","Easy setup"),style=MaterialTheme.typography.titleMedium)
            Text(L(fa,"آزمایش مسیرهای ذخیره‌شده با سه درخواست برای هر روش. ممکن است از حجم حساب استفاده شود.",
                "Tests saved routes with three requests per method. May use account data."),style=MaterialTheme.typography.bodySmall)
            if(job!=null) LinearProgressIndicator(progress={done.toFloat()/paths.size},modifier=Modifier.fillMaxWidth())
            if(report.isNotBlank()) Text(report,style=MaterialTheme.typography.labelLarge,color=MaterialTheme.colorScheme.primary)
            Row(horizontalArrangement=Arrangement.spacedBy(8.dp)) {
                FilledTonalButton(onClick={
                    if(job!=null) { job?.cancel();return@FilledTonalButton }
                    if(!idle()) return@FilledTonalButton
                    winner=null
                    done=0
                    busy(true)
                    job=scope.launch {
                        try {
                            yield()
                            val opts=store.settings.value.toRuntimeOptions()
                            val results=mutableListOf<Pair<ProfileConfig,Int>>()
                            for(p in paths) {
                                ensureActive()
                                if(!idle()) break
                                report="${done+1}/${paths.size} · ${nodeDescriptor(p,fa)}"
                                val hop=nodes.firstOrNull { it.id==p.chainProfileId }
                                val score=withContext(Dispatchers.IO) {
                                    val port=findFreeTestPort(opts.socksPort) ?: return@withContext null
                                    val temp=MultiCoreEngineManager(ctx)
                                    try {
                                        withTimeoutOrNull(55000L) {
                                            val test=opts.copy(socksPort=port,chainProfileId=hop?.id.orEmpty(),
                                                routingPreset="ALL_PROXY",customBlock="",customDirect="",customProxy="",blockAds=false)
                                            if(!idle() || temp.startSession(p,test,port,hop).isFailure) return@withTimeoutOrNull null
                                            val samples=mutableListOf<Int>()
                                            repeat(3) {
                                                ensureActive()
                                                if(!idle()) return@withTimeoutOrNull null
                                                samples+=TunnelProbe.socks204Delay(port,opts.realDelayUrl,5000L)
                                                delay(250)
                                            }
                                            stableDelay(samples)
                                        }
                                    } catch(c:CancellationException) { throw c } catch(_:Exception) { null }
                                    finally { withContext(NonCancellable) { temp.stopSession() } }
                                }
                                if(score!=null) results.add(p to score)
                                done++
                            }
                            val best=results.minByOrNull { it.second }
                            winner=best?.first
                            report=if(best==null) L(fa,"مسیر پایدار پیدا نشد","No stable route found")
                                else best.first.label+" · "+L(fa,"امتیاز تأخیر","Delay score")+" ${best.second} ms"
                        } catch(c:CancellationException) { report="";throw c } catch(_:Exception) { report=L(fa,"تست کامل نشد","Test interrupted") }
                        finally { job=null;busy(false) }
                    }
                }) { Text(if(job!=null) L(fa,"توقف","Stop") else L(fa,"تست","Test")+" · "+paths.size) }
                winner?.let { p ->
                    Button(onClick={
                        if(idle() && p in store.profiles.value) {
                            store.selectProfile(p.id)
                            report=L(fa,"انتخاب شد","Selected")+" · "+p.label
                        } else report=L(fa,"دوباره تست کنید","Run the test again")
                        winner=null
                    }) { Text(L(fa,"انتخاب","Select")) }
                }
            }
        }
    }
}
