@file:OptIn(ExperimentalTextApi::class)

package com.junkfood.seal.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.ExperimentalTextApi
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.LineBreak
import androidx.compose.ui.text.style.TextDirection
import androidx.compose.ui.unit.sp
import com.junkfood.seal.R

/**
 * Inter is the closest freely licensed cousin of SF Pro: same humanist-grotesque skeleton,
 * tight apertures and a wide weight range. Combined with the iOS metrics below it gives the
 * whole app the "system font" feel of an iPhone.
 */
val IosFontFamily =
    FontFamily(
        Font(R.font.inter_light, FontWeight.Light),
        Font(R.font.inter_regular, FontWeight.Normal),
        Font(R.font.inter_medium, FontWeight.Medium),
        Font(R.font.inter_semibold, FontWeight.SemiBold),
        Font(R.font.inter_bold, FontWeight.Bold),
    )

/** iOS text styles, from "Large Title" down to "Caption 2". */
object IosType {
    val LargeTitle =
        TextStyle(
            fontFamily = IosFontFamily,
            fontWeight = FontWeight.Bold,
            fontSize = 34.sp,
            lineHeight = 41.sp,
            letterSpacing = (-0.6).sp,
        )
    val Title1 =
        TextStyle(
            fontFamily = IosFontFamily,
            fontWeight = FontWeight.Bold,
            fontSize = 28.sp,
            lineHeight = 34.sp,
            letterSpacing = (-0.5).sp,
        )
    val Title2 =
        TextStyle(
            fontFamily = IosFontFamily,
            fontWeight = FontWeight.Bold,
            fontSize = 22.sp,
            lineHeight = 28.sp,
            letterSpacing = (-0.35).sp,
        )
    val Title3 =
        TextStyle(
            fontFamily = IosFontFamily,
            fontWeight = FontWeight.SemiBold,
            fontSize = 20.sp,
            lineHeight = 25.sp,
            letterSpacing = (-0.25).sp,
        )
    val Headline =
        TextStyle(
            fontFamily = IosFontFamily,
            fontWeight = FontWeight.SemiBold,
            fontSize = 17.sp,
            lineHeight = 22.sp,
            letterSpacing = (-0.3).sp,
        )
    val Body =
        TextStyle(
            fontFamily = IosFontFamily,
            fontWeight = FontWeight.Normal,
            fontSize = 17.sp,
            lineHeight = 23.sp,
            letterSpacing = (-0.3).sp,
        )
    val Callout =
        TextStyle(
            fontFamily = IosFontFamily,
            fontWeight = FontWeight.Normal,
            fontSize = 16.sp,
            lineHeight = 21.sp,
            letterSpacing = (-0.25).sp,
        )
    val Subheadline =
        TextStyle(
            fontFamily = IosFontFamily,
            fontWeight = FontWeight.Normal,
            fontSize = 15.sp,
            lineHeight = 20.sp,
            letterSpacing = (-0.2).sp,
        )
    val Footnote =
        TextStyle(
            fontFamily = IosFontFamily,
            fontWeight = FontWeight.Normal,
            fontSize = 13.sp,
            lineHeight = 18.sp,
            letterSpacing = (-0.05).sp,
        )
    val Caption1 =
        TextStyle(
            fontFamily = IosFontFamily,
            fontWeight = FontWeight.Normal,
            fontSize = 12.sp,
            lineHeight = 16.sp,
            letterSpacing = 0.sp,
        )
    val Caption2 =
        TextStyle(
            fontFamily = IosFontFamily,
            fontWeight = FontWeight.Medium,
            fontSize = 11.sp,
            lineHeight = 13.sp,
            letterSpacing = 0.06.sp,
        )
}

val Typography =
    Typography(
        displayLarge = IosType.LargeTitle.applyLinebreak().applyTextDirection(),
        displayMedium = IosType.Title1.applyLinebreak().applyTextDirection(),
        displaySmall = IosType.Title2.applyLinebreak().applyTextDirection(),
        headlineLarge = IosType.Title1.applyLinebreak().applyTextDirection(),
        headlineMedium = IosType.Title2.applyLinebreak().applyTextDirection(),
        headlineSmall = IosType.Title3.applyLinebreak().applyTextDirection(),
        titleLarge = IosType.Headline.applyTextDirection(),
        titleMedium = IosType.Callout.copy(fontWeight = FontWeight.Medium).applyTextDirection(),
        titleSmall = IosType.Subheadline.copy(fontWeight = FontWeight.Medium).applyTextDirection(),
        bodyLarge = IosType.Body.applyLinebreak().applyTextDirection(),
        bodyMedium = IosType.Subheadline.applyLinebreak().applyTextDirection(),
        bodySmall = IosType.Footnote.applyLinebreak().applyTextDirection(),
        labelLarge = IosType.Subheadline.copy(fontWeight = FontWeight.SemiBold).applyTextDirection(),
        labelMedium = IosType.Caption1.copy(fontWeight = FontWeight.Medium).applyTextDirection(),
        labelSmall = IosType.Caption2.applyTextDirection(),
    )

private fun TextStyle.applyLinebreak(): TextStyle = this.copy(lineBreak = LineBreak.Paragraph)

private fun TextStyle.applyTextDirection(): TextStyle =
    this.copy(textDirection = TextDirection.Content)
