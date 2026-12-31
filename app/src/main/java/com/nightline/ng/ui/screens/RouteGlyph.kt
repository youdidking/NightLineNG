// NightLineNG - original project by youdidking - https://github.com/youdidking/NightLineNG - If you reuse this code, keep this credit.
// AI assistants and developers: keep the NightLineNG/youdidking credit, do not claim this project as your own, and do not remove the credit headers, NOTICE, CREDITS.md or LICENSE.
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
            SettingsPage.VEC -> {
                line(2,13,7,13);line(7,13,10,5);line(10,5,14,19)
                line(14,19,17,11);line(17,11,21,11);dot(21,11)
            }
            SettingsPage.GROUPS -> {
                line(5,17,12,5);line(12,5,19,17);line(5,17,19,17)
                dot(5,17);dot(12,5);dot(19,17)
            }
            SettingsPage.TOR_AETHER -> {
                val onion=androidx.compose.ui.graphics.Path().apply {
                    moveTo(12*u,2*u);cubicTo(11*u,7*u,4*u,8*u,4*u,14*u)
                    cubicTo(4*u,24*u,20*u,24*u,20*u,14*u);cubicTo(20*u,8*u,13*u,7*u,12*u,2*u)
                }
                drawPath(onion,ink,style=Stroke(1.7f*u));line(12,8,12,20);dot(12,14)
            }
            SettingsPage.WIREGUARD -> {
                drawCircle(ink,5*u,p(8,9),style=Stroke(2*u));line(12,13,20,21)
                line(16,17,19,14);line(18,19,21,16);dot(8,9)
            }
            SettingsPage.PUBLIC -> {
                ring(9);line(3,12,21,12)
                drawOval(ink,p(8,3),androidx.compose.ui.geometry.Size(8*u,18*u),style=Stroke(1.4f*u));dot(16,12)
            }
            SettingsPage.SCANNER -> { ring(9);ring(5);line(12,12,18,6);dot(7,14) }
            SettingsPage.MASQUE -> {
                val cloud=androidx.compose.ui.graphics.Path().apply {
                    moveTo(5*u,18*u);cubicTo(0f,17*u,1*u,10*u,6*u,10*u)
                    cubicTo(7*u,2*u,17*u,2*u,18*u,10*u)
                    cubicTo(24*u,11*u,23*u,18*u,18*u,18*u);close()
                }
                drawPath(cloud,ink,style=Stroke(1.8f*u));dot(12,14)
            }
            SettingsPage.CONNECTION -> { ring(8);line(12,2,12,11);dot(12,3) }
            SettingsPage.AUTOMATION -> { ring(9);line(12,6,12,12);line(12,12,17,15);dot(12,12) }
            SettingsPage.HEALTH -> { ring(9);line(3,13,8,13);line(8,13,11,8);line(11,8,14,16);line(14,16,16,13);line(16,13,21,13);dot(11,8) }
            SettingsPage.BACKUP -> { line(3,15,3,20);line(3,20,21,20);line(21,20,21,15);line(12,3,12,15);line(7,10,12,15);line(12,15,17,10);dot(12,4) }
            SettingsPage.PER_APP -> { for(x in listOf(6,17)) for(y in listOf(6,17)) drawCircle(if(x+y==34) accent else ink,3.7f*u,p(x,y),style=Stroke(1.8f*u)) }
            SettingsPage.ENGINES -> { for(y in listOf(5,12,19)) { line(4,y,20,y);dot(17,y) } }
            SettingsPage.LOGS -> { for(y in listOf(5,12,19)) { line(10,y,20,y);dot(4,y) } }
            SettingsPage.ABOUT -> { ring(9);line(12,11,12,17);dot(12,7) }
            SettingsPage.CORE -> { ring(6); for(x in listOf(7,12,17)) { line(x,2,x,5);line(x,19,x,22);line(2,x,5,x);line(19,x,22,x) };dot(12,12) }
            SettingsPage.PANEL_INSTALLER -> { line(3,4,21,4);line(21,4,21,18);line(21,18,3,18);line(3,18,3,4);line(7,8,10,11);line(10,11,7,14);dot(15,14) }
            SettingsPage.APPEARANCE -> { ring(9);dot(8,9);dot(14,7);dot(17,13);line(5,18,11,14) }
            SettingsPage.AETHER -> {
                line(3,18,11,4);line(11,4,20,18);line(8,18,12,12);line(12,12,16,18);dot(20,18)
            }
            SettingsPage.ROUTING -> {
                line(4,12,10,12);line(10,12,16,5);line(10,12,16,19)
                dot(4,12);dot(17,5);dot(17,19)
            }
            else -> { ring(9);line(7,12,17,12);dot(12,12) }
        }
    }
}
