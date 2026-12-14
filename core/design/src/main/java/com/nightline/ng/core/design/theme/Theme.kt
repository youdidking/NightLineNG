package com.nightline.ng.core.design.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.unit.LayoutDirection

/** True when the user asked for reduced motion; animations check this. */
val LocalReducedMotion = staticCompositionLocalOf { false }

@Composable
fun NightLineTheme(
    themeStyle: AppThemeStyle = AppThemeStyle.CALM_DEFAULT,
    isRtl: Boolean = true,
    isPersian: Boolean = isRtl,
    reducedMotion: Boolean = false,
    content: @Composable () -> Unit
) {
    val scheme = when (themeStyle) {
        AppThemeStyle.CALM_DEFAULT -> CalmDefaultScheme
        AppThemeStyle.NIGHTLINE_PANEL -> NightLinePanelScheme
        AppThemeStyle.FRONTIER_DUSK -> FrontierDuskScheme
        AppThemeStyle.NEON_COAST -> NeonCoastScheme
        AppThemeStyle.NIGHTLINE_VINTAGE -> NightLineVintageScheme
        AppThemeStyle.MIDNIGHT_EMERALD -> MidnightEmeraldScheme
    }
    val statusColors = statusColorsFor(themeStyle)

    CompositionLocalProvider(
        LocalStatusColors provides statusColors,
        LocalReducedMotion provides reducedMotion,
        LocalLayoutDirection provides if (isRtl) LayoutDirection.Rtl else LayoutDirection.Ltr
    ) {
        MaterialTheme(
            colorScheme = scheme,
            typography = if (isPersian) NightLineTypography else EnglishTypography,
            content = content
        )
    }
}
