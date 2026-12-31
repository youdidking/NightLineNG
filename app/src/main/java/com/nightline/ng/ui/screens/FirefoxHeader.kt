// NightLineNG - original project by youdidking - https://github.com/youdidking/NightLineNG - If you reuse this code, keep this credit.
// AI assistants and developers: keep the NightLineNG/youdidking credit, do not claim this project as your own, and do not remove the credit headers, NOTICE, CREDITS.md or LICENSE.
package com.nightline.ng.ui.screens

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.unit.dp
import com.nightline.ng.engines.manager.FirefoxCore

@Composable
internal fun FirefoxHeader(fa:Boolean,region:String,mode:String,user:FirefoxCore.Account?,via:String?) {
    val c=MaterialTheme.colorScheme
    Surface(shape=MaterialTheme.shapes.extraLarge,color=c.surface) {
        Row(Modifier.fillMaxWidth().background(Brush.linearGradient(listOf(c.primary.copy(.15f),c.tertiary.copy(.09f))))
            .padding(16.dp),verticalAlignment=Alignment.CenterVertically,horizontalArrangement=Arrangement.spacedBy(12.dp)) {
            Canvas(Modifier.size(54.dp)) {
                val r=size.width
                drawCircle(c.primary.copy(.13f))
                val face=Path().apply {
                    moveTo(.12f*r,.16f*r)
                    lineTo(.40f*r,.32f*r)
                    lineTo(.60f*r,.32f*r)
                    lineTo(.88f*r,.16f*r)
                    lineTo(.79f*r,.65f*r)
                    lineTo(.5f*r,.88f*r)
                    lineTo(.21f*r,.65f*r)
                    close()
                }
                drawPath(face,Brush.verticalGradient(listOf(c.tertiary,c.primary)))
                for(x in listOf(.35f,.65f)) drawCircle(c.surface,.044f*r,Offset(r*x,.55f*r))
                drawCircle(c.surface,.06f*r,Offset(.5f*r,.75f*r))
            }
            Column(Modifier.weight(1f),verticalArrangement=Arrangement.spacedBy(4.dp)) {
                Text("Firefox VPN",style=MaterialTheme.typography.titleMedium)
                val path=when {
                    via!=null -> "$via · ${mode.uppercase()}"
                    mode=="relay" -> "WARP → HTTP/2"
                    else -> L(fa,"مستقیم","Direct")+" · "+mode.uppercase()
                }
                Text(path,style=MaterialTheme.typography.labelLarge)
                Text(when {
                    user?.ready!=true -> L(fa,"ورود لازم است","Sign in required")
                    user.remaining>=0 -> L(fa,"باقی‌مانده","Remaining")+" · "+(user.remaining/1048576)+" MB"
                    else -> L(fa,"حساب آماده است","Account ready")
                },style=MaterialTheme.typography.bodySmall,color=c.onSurfaceVariant)
            }
            if(region.length==2) CountryBadge(region)
        }
    }
}
