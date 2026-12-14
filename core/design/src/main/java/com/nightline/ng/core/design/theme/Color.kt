package com.nightline.ng.core.design.theme

import androidx.compose.material3.ColorScheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

enum class AppThemeStyle(val titleFa: String, val titleEn: String) {
    CALM_DEFAULT("زمردی آرام (پیش‌فرض)", "Calm Emerald (Default)"),
    NIGHTLINE_PANEL("تم نایت لاین", "NightLine"),
    FRONTIER_DUSK("غروب مرزی", "Frontier Dusk"),
    NEON_COAST("ساحل نئونی", "Neon Coast"),
    NIGHTLINE_VINTAGE("وینتیج شبانه", "NightLine Vintage"),
    MIDNIGHT_EMERALD("زمرد نیمه‌شب", "Midnight Emerald")
}

data class StatusColors(
    val success: Color,
    val warning: Color
)

val LocalStatusColors = staticCompositionLocalOf {
    StatusColors(Color(0xFF5EEAD4), Color(0xFFFDE68A))
}

val CalmDefaultScheme: ColorScheme = darkColorScheme(
    primary = Color(0xFF4ADEB5), onPrimary = Color(0xFF00251A),
    secondary = Color(0xFF8EC5FF), onSecondary = Color(0xFF0A2740),
    background = Color(0xFF0B1014), onBackground = Color(0xFFEAF2F5),
    surface = Color(0xFF131C22), onSurface = Color(0xFFEAF2F5),
    surfaceVariant = Color(0xFF21313A), onSurfaceVariant = Color(0xFFD3E0E6),
    outline = Color(0xFF7E97A3), error = Color(0xFFFCA5A5),
    primaryContainer = Color(0xFF0A4D3A), onPrimaryContainer = Color(0xFFB9F5DC),
    secondaryContainer = Color(0xFF173A55), onSecondaryContainer = Color(0xFFD6EAFF),
    errorContainer = Color(0xFF5E1D1D), onErrorContainer = Color(0xFFFFDADA)
)

/**
 * The NightLine panel's default light newsprint theme, mapped onto the
 * existing NightLineNG tokens. Source tokens (src/ui/style.css, :root):
 * paper #EAE4D6, paper-2 #E0D9C8, paper-3 #D4CCB8, ink #15130F,
 * ink-soft #3D3830, ink-faint #746D5F, red #7C211A, ok #1F4D2B and
 * scan-warn #896116; #C9C1AD is the panel's figure-frame tone.
 *
 * Two mobile adaptations: the panel paints body and cards both paper and
 * separates them with a 1.5px ink rule and a hard offset shadow, which the
 * existing cards do not have, so background uses paper-2 and surface keeps
 * the exact paper. Ink-faint is kept for outlineVariant only (4.05:1 on
 * paper, below 4.5:1 for normal text); secondary text uses ink-soft
 * (9.17:1 on paper). Scan-warn is darkened from #896116 (4.38:1 on paper,
 * 3.94:1 on paper-2) to the nearest same-hue #7D5914 that reaches 4.5:1
 * on both (5.00:1 and 4.51:1). The secondary, tertiary and error
 * containers are 15% blends of ok, scan-warn and red into paper, because
 * the panel has no container tones; everything else is a source value.
 * The panel's square corners and hard shadows are not copied here: this
 * theme keeps the shared NL radius and spacing tokens.
 */
val NightLinePanelScheme: ColorScheme = lightColorScheme(
    primary = Color(0xFF15130F), onPrimary = Color(0xFFEAE4D6),
    primaryContainer = Color(0xFFD4CCB8), onPrimaryContainer = Color(0xFF15130F),
    inversePrimary = Color(0xFFEAE4D6),
    secondary = Color(0xFF1F4D2B), onSecondary = Color(0xFFEAE4D6),
    secondaryContainer = Color(0xFFCCCDBC), onSecondaryContainer = Color(0xFF1F4D2B),
    tertiary = Color(0xFF7D5914), onTertiary = Color(0xFFEAE4D6),
    tertiaryContainer = Color(0xFFDBD0B9), onTertiaryContainer = Color(0xFF3D3830),
    background = Color(0xFFE0D9C8), onBackground = Color(0xFF15130F),
    surface = Color(0xFFEAE4D6), onSurface = Color(0xFF15130F),
    surfaceVariant = Color(0xFFD4CCB8), onSurfaceVariant = Color(0xFF3D3830),
    surfaceTint = Color(0xFF15130F),
    inverseSurface = Color(0xFF15130F), inverseOnSurface = Color(0xFFEAE4D6),
    error = Color(0xFF7C211A), onError = Color(0xFFFFFFFF),
    errorContainer = Color(0xFFDAC7BA), onErrorContainer = Color(0xFF7C211A),
    outline = Color(0xFF15130F), outlineVariant = Color(0xFF746D5F),
    scrim = Color(0xFF15130F),
    surfaceBright = Color(0xFFEAE4D6), surfaceDim = Color(0xFFD4CCB8),
    surfaceContainerLowest = Color(0xFFEAE4D6),
    surfaceContainerLow = Color(0xFFEAE4D6),
    surfaceContainer = Color(0xFFE0D9C8),
    surfaceContainerHigh = Color(0xFFD4CCB8),
    surfaceContainerHighest = Color(0xFFC9C1AD)
)

val FrontierDuskScheme: ColorScheme = darkColorScheme(
    primary = Color(0xFFE8B36A), onPrimary = Color(0xFF2A1600),
    secondary = Color(0xFFC96F4A), onSecondary = Color(0xFF1F0D05),
    background = Color(0xFF17100B), onBackground = Color(0xFFF3E6D0),
    surface = Color(0xFF241810), onSurface = Color(0xFFF3E6D0),
    surfaceVariant = Color(0xFF3A2A1D), onSurfaceVariant = Color(0xFFE8D5B8),
    outline = Color(0xFFA98A6B), error = Color(0xFFFF9A8A),
    primaryContainer = Color(0xFF5A3A14), onPrimaryContainer = Color(0xFFFFE0B0),
    secondaryContainer = Color(0xFF5A2415), onSecondaryContainer = Color(0xFFFFD2C0),
    errorContainer = Color(0xFF5E1A12), onErrorContainer = Color(0xFFFFDAD2)
)

val NeonCoastScheme: ColorScheme = darkColorScheme(
    primary = Color(0xFFFF7AC8), onPrimary = Color(0xFF33001E),
    secondary = Color(0xFF5FE8E0), onSecondary = Color(0xFF002B29),
    background = Color(0xFF120A24), onBackground = Color(0xFFF6EFFF),
    surface = Color(0xFF1E1238), onSurface = Color(0xFFF6EFFF),
    surfaceVariant = Color(0xFF33205A), onSurfaceVariant = Color(0xFFE2D4FF),
    outline = Color(0xFFB09AD6), error = Color(0xFFFF9EBB),
    primaryContainer = Color(0xFF6B1047), onPrimaryContainer = Color(0xFFFFD9EC),
    secondaryContainer = Color(0xFF0A4A47), onSecondaryContainer = Color(0xFFC8FFFA),
    errorContainer = Color(0xFF66142B), onErrorContainer = Color(0xFFFFD9E2)
)

val NightLineVintageScheme: ColorScheme = darkColorScheme(
    primary = Color(0xFFD9B45B), onPrimary = Color(0xFF2B1E00),
    secondary = Color(0xFF9EC1B0), onSecondary = Color(0xFF0C241B),
    background = Color(0xFF141613), onBackground = Color(0xFFEDE8D8),
    surface = Color(0xFF1F211D), onSurface = Color(0xFFEDE8D8),
    surfaceVariant = Color(0xFF34372F), onSurfaceVariant = Color(0xFFDDD8C4),
    outline = Color(0xFFA8A58F), error = Color(0xFFFFA08F),
    primaryContainer = Color(0xFF4D3D10), onPrimaryContainer = Color(0xFFFFE9A8),
    secondaryContainer = Color(0xFF24473A), onSecondaryContainer = Color(0xFFD2EBDD),
    errorContainer = Color(0xFF5C2118), onErrorContainer = Color(0xFFFFDAD1)
)

val MidnightEmeraldScheme: ColorScheme = darkColorScheme(
    primary = Color(0xFF3FE0A5), onPrimary = Color(0xFF00251A),
    secondary = Color(0xFF7DD3FC), onSecondary = Color(0xFF082A3D),
    background = Color(0xFF07110F), onBackground = Color(0xFFE6F5EF),
    surface = Color(0xFF0E1D19), onSurface = Color(0xFFE6F5EF),
    surfaceVariant = Color(0xFF1D332D), onSurfaceVariant = Color(0xFFCDE8DD),
    outline = Color(0xFF7FA99B), error = Color(0xFFFCA5A5),
    primaryContainer = Color(0xFF0A4D36), onPrimaryContainer = Color(0xFFB9F5DC),
    secondaryContainer = Color(0xFF16425E), onSecondaryContainer = Color(0xFFD0EEFF),
    errorContainer = Color(0xFF5E1D1D), onErrorContainer = Color(0xFFFFDADA)
)

fun statusColorsFor(style: AppThemeStyle): StatusColors = when (style) {
    AppThemeStyle.CALM_DEFAULT -> StatusColors(Color(0xFF5EEAD4), Color(0xFFFDE68A))
    // Panel --ok as-is; warning is the readable #7D5914 (see scheme note).
    AppThemeStyle.NIGHTLINE_PANEL -> StatusColors(Color(0xFF1F4D2B), Color(0xFF7D5914))
    AppThemeStyle.FRONTIER_DUSK -> StatusColors(Color(0xFF8FD18B), Color(0xFFFFD166))
    AppThemeStyle.NEON_COAST -> StatusColors(Color(0xFF6FF2B6), Color(0xFFFFE066))
    AppThemeStyle.NIGHTLINE_VINTAGE -> StatusColors(Color(0xFF9BD69B), Color(0xFFFFD166))
    AppThemeStyle.MIDNIGHT_EMERALD -> StatusColors(Color(0xFF5EEAD4), Color(0xFFFDE68A))
}
