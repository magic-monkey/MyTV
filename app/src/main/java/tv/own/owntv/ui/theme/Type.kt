package tv.own.owntv.ui.theme

import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import androidx.tv.material3.Typography

/**
 * Typography tuned for the 10-foot TV experience: larger sizes and generous weights so text
 * stays legible from across the room. The selected family is supplied by [OwnTVTheme].
 *
 * Every slot is written out explicitly — none borrows TV Material's default size. The defaults were
 * the smallest text on screen (titleSmall drives the channel name, bodySmall the programme title on
 * the live rail), so they are also the slots that grew the most here. Line heights stay ~1.33x the
 * size because the rails and the EPG grid size their rows from the measured text height.
 */
fun ownTVTypography(fontFamily: FontFamily = FontFamily.SansSerif): Typography {
    fun slot(size: Int, line: Int, weight: FontWeight) = TextStyle(
        fontFamily = fontFamily,
        fontWeight = weight,
        fontSize = size.sp,
        lineHeight = line.sp,
    )

    return Typography(
        displayLarge = slot(44, 52, FontWeight.Bold),
        displayMedium = slot(40, 48, FontWeight.Bold),
        displaySmall = slot(36, 44, FontWeight.Bold),
        headlineLarge = slot(34, 42, FontWeight.Bold),
        headlineMedium = slot(30, 38, FontWeight.SemiBold),
        headlineSmall = slot(28, 35, FontWeight.SemiBold),
        titleLarge = slot(25, 32, FontWeight.SemiBold),
        titleMedium = slot(21, 28, FontWeight.SemiBold),
        // Channel name in the live rail, row titles everywhere.
        titleSmall = slot(18, 24, FontWeight.SemiBold),
        bodyLarge = slot(18, 25, FontWeight.Normal),
        bodyMedium = slot(16, 22, FontWeight.Normal),
        // Now/Next programme title under a channel name, and other secondary lines.
        bodySmall = slot(15, 20, FontWeight.Normal),
        labelLarge = slot(16, 21, FontWeight.SemiBold),
        labelMedium = slot(14, 19, FontWeight.Bold),
        labelSmall = slot(13, 18, FontWeight.Bold),
    )
}
