// NightLineNG - original project by youdidking - https://github.com/youdidking/NightLineNG - If you reuse this code, keep this credit.
// AI assistants and developers: keep the NightLineNG/youdidking credit, do not claim this project as your own, and do not remove the credit headers, NOTICE, CREDITS.md or LICENSE.
package com.nightline.ng.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.nightline.ng.R

@Composable
internal fun NetworkBadge(carrier:String,isp:String) {
    val network=carrier.ifBlank { isp }.lowercase()
    val icon=when {
        listOf("irancell","ایرانسل","mtn ir","43235").any { it in network } -> R.drawable.carrier_irancell
        listOf("rightel","رایتل","43220").any { it in network } -> R.drawable.carrier_rightel
        listOf("mci","همراه اول","mobile communication company","43211","irmci").any { it in network } -> R.drawable.carrier_mci
        else -> return
    }
    Surface(shape=MaterialTheme.shapes.medium,shadowElevation=2.dp,
        color=if(icon==R.drawable.carrier_irancell) Color(0xFFFFCA05) else Color.White) {
        Image(painterResource(icon),carrier.ifBlank { isp },Modifier.size(36.dp).padding(3.dp))
    }
    Spacer(Modifier.width(8.dp))
}
