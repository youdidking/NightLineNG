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
import androidx.compose.ui.graphics.*
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.geometry.isSpecified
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
internal fun ExitMap(country:String?,reduced:Boolean,searching:Boolean=false,source:String?=null) {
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
    val start=data.pins[source.orEmpty()]
    val mark=data.pins[country.orEmpty()]
    val colors=MaterialTheme.colorScheme
    val sweep=remember { Animatable(0f) }
    val wave=remember { Animatable(1f) }
    LaunchedEffect(mark,start,reduced,searching) {
        sweep.snapTo(if(reduced || !searching && mark==null) 1f else 0f)
        wave.snapTo(1f)
        if(!reduced && searching) {
            while(true) {
                sweep.animateTo(1f,tween(1550,easing=LinearEasing))
                sweep.snapTo(0f)
            }
        } else if(!reduced && mark!=null) {
            sweep.animateTo(1f,tween(760,easing=FastOutSlowInEasing))
            repeat(3) { wave.snapTo(0f);wave.animateTo(1f,tween(1150,easing=LinearEasing)) }
        }
    }
    Box(Modifier.fillMaxWidth().aspectRatio(2.12f).clip(RoundedCornerShape(20.dp))) {
        Canvas(Modifier.matchParentSize()) {
            val scale=size.width/133f
            val start=Offset(6.5f*scale,(size.height-48*scale)/2)
            drawRect(Brush.linearGradient(listOf(colors.surfaceContainer,lerp(colors.surface,colors.primary,.14f),
                lerp(colors.surface,colors.tertiary,.12f))))
            for(i in 0..6) {
                val y=start.y+i*8*scale
                drawLine(colors.onSurface.copy(.055f),Offset(0f,y),Offset(size.width,y),.7.dp.toPx())
            }
            data.dots.forEach {
                val p=start+it*scale
                val side=scale*.79f
                drawRoundRect(lerp(colors.primary,colors.secondary,it.y/48f).copy(.62f),
                    p-Offset(side/2,side/2),Size(side,side),androidx.compose.ui.geometry.CornerRadius(side*.28f))
            }
        }
        Canvas(Modifier.matchParentSize()) {
            val unit=size.width/133f
            val origin=Offset(6.5f*unit,(size.height-48*unit)/2)
            val t=sweep.value
            if(searching && !reduced) {
                val x=(1.4f*t-.2f)*size.width
                drawRect(Brush.horizontalGradient(listOf(Color.Transparent,colors.primary.copy(.19f),Color.Transparent),
                    x-size.width*.18f,x+size.width*.18f))
                drawLine(colors.primary.copy(.6f),Offset(x,0f),Offset(x,size.height),1.dp.toPx())
            }
            val from=start?.let { origin+it*unit }
            if(from!=null) {
                val radius=if(start==mark) 12.dp.toPx() else 5.dp.toPx()
                drawCircle(colors.surface,radius+1.dp.toPx(),from)
                drawCircle(colors.secondary,radius,from)
                drawCircle(colors.surface,radius*.72f,from)
            }
            if(mark!=null && !searching) {
                val dest=origin+mark*unit
                var tip=dest
                if(from!=null && from!=dest) {
                    val ctrl=Offset((from.x+dest.x)*.5f,unit*2)
                    val path=Path().apply { moveTo(from.x,from.y);quadraticBezierTo(ctrl.x,ctrl.y,dest.x,dest.y) }
                    val meter=PathMeasure().apply { setPath(path,false) }
                    val trail=Path()
                    meter.getSegment(0f,meter.length*t,trail,true)
                    drawPath(trail,Brush.linearGradient(listOf(colors.secondary.copy(.14f),colors.primary),from,dest),
                        style=Stroke(1.7.dp.toPx(),cap=StrokeCap.Round))
                    if(t<1f) tip=meter.getPosition(meter.length*t)
                }
                if(tip.isSpecified) {
                    val r=minOf(15.dp.toPx(),unit*5.7f)
                    drawCircle(colors.primary.copy(.36f*(1-wave.value)),r*(.4f+.6f*wave.value),tip)
                    drawCircle(colors.surface,r*.45f,tip)
                    drawCircle(colors.primary,r*.32f,tip)
                    drawCircle(colors.tertiary,r*.65f,tip,style=Stroke(1.dp.toPx()))
                }
            }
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

@Composable
internal fun RepositoryButton(reduced:Boolean,full:Boolean=false) {
    val handler=androidx.compose.ui.platform.LocalUriHandler.current
    val scale=remember { Animatable(if(reduced) 1f else .82f) }
    LaunchedEffect(reduced) {
        if(reduced) scale.snapTo(1f) else scale.animateTo(1f,spring(dampingRatio=.68f,stiffness=250f))
    }
    val open:()->Unit={ runCatching { handler.openUri("https://github.com/youdidking/NightLineNG") };Unit }
    val icon:@Composable ()->Unit={
        Icon(androidx.compose.ui.res.painterResource(com.nightline.ng.R.drawable.ic_repository),"GitHub",
            Modifier.size(23.dp).graphicsLayer { scaleX=scale.value;scaleY=scale.value })
    }
    if(full) FilledTonalButton(onClick=open,modifier=Modifier.fillMaxWidth()) {
        icon()
        Spacer(Modifier.width(10.dp))
        Text("NightLineNG · GitHub")
    } else IconButton(onClick=open) { icon() }
}
