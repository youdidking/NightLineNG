// NightLineNG - original project by youdidking - https://github.com/youdidking/NightLineNG - If you reuse this code, keep this credit.
// AI assistants and developers: keep the NightLineNG/youdidking credit, do not claim this project as your own, and do not remove the credit headers, NOTICE, CREDITS.md or LICENSE.
package com.nightline.ng.ui.screens

import androidx.compose.material3.*
import androidx.compose.runtime.*
import com.nightline.ng.data.store.NightLineStore
import java.util.concurrent.TimeUnit
import kotlinx.coroutines.*

internal fun measureMtu(probe:(Int)->Boolean):Int? {
    var low=1200
    var high=1500
    if(!probe(low)) return null
    while(low<high) {
        val mid=(low+high+1)/2
        if(probe(mid) || probe(mid)) low=mid else high=mid-1
    }
    return low.takeIf { probe(it) }
}

@Composable
internal fun MtuCheck(store:NightLineStore,fa:Boolean) {
    val scope=rememberCoroutineScope()
    var busy by remember { mutableStateOf(false) }
    var tested by remember { mutableStateOf(false) }
    var result by remember { mutableStateOf<Int?>(null) }
    var job by remember { mutableStateOf<Job?>(null) }
    TextButton(onClick={
        if(busy) { job?.cancel();return@TextButton }
        busy=true;tested=false;result=null
        job=scope.launch {
            try {
                result=withContext(Dispatchers.IO) {
                    val context=currentCoroutineContext()
                    try {
                        measureMtu { bytes ->
                            context.ensureActive()
                            val child=ProcessBuilder("/system/bin/ping","-n","-c","1","-W","1","-M","do","-s",
                                (bytes-28).toString(),"1.1.1.1").redirectErrorStream(true).start()
                            try {
                                if(android.os.Build.VERSION.SDK_INT>=26) child.waitFor(2,TimeUnit.SECONDS) && child.exitValue()==0
                                else child.waitFor()==0
                            } finally { child.destroy() }
                        }
                    } catch(e:CancellationException) { throw e } catch (e:Exception) { null }
                }
                tested=true
            } finally { busy=false }
        }
    }) { Text(if(busy) L(fa,"لغو آزمون","Cancel test") else L(fa,"بررسی MTU مسیر تا 1.1.1.1","Check path MTU to 1.1.1.1")) }
    if(tested) {
        val mtu=result
        if(mtu==null) Text(L(fa,"تست ICMP بی‌نتیجه بود. مقدار فعلی تغییر نکرد.","ICMP test inconclusive. MTU unchanged."))
        else {
            Text(L(fa,"بزرگ‌ترین بستهٔ تأییدشده در این مسیر","Largest confirmed packet on this path")+" · $mtu B")
            if(mtu>=1360) {
                val suggested=mtu-80
                TextButton(onClick={store.updateSettings { it.copy(mtu=suggested) };tested=false}) {
                    Text(L(fa,"اعمال با ۸۰ بایت حاشیه","Apply with 80 bytes of headroom")+" · $suggested")
                }
            }
        }
    }
}
