package com.nightline.ng.core.design.components

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.PathBuilder
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

/**
 * NightLine's own icon set: one geometry for the whole app — a crescent, a
 * route line and a tunnel arch, drawn on a 24 grid with a single 1.8 stroke
 * and round ends. No system emoji and no borrowed icon font, so the tabs, the
 * connect button and every row action read as one family and take the theme
 * tint. Directional marks set autoMirror, so RTL flips them like the layout.
 */
object NLIcons {

    private fun icon(
        name: String,
        autoMirror: Boolean = false,
        draw: PathBuilder.() -> Unit
    ): ImageVector = ImageVector.Builder(
        name = name,
        defaultWidth = 24.dp,
        defaultHeight = 24.dp,
        viewportWidth = 24f,
        viewportHeight = 24f,
        autoMirror = autoMirror
    ).apply {
        path(
            fill = null,
            stroke = SolidColor(Color.Black),
            strokeLineWidth = 1.8f,
            strokeLineCap = StrokeCap.Round,
            strokeLineJoin = StrokeJoin.Round,
            pathBuilder = draw
        )
    }.build()

    /** Crescent over a horizon line. */
    val Home = icon("NLHome") {
        moveTo(16.5f, 3.5f)
        arcTo(6.5f, 6.5f, 0f, false, false, 16.5f, 16.5f)
        arcTo(8f, 8f, 0f, false, true, 16.5f, 3.5f)
        close()
        moveTo(3f, 20.5f); lineTo(21f, 20.5f)
        moveTo(5.5f, 6f); lineTo(5.5f, 6.01f)
    }

    /** Three stops on one route. */
    val Nodes = icon("NLNodes") {
        moveTo(5f, 19f); curveTo(9f, 19f, 8f, 12f, 12f, 12f)
        curveTo(16f, 12f, 15f, 5f, 19f, 5f)
        moveTo(5f, 16.6f); arcTo(2.4f, 2.4f, 0f, true, true, 5f, 21.4f)
        arcTo(2.4f, 2.4f, 0f, true, true, 5f, 16.6f); close()
        moveTo(19f, 2.6f); arcTo(2.4f, 2.4f, 0f, true, true, 19f, 7.4f)
        arcTo(2.4f, 2.4f, 0f, true, true, 19f, 2.6f); close()
    }

    /** Stacked lines arriving at one point. */
    val Subscriptions = icon("NLSubscriptions") {
        moveTo(4f, 6f); lineTo(20f, 6f)
        moveTo(4f, 11f); lineTo(16f, 11f)
        moveTo(4f, 16f); lineTo(12f, 16f)
        moveTo(17f, 15f); lineTo(17f, 21f)
        moveTo(14f, 18f); lineTo(17f, 21f); lineTo(20f, 18f)
    }

    /** Two sliders on route lines. */
    val Settings = icon("NLSettings") {
        moveTo(3.5f, 8f); lineTo(20.5f, 8f)
        moveTo(3.5f, 16f); lineTo(20.5f, 16f)
        moveTo(9f, 5.4f); arcTo(2.6f, 2.6f, 0f, true, true, 9f, 10.6f)
        arcTo(2.6f, 2.6f, 0f, true, true, 9f, 5.4f); close()
        moveTo(15f, 13.4f); arcTo(2.6f, 2.6f, 0f, true, true, 15f, 18.6f)
        arcTo(2.6f, 2.6f, 0f, true, true, 15f, 13.4f); close()
    }

    /** The tunnel arch with the line entering it. */
    val Power = icon("NLPower") {
        moveTo(12f, 2.5f); lineTo(12f, 10f)
        moveTo(6.2f, 6.2f)
        arcTo(8f, 8f, 0f, true, false, 17.8f, 6.2f)
    }

    val Warning = icon("NLWarning") {
        moveTo(12f, 3.5f); lineTo(21f, 20f); lineTo(3f, 20f); close()
        moveTo(12f, 9.5f); lineTo(12f, 14.5f)
        moveTo(12f, 17.2f); lineTo(12f, 17.21f)
    }

    val Add = icon("NLAdd") {
        moveTo(12f, 5f); lineTo(12f, 19f)
        moveTo(5f, 12f); lineTo(19f, 12f)
    }

    val Close = icon("NLClose") {
        moveTo(6f, 6f); lineTo(18f, 18f)
        moveTo(18f, 6f); lineTo(6f, 18f)
    }

    val Check = icon("NLCheck") {
        moveTo(4.5f, 12.5f); lineTo(9.5f, 17.5f); lineTo(19.5f, 6.5f)
    }

    val Selected = icon("NLSelected") {
        moveTo(12f, 3f); arcTo(9f, 9f, 0f, true, true, 12f, 21f)
        arcTo(9f, 9f, 0f, true, true, 12f, 3f); close()
        moveTo(8f, 12.5f); lineTo(11f, 15.5f); lineTo(16.5f, 8.5f)
    }

    val Back = icon("NLBack", autoMirror = true) {
        moveTo(20f, 12f); lineTo(4.5f, 12f)
        moveTo(10.5f, 5.5f); lineTo(4f, 12f); lineTo(10.5f, 18.5f)
    }

    val Chevron = icon("NLChevron", autoMirror = true) {
        moveTo(9f, 5f); lineTo(16f, 12f); lineTo(9f, 19f)
    }

    val More = icon("NLMore") {
        moveTo(12f, 5f); lineTo(12f, 5.01f)
        moveTo(12f, 12f); lineTo(12f, 12.01f)
        moveTo(12f, 19f); lineTo(12f, 19.01f)
    }

    val Search = icon("NLSearch") {
        moveTo(11f, 4f); arcTo(7f, 7f, 0f, true, true, 11f, 18f)
        arcTo(7f, 7f, 0f, true, true, 11f, 4f); close()
        moveTo(16.2f, 16.2f); lineTo(21f, 21f)
    }

    val Pin = icon("NLPin") {
        moveTo(9f, 3.5f); lineTo(15f, 3.5f)
        moveTo(12f, 3.5f); lineTo(12f, 9f)
        moveTo(6.5f, 9f); lineTo(17.5f, 9f); lineTo(15.5f, 15f); lineTo(8.5f, 15f); close()
        moveTo(12f, 15f); lineTo(12f, 21f)
    }

    val Refresh = icon("NLRefresh") {
        moveTo(20f, 12f)
        arcTo(8f, 8f, 0f, true, true, 5.6f, 6.6f)
        moveTo(4f, 3.5f); lineTo(5.6f, 6.8f); lineTo(9f, 5.6f)
    }

    val Copy = icon("NLCopy") {
        moveTo(9f, 9f); lineTo(20f, 9f); lineTo(20f, 20f); lineTo(9f, 20f); close()
        moveTo(15f, 9f); lineTo(15f, 4f); lineTo(4f, 4f); lineTo(4f, 15f); lineTo(9f, 15f)
    }

    val Share = icon("NLShare") {
        moveTo(12f, 15f); lineTo(12f, 3.5f)
        moveTo(7f, 8f); lineTo(12f, 3f); lineTo(17f, 8f)
        moveTo(5f, 12f); lineTo(5f, 20.5f); lineTo(19f, 20.5f); lineTo(19f, 12f)
    }

    val Delete = icon("NLDelete") {
        moveTo(4f, 6.5f); lineTo(20f, 6.5f)
        moveTo(9.5f, 6.5f); lineTo(9.5f, 3.5f); lineTo(14.5f, 3.5f); lineTo(14.5f, 6.5f)
        moveTo(6.5f, 6.5f); lineTo(7.5f, 20.5f); lineTo(16.5f, 20.5f); lineTo(17.5f, 6.5f)
        moveTo(12f, 10.5f); lineTo(12f, 16.5f)
    }

    /** A star on the route: the best node. */
    val Best = icon("NLBest") {
        moveTo(12f, 3f); lineTo(13.8f, 8.6f); lineTo(19.7f, 8.8f)
        lineTo(15f, 12.4f); lineTo(16.6f, 18.2f); lineTo(12f, 14.9f)
        lineTo(7.4f, 18.2f); lineTo(9f, 12.4f); lineTo(4.3f, 8.8f)
        lineTo(10.2f, 8.6f); close()
        moveTo(4f, 21.5f); lineTo(20f, 21.5f)
    }
    val Route = icon("NLRoute") {
        moveTo(5f, 20f); curveTo(5f, 12f, 19f, 12f, 19f, 5f)
        moveTo(5f, 17.6f); arcTo(2.4f, 2.4f, 0f, true, true, 5f, 22.4f)
        arcTo(2.4f, 2.4f, 0f, true, true, 5f, 17.6f); close()
        moveTo(15.5f, 5f); lineTo(19f, 5f); lineTo(19f, 8.5f)
    }

    val Apps = icon("NLApps") {
        moveTo(4f, 4f); lineTo(10.5f, 4f); lineTo(10.5f, 10.5f); lineTo(4f, 10.5f); close()
        moveTo(13.5f, 4f); lineTo(20f, 4f); lineTo(20f, 10.5f); lineTo(13.5f, 10.5f); close()
        moveTo(4f, 13.5f); lineTo(10.5f, 13.5f); lineTo(10.5f, 20f); lineTo(4f, 20f); close()
        moveTo(13.5f, 13.5f); lineTo(20f, 13.5f); lineTo(20f, 20f); lineTo(13.5f, 20f); close()
    }

    val Gauge = icon("NLGauge") {
        moveTo(3.5f, 18f); arcTo(9f, 9f, 0f, false, true, 20.5f, 18f)
        moveTo(12f, 18f); lineTo(16f, 10.5f)
        moveTo(12f, 18f); lineTo(12f, 18.01f)
    }

    val Key = icon("NLKey") {
        moveTo(8f, 12.5f); arcTo(4.5f, 4.5f, 0f, true, true, 8f, 21.5f)
        arcTo(4.5f, 4.5f, 0f, true, true, 8f, 12.5f); close()
        moveTo(11.5f, 14.5f); lineTo(20f, 6f)
        moveTo(16.5f, 9.5f); lineTo(19.5f, 12.5f)
        moveTo(13.5f, 12.5f); lineTo(15.5f, 14.5f)
    }

    /** The tunnel arch from the launcher mark. */
    val Tunnel = icon("NLTunnel") {
        moveTo(4.5f, 21f); lineTo(4.5f, 12f)
        arcTo(7.5f, 7.5f, 0f, false, true, 19.5f, 12f)
        lineTo(19.5f, 21f)
        moveTo(8.5f, 21f); lineTo(8.5f, 13f)
        arcTo(3.5f, 3.5f, 0f, false, true, 15.5f, 13f)
        lineTo(15.5f, 21f)
    }

    val Target = icon("NLTarget") {
        moveTo(12f, 3f); arcTo(9f, 9f, 0f, true, true, 12f, 21f)
        arcTo(9f, 9f, 0f, true, true, 12f, 3f); close()
        moveTo(12f, 8f); arcTo(4f, 4f, 0f, true, true, 12f, 16f)
        arcTo(4f, 4f, 0f, true, true, 12f, 8f); close()
        moveTo(12f, 12f); lineTo(12f, 12.01f)
    }

    val Panel = icon("NLPanel") {
        moveTo(3.5f, 5f); lineTo(20.5f, 5f); lineTo(20.5f, 19f); lineTo(3.5f, 19f); close()
        moveTo(3.5f, 9.5f); lineTo(20.5f, 9.5f)
        moveTo(7f, 7.2f); lineTo(7f, 7.21f)
        moveTo(7f, 16f); curveTo(10f, 16f, 10f, 12.5f, 13f, 12.5f); lineTo(17f, 12.5f)
    }

    val Log = icon("NLLog") {
        moveTo(5f, 3.5f); lineTo(19f, 3.5f); lineTo(19f, 20.5f); lineTo(5f, 20.5f); close()
        moveTo(8.5f, 8f); lineTo(15.5f, 8f)
        moveTo(8.5f, 12f); lineTo(15.5f, 12f)
        moveTo(8.5f, 16f); lineTo(12.5f, 16f)
    }

    val Backup = icon("NLBackup") {
        moveTo(4f, 8f); lineTo(20f, 8f); lineTo(20f, 20f); lineTo(4f, 20f); close()
        moveTo(3f, 4f); lineTo(21f, 4f); lineTo(21f, 8f); lineTo(3f, 8f); close()
        moveTo(9.5f, 12.5f); lineTo(14.5f, 12.5f)
    }

    val Info = icon("NLInfo") {
        moveTo(12f, 3f); arcTo(9f, 9f, 0f, true, true, 12f, 21f)
        arcTo(9f, 9f, 0f, true, true, 12f, 3f); close()
        moveTo(12f, 11f); lineTo(12f, 16.5f)
        moveTo(12f, 7.6f); lineTo(12f, 7.61f)
    }

    val Core = icon("NLCore") {
        moveTo(7f, 7f); lineTo(17f, 7f); lineTo(17f, 17f); lineTo(7f, 17f); close()
        moveTo(10f, 10f); lineTo(14f, 10f); lineTo(14f, 14f); lineTo(10f, 14f); close()
        moveTo(9f, 7f); lineTo(9f, 3.5f); moveTo(15f, 7f); lineTo(15f, 3.5f)
        moveTo(9f, 17f); lineTo(9f, 20.5f); moveTo(15f, 17f); lineTo(15f, 20.5f)
        moveTo(7f, 9f); lineTo(3.5f, 9f); moveTo(7f, 15f); lineTo(3.5f, 15f)
        moveTo(17f, 9f); lineTo(20.5f, 9f); moveTo(17f, 15f); lineTo(20.5f, 15f)
    }
}
