package com.nightline.ng.core.design.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.animateContentSize
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.nightline.ng.core.design.theme.LocalReducedMotion
import com.nightline.ng.core.design.theme.LocalStatusColors
import com.nightline.ng.core.design.theme.MonoSmallStyle
import com.nightline.ng.core.design.theme.MonoStyle
import com.nightline.ng.core.design.theme.NL
import kotlin.math.max

enum class LinkButtonState { OFF, CONNECTING, ON, ERROR }

@Composable
fun NLCard(
    modifier: Modifier = Modifier,
    title: String? = null,
    subtitle: String? = null,
    onClick: (() -> Unit)? = null,
    content: @Composable ColumnScope.() -> Unit
) {
    val border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.18f))
    val cardModifier = if (LocalReducedMotion.current) modifier else modifier.animateContentSize(tween(NL.animState))
    val shape = RoundedCornerShape(NL.cardRadius)
    if (onClick != null) {
        Surface(
            onClick = onClick,
            modifier = cardModifier.fillMaxWidth(),
            shape = shape,
            color = MaterialTheme.colorScheme.surface,
            border = border,
            tonalElevation = 0.dp
        ) {
            NLCardInner(title, subtitle, content)
        }
    } else {
        Surface(
            modifier = cardModifier.fillMaxWidth(),
            shape = shape,
            color = MaterialTheme.colorScheme.surface,
            border = border,
            tonalElevation = 0.dp
        ) {
            NLCardInner(title, subtitle, content)
        }
    }
}

@Composable
private fun NLCardInner(
    title: String?,
    subtitle: String?,
    content: @Composable ColumnScope.() -> Unit
) {
    Column(modifier = Modifier.padding(NL.space16)) {
        if (title != null) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurface,
                maxLines = 1,
                softWrap = false,
                overflow = TextOverflow.Ellipsis
            )
            if (subtitle != null) {
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1,
                    softWrap = false,
                    overflow = TextOverflow.Ellipsis
                )
            }
            Spacer(modifier = Modifier.height(NL.space12))
        }
        content()
    }
}

@Composable
fun ConnectButton(
    state: LinkButtonState,
    description: String,
    reducedMotion: Boolean = false,
    onClick: () -> Unit
) {
    val cs = MaterialTheme.colorScheme
    val targetBg = when (state) {
        LinkButtonState.ON -> cs.primary
        LinkButtonState.ERROR -> cs.errorContainer
        LinkButtonState.CONNECTING -> cs.primaryContainer
        LinkButtonState.OFF -> cs.surfaceVariant
    }
    val bg by animateColorAsState(targetBg, tween(NL.animState), label = "connectBg")
    val interaction = remember { MutableInteractionSource() }
    val pressed by interaction.collectIsPressedAsState()
    val scale by animateFloatAsState(
        targetValue = when {
            pressed && !reducedMotion -> 0.94f
            state == LinkButtonState.ON -> 1f
            else -> 0.98f
        },
        animationSpec = if (reducedMotion) tween(0) else spring(0.55f, 220f),
        label = "connectScale"
    )

    Box(
        modifier = Modifier
            .size(NL.connectRing)
            .semantics { contentDescription = description },
        contentAlignment = Alignment.Center
    ) {
        // Original NightLine halo: two quiet rings whose colour follows the
        // real service state. Only CONNECTING pulses; ON is steady, OFF and
        // ERROR never pretend work is happening.
        val haloColor = when (state) {
            LinkButtonState.ON -> cs.primary
            LinkButtonState.CONNECTING -> cs.primary
            LinkButtonState.ERROR -> cs.error
            LinkButtonState.OFF -> cs.outline
        }
        Surface(
            shape = CircleShape,
            color = haloColor.copy(alpha = if (state == LinkButtonState.ON) 0.10f else 0.05f),
            border = BorderStroke(1.dp, haloColor.copy(alpha = 0.28f)),
            modifier = Modifier.size(NL.connectRing)
        ) {}
        if (state == LinkButtonState.CONNECTING && !reducedMotion) {
            val transition = rememberInfiniteTransition(label = "connectPulse")
            val pulse by transition.animateFloat(
                initialValue = 0.92f,
                targetValue = 1.04f,
                animationSpec = infiniteRepeatable(tween(900), RepeatMode.Reverse),
                label = "connectPulseScale"
            )
            Surface(
                shape = CircleShape,
                color = cs.primary.copy(alpha = 0.08f),
                border = BorderStroke(2.dp, cs.primary.copy(alpha = 0.45f)),
                modifier = Modifier.size(NL.connectRing).graphicsLayer { scaleX = pulse; scaleY = pulse }
            ) {}
            CircularProgressIndicator(
                modifier = Modifier.size(168.dp),
                strokeWidth = 3.dp,
                color = cs.primary
            )
        }
        Surface(
            onClick = onClick,
            interactionSource = interaction,
            shape = CircleShape,
            color = bg,
            border = BorderStroke(1.5.dp, cs.outline.copy(alpha = 0.25f)),
            modifier = Modifier
                .size(NL.connectSize)
                .graphicsLayer { scaleX = scale; scaleY = scale }
        ) {
            Box(contentAlignment = Alignment.Center) {
                Icon(
                    imageVector = if (state == LinkButtonState.ERROR) NLIcons.Warning else NLIcons.Power,
                    contentDescription = null,
                    modifier = Modifier.size(44.dp),
                    tint = when (state) {
                        LinkButtonState.ON -> cs.onPrimary
                        LinkButtonState.ERROR -> cs.onErrorContainer
                        else -> cs.onSurface
                    }
                )
            }
        }
    }
}

@Composable
fun PingChip(
    ms: Int?,
    modifier: Modifier = Modifier
) {
    val cs = MaterialTheme.colorScheme
    val st = LocalStatusColors.current
    val (label, color) = when {
        ms == null -> "—" to cs.onSurfaceVariant
        ms < 0 -> "Err" to cs.error
        ms < 100 -> "$ms ms" to st.success
        ms <= 250 -> "$ms ms" to st.warning
        else -> "$ms ms" to cs.error
    }
    Surface(
        modifier = modifier,
        shape = CircleShape,
        color = color.copy(alpha = 0.14f)
    ) {
        Text(
            text = label,
            style = MonoStyle,
            color = color,
            maxLines = 1,
            softWrap = false,
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
        )
    }
}

@Composable
fun TrafficGraph(
    downSamples: List<Long>,
    upSamples: List<Long>,
    currentDownBps: Long,
    currentUpBps: Long,
    modifier: Modifier = Modifier
) {
    val downColor = MaterialTheme.colorScheme.primary
    val upColor = MaterialTheme.colorScheme.secondary
    val linePath = remember { Path() }
    val upPath = remember { Path() }
    val fillPath = remember { Path() }
    val reducedMotion = LocalReducedMotion.current
    val targetMax = max(downSamples.maxOrNull() ?: 1L, upSamples.maxOrNull() ?: 1L)
        .coerceAtLeast(1024L).toFloat()
    val animatedMax by animateFloatAsState(
        targetValue = targetMax,
        animationSpec = if (reducedMotion) tween(0) else tween(450),
        label = "trafficScale"
    )

    Column(modifier = modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text("↓ ${formatSpeed(currentDownBps)}", style = MonoSmallStyle, color = downColor)
            Text("↑ ${formatSpeed(currentUpBps)}", style = MonoSmallStyle, color = upColor)
        }
        Spacer(modifier = Modifier.height(NL.space8))
        Canvas(
            modifier = Modifier
                .fillMaxWidth()
                .height(NL.graphHeight)
        ) {
            if (downSamples.size < 2) return@Canvas
            val maxVal = animatedMax.coerceAtLeast(1024f)
            val stepX = size.width / (downSamples.size - 1)
            val padY = 4.dp.toPx()
            val usableH = size.height - padY * 2

            linePath.reset()
            fillPath.reset()
            downSamples.forEachIndexed { idx, value ->
                val x = idx * stepX
                val y = size.height - padY - (value / maxVal) * usableH
                if (idx == 0) linePath.moveTo(x, y) else linePath.lineTo(x, y)
            }
            fillPath.addPath(linePath)
            fillPath.lineTo(size.width, size.height)
            fillPath.lineTo(0f, size.height)
            fillPath.close()

            drawPath(
                path = fillPath,
                brush = Brush.verticalGradient(listOf(downColor.copy(alpha = 0.30f), downColor.copy(alpha = 0f)))
            )
            drawPath(
                path = linePath,
                color = downColor,
                style = Stroke(width = 2.dp.toPx(), cap = StrokeCap.Round)
            )
            if (upSamples.size >= 2) {
                upPath.reset()
                val upStepX = size.width / (upSamples.size - 1)
                upSamples.forEachIndexed { idx, value ->
                    val x = idx * upStepX
                    val y = size.height - padY - (value / maxVal) * usableH
                    if (idx == 0) upPath.moveTo(x, y) else upPath.lineTo(x, y)
                }
                drawPath(
                    path = upPath,
                    color = upColor,
                    style = Stroke(width = 2.dp.toPx(), cap = StrokeCap.Round)
                )
            }
        }
    }
}

fun formatBytes(bytes: Long): String {
    if (bytes < 1024) return "$bytes B"
    val kb = bytes / 1024.0
    if (kb < 1024) return String.format("%.1f KB", kb)
    val mb = kb / 1024.0
    if (mb < 1024) return String.format("%.2f MB", mb)
    return String.format("%.2f GB", mb / 1024.0)
}

fun formatSpeed(bps: Long): String = "${formatBytes(bps)}/s"
