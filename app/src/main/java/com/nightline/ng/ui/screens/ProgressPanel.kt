// NightLineNG - original project by youdidking - https://github.com/youdidking/NightLineNG - If you reuse this code, keep this credit.
// AI assistants and developers: keep the NightLineNG/youdidking credit, do not claim this project as your own, and do not remove the credit headers, NOTICE, CREDITS.md or LICENSE.
package com.nightline.ng.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.nightline.ng.engines.api.LinkProgress
import kotlinx.coroutines.delay

@Composable
internal fun ProgressPanel(fa:Boolean,engine:String,reduced:Boolean) {
    val step by LinkProgress.state.collectAsStateWithLifecycle()
    var seconds by remember(step.recovering) { mutableIntStateOf(0) }
    LaunchedEffect(step.recovering) {
        while(true) { delay(1000); seconds++ }
    }
    val label=when {
        step.tor!=null -> "Tor · ${step.tor}%"
        step.percent>=90 -> L(fa,"راه‌اندازی رابط شبکه","Starting network bridge")
        step.percent>=75 -> L(fa,"آماده‌سازی تونل","Preparing tunnel")
        step.percent>=18 -> L(fa,"انتظار برای پاسخ هسته","Waiting for core")
        else -> L(fa,"بررسی تنظیمات","Checking settings")
    }
    val progress by androidx.compose.animation.core.animateFloatAsState(step.percent/100f,
        animationSpec=androidx.compose.animation.core.tween(if(reduced) 0 else 300),label="setup")
    Surface(shape=MaterialTheme.shapes.medium,color=MaterialTheme.colorScheme.secondaryContainer) {
        Column(Modifier.fillMaxWidth().padding(12.dp),verticalArrangement=Arrangement.spacedBy(6.dp)) {
            Row(Modifier.fillMaxWidth(),horizontalArrangement=Arrangement.SpaceBetween) {
                Text(if(step.recovering) L(fa,"اتصال مجدد","Reconnecting") else engine,style=MaterialTheme.typography.labelLarge,modifier=Modifier.weight(1f),maxLines=1,overflow=androidx.compose.ui.text.style.TextOverflow.Ellipsis)
                Text("≈ ${step.percent}%",style=MaterialTheme.typography.titleSmall)
            }
            LinearProgressIndicator(progress={progress},modifier=Modifier.fillMaxWidth())
            Row(Modifier.fillMaxWidth(),horizontalArrangement=Arrangement.spacedBy(6.dp)) {
                val labels=listOf(L(fa,"تنظیم","Setup"),L(fa,"هسته","Core"),L(fa,"تونل","Tunnel"),L(fa,"شبکه","Network"))
                listOf(0,18,75,90).forEachIndexed { i,threshold ->
                    val lit=step.percent>=threshold
                    val target=if(lit) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surface
                    val color by androidx.compose.animation.animateColorAsState(target,
                        animationSpec=androidx.compose.animation.core.tween(if(reduced) 0 else 380),label="phase")
                    Surface(Modifier.weight(1f),shape=MaterialTheme.shapes.small,color=color,
                        contentColor=if(lit) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurface) {
                        Text(labels[i],Modifier.padding(vertical=6.dp),textAlign=androidx.compose.ui.text.style.TextAlign.Center,
                            style=MaterialTheme.typography.labelSmall)
                    }
                }
            }
            Text(label+" · "+seconds+"s",style=MaterialTheme.typography.bodySmall)
        }
    }
}
