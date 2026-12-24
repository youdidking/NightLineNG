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
    var seconds by remember(step) { mutableIntStateOf(0) }
    LaunchedEffect(step) {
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
            Text(label+" · ${seconds}s"+if(seconds>=20) L(fa," · هنوز پاسخی نرسیده"," · Still waiting") else "",
                style=MaterialTheme.typography.bodySmall)
        }
    }
}
