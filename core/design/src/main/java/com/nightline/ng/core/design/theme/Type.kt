package com.nightline.ng.core.design.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDirection
import androidx.compose.ui.unit.sp
import com.nightline.ng.core.design.R

val VazirmatnFamily = FontFamily(
    Font(R.font.vazirmatn_regular, FontWeight.Normal),
    Font(R.font.vazirmatn_medium, FontWeight.Medium),
    Font(R.font.vazirmatn_bold, FontWeight.Bold),
    Font(R.font.vazirmatn_extrabold, FontWeight.ExtraBold)
)

val JetBrainsMonoFamily = FontFamily(
    Font(R.font.jetbrains_mono_regular, FontWeight.Normal),
    Font(R.font.jetbrains_mono_semibold, FontWeight.SemiBold)
)

/**
 * Chakra Petch (SIL OFL-1.1): clipped-corner technical Latin, the same cut
 * geometry as the icon set. Static SemiBold/Bold files, so API 24 renders
 * the real weight instead of a variable font's default. Headings and the
 * wordmark only; long English text stays Vazirmatn, numbers stay mono.
 */
val ChakraPetchFamily = FontFamily(
    Font(R.font.chakra_petch_semibold, FontWeight.SemiBold),
    Font(R.font.chakra_petch_bold, FontWeight.Bold)
)

private fun faStyle(size: Int, line: Int, weight: FontWeight) = TextStyle(
    fontFamily = VazirmatnFamily,
    fontSize = size.sp,
    lineHeight = line.sp,
    fontWeight = weight,
    letterSpacing = 0.sp
)

val NightLineTypography = Typography(
    displayLarge = faStyle(44, 52, FontWeight.ExtraBold),
    displayMedium = faStyle(36, 44, FontWeight.ExtraBold),
    displaySmall = faStyle(32, 40, FontWeight.Bold),
    headlineLarge = faStyle(28, 36, FontWeight.ExtraBold),
    headlineMedium = faStyle(24, 32, FontWeight.Bold),
    headlineSmall = faStyle(20, 28, FontWeight.Bold),
    titleLarge = faStyle(18, 26, FontWeight.Bold),
    titleMedium = faStyle(16, 24, FontWeight.Bold),
    titleSmall = faStyle(14, 20, FontWeight.Bold),
    bodyLarge = faStyle(16, 26, FontWeight.Normal),
    bodyMedium = faStyle(14, 22, FontWeight.Normal),
    bodySmall = faStyle(12, 18, FontWeight.Normal),
    labelLarge = faStyle(14, 20, FontWeight.Bold),
    labelMedium = faStyle(12, 16, FontWeight.Bold),
    labelSmall = faStyle(11, 16, FontWeight.Medium)
)

private fun enTitle(size: Int, line: Int, weight: FontWeight) = TextStyle(
    fontFamily = ChakraPetchFamily,
    fontSize = size.sp,
    lineHeight = line.sp,
    fontWeight = weight,
    letterSpacing = 0.2.sp
)

/** English: Chakra Petch headings, the Persian scale's readable body. */
val EnglishTypography = Typography(
    displayLarge = enTitle(42, 50, FontWeight.Bold),
    displayMedium = enTitle(35, 43, FontWeight.Bold),
    displaySmall = enTitle(31, 39, FontWeight.Bold),
    headlineLarge = enTitle(27, 35, FontWeight.Bold),
    headlineMedium = enTitle(23, 31, FontWeight.Bold),
    headlineSmall = enTitle(20, 28, FontWeight.Bold),
    titleLarge = enTitle(18, 26, FontWeight.SemiBold),
    titleMedium = enTitle(16, 24, FontWeight.SemiBold),
    titleSmall = enTitle(14, 20, FontWeight.SemiBold),
    bodyLarge = NightLineTypography.bodyLarge,
    bodyMedium = NightLineTypography.bodyMedium,
    bodySmall = NightLineTypography.bodySmall,
    labelLarge = NightLineTypography.labelLarge,
    labelMedium = NightLineTypography.labelMedium,
    labelSmall = NightLineTypography.labelSmall
)

val MonoStyle = TextStyle(
    fontFamily = JetBrainsMonoFamily,
    fontSize = 13.sp,
    lineHeight = 19.sp,
    fontWeight = FontWeight.Normal,
    textDirection = TextDirection.Ltr
)

val MonoStatStyle = TextStyle(
    fontFamily = JetBrainsMonoFamily,
    fontSize = 18.sp,
    lineHeight = 24.sp,
    fontWeight = FontWeight.SemiBold,
    textDirection = TextDirection.Ltr
)

val MonoSmallStyle = TextStyle(
    fontFamily = JetBrainsMonoFamily,
    fontSize = 12.sp,
    lineHeight = 18.sp,
    fontWeight = FontWeight.Normal,
    textDirection = TextDirection.Ltr
)

/** Wordmark and short English headings, always LTR. */
val EnglishDisplayStyle = TextStyle(
    fontFamily = ChakraPetchFamily,
    fontSize = 34.sp,
    lineHeight = 40.sp,
    fontWeight = FontWeight.Bold,
    letterSpacing = 0.4.sp,
    textDirection = TextDirection.Ltr
)

val EnglishTitleStyle = TextStyle(
    fontFamily = ChakraPetchFamily,
    fontSize = 21.sp,
    lineHeight = 27.sp,
    fontWeight = FontWeight.Bold,
    letterSpacing = 0.4.sp,
    textDirection = TextDirection.Ltr
)
