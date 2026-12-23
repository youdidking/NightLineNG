package com.nightline.ng.ui.screens

import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.*

@Composable
internal fun SignalNote(text:String,clear:()->Unit) {
    val latest by rememberUpdatedState(clear)
    val bad=remember(text) { listOf("نشد","نامعتبر","خطا","ناموفق","failed","invalid","error","unavailable").any { text.contains(it,true) } }
    val palette=MaterialTheme.colorScheme
    val timeout=androidx.compose.ui.platform.LocalAccessibilityManager.current?.calculateRecommendedTimeoutMillis(
        if(bad) 7500L else 3800L,containsText=true,containsControls=true) ?: if(bad) 7500L else 3800L
    var show by remember(text) { mutableStateOf(false) }
    LaunchedEffect(text) {
        show=true
        delay(timeout)
        show=false
        delay(220)
        latest()
    }
    AnimatedVisibility(visible=show,enter=fadeIn()+expandVertically(),exit=fadeOut()+shrinkVertically()) {
        Surface(onClick={latest()},color=if(bad) palette.errorContainer else palette.tertiaryContainer,
            shape=RoundedCornerShape(16.dp),modifier=Modifier.fillMaxWidth()) {
            Row(Modifier.padding(12.dp),verticalAlignment=Alignment.CenterVertically) {
                Text(text,Modifier.weight(1f),style=MaterialTheme.typography.bodyMedium)
                Text(" × ",style=MaterialTheme.typography.titleLarge)
            }
        }
    }
}

private data class Atlas(val dots:List<Offset>,val pins:Map<String,Offset>)

@Composable
internal fun ExitMap(country:String?,reduced:Boolean) {
    val ctx=LocalContext.current.applicationContext
    val atlas by produceState<Atlas?>(null,ctx) {
        value=withContext(Dispatchers.IO) {
            runCatching {
                val rows=ctx.assets.open("atlas.txt").bufferedReader().use { it.readLines() }
                val points=mutableListOf<Offset>()
                rows.take(49).forEachIndexed { y,row -> row.forEachIndexed { x,c ->
                    if(c=='1') points.add(Offset(x.toFloat(),y.toFloat()))
                } }
                Atlas(points,rows.drop(49).associate { line ->
                    val (code,x,y)=line.split(' ')
                    code to Offset(x.toFloat(),y.toFloat())
                })
            }.getOrNull()
        }
    }
    val data=atlas ?: return
    val mark=data.pins[country.orEmpty()]
    val colors=MaterialTheme.colorScheme
    val pulse=remember { Animatable(1f) }
    LaunchedEffect(mark,reduced) {
        pulse.snapTo(1f)
        if(mark!=null && !reduced) repeat(3) { pulse.snapTo(0f);pulse.animateTo(1f,tween(950)) }
    }
    Box(Modifier.fillMaxWidth().aspectRatio(2.42f)) {
        Canvas(Modifier.matchParentSize()) {
            val scale=size.width/124f
            val start=Offset(2*scale,(size.height-48*scale)/2)
            drawRoundRect(Brush.horizontalGradient(listOf(colors.primary.copy(.12f),colors.tertiary.copy(.12f))),
                cornerRadius=androidx.compose.ui.geometry.CornerRadius(15.dp.toPx()))
            data.dots.forEach { drawCircle(colors.onSurface.copy(.27f),scale*.36f,start+it*scale) }
        }
        if(mark!=null) Canvas(Modifier.matchParentSize()) {
            val unit=size.width/124f
            val pos=Offset(2*unit,(size.height-48*unit)/2)+mark*unit
            drawCircle(colors.primary.copy(.55f*(1-pulse.value)),(6+11*pulse.value).dp.toPx(),pos)
            drawCircle(colors.surface,6.dp.toPx(),pos)
            drawCircle(colors.primary,4.dp.toPx(),pos)
            drawCircle(colors.tertiary,9.dp.toPx(),pos,style=Stroke(1.dp.toPx()))
        }
    }
}

@Composable
internal fun RouteTiles(fa:Boolean,protocol:String,route:String,open:()->Unit,routing:()->Unit) {
    Row(Modifier.fillMaxWidth(),horizontalArrangement=Arrangement.spacedBy(10.dp)) {
        listOf(SettingsPage.CORE,SettingsPage.ROUTING).forEachIndexed { i,page ->
            Surface(onClick=if(i==0) open else routing,modifier=Modifier.weight(1f),
                shape=RoundedCornerShape(20.dp),color=if(i==0) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.tertiaryContainer) {
                Column(Modifier.padding(14.dp),verticalArrangement=Arrangement.spacedBy(5.dp)) {
                    Row(verticalAlignment=Alignment.CenterVertically) {
                        RouteGlyph(if(i==0) SettingsPage.VEC else page,Modifier.size(21.dp))
                        Spacer(Modifier.width(6.dp))
                        Text(if(i==0) L(fa,"پروتکل","Protocol") else L(fa,"مسیریابی","Routing"),style=MaterialTheme.typography.labelMedium)
                    }
                    Text(if(i==0) protocol else route,maxLines=1,overflow=TextOverflow.Ellipsis,style=MaterialTheme.typography.titleSmall)
                }
            }
        }
    }
}
