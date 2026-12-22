package com.nightline.ng.ui.screens

import androidx.compose.foundation.Canvas
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke

/** Theme-coloured line icons, rendered at the destination size. */
@Composable
internal fun RouteGlyph(page:SettingsPage,modifier:Modifier) {
    if(page==SettingsPage.PSIPHON) { PsiphonIcon(modifier);return }
    val ink=MaterialTheme.colorScheme.primary
    val accent=MaterialTheme.colorScheme.tertiary
    Canvas(modifier) {
        val u=size.minDimension/24f
        fun p(x:Int,y:Int)=Offset(x*u,y*u)
        fun line(x:Int,y:Int,a:Int,b:Int)=drawLine(ink,p(x,y),p(a,b),1.85f*u,StrokeCap.Round)
        fun dot(x:Int,y:Int)=drawCircle(accent,2.15f*u,p(x,y))
        fun ring(r:Int)=drawCircle(ink,r*u,center,style=Stroke(1.55f*u))
        when(page) {
            SettingsPage.FIREFOX -> {
                ring(9);line(6,8,11,11);line(11,11,16,5);line(6,8,9,16)
                line(9,16,15,17);line(15,17,17,12);dot(12,14)
            }
            SettingsPage.VEC,SettingsPage.AUTOMATION -> {
                line(2,13,7,13);line(7,13,10,5);line(10,5,14,19)
                line(14,19,17,11);line(17,11,21,11);dot(21,11)
            }
            SettingsPage.PUBLIC,SettingsPage.WIREGUARD -> {
                line(5,17,12,5);line(12,5,19,17);line(5,17,19,17)
                dot(5,17);dot(12,5);dot(19,17)
            }
            SettingsPage.TOR_AETHER -> { ring(9);ring(5);dot(12,12) }
            SettingsPage.AETHER,SettingsPage.MASQUE -> {
                line(3,18,11,4);line(11,4,20,18);line(8,18,12,12);line(12,12,16,18);dot(20,18)
            }
            SettingsPage.GROUPS,SettingsPage.ROUTING -> {
                line(4,12,10,12);line(10,12,16,5);line(10,12,16,19)
                dot(4,12);dot(17,5);dot(17,19)
            }
            else -> { ring(9);line(7,12,17,12);dot(12,12) }
        }
    }
}
