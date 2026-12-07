package com.junkfood.seal.ui.theme

import android.os.Build
import android.view.WindowInsetsController.APPEARANCE_LIGHT_NAVIGATION_BARS
import android.view.WindowInsetsController.APPEARANCE_LIGHT_STATUS_BARS
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.LocalTextStyle
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.text.style.LineBreak
import androidx.compose.ui.text.style.TextDirection
import com.google.android.material.color.MaterialColors
import com.junkfood.seal.ui.common.LocalFixedColorRoles

fun Color.applyOpacity(enabled: Boolean): Color {
    return if (enabled) this else this.copy(alpha = 0.62f)
}

@Composable
@ReadOnlyComposable
fun Color.harmonizeWith(other: Color) =
    Color(MaterialColors.harmonize(this.toArgb(), other.toArgb()))

@Composable
@ReadOnlyComposable
fun Color.harmonizeWithPrimary(): Color =
    this.harmonizeWith(other = MaterialTheme.colorScheme.primary)

/**
 * Lumìria theme.
 *
 * The app intentionally ignores the Material "monet" dynamic palette: the whole point of the
 * redesign is a consistent, native-feeling iOS 27 look (grouped backgrounds, inset cards,
 * system blue tint, liquid-glass bars).
 */
@Composable
fun SealTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    isHighContrastModeEnabled: Boolean = false,
    content: @Composable () -> Unit,
) {
    val view = LocalView.current

    LaunchedEffect(darkTheme) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
            val controller = view.windowInsetsController ?: return@LaunchedEffect
            val lightBars = APPEARANCE_LIGHT_STATUS_BARS or APPEARANCE_LIGHT_NAVIGATION_BARS
            if (darkTheme) {
                controller.setSystemBarsAppearance(0, lightBars)
            } else {
                controller.setSystemBarsAppearance(lightBars, lightBars)
            }
        }
    }

    val iosColors =
        (if (darkTheme) IosDarkColors else IosLightColors).run {
            if (isHighContrastModeEnabled && darkTheme)
                copy(
                    groupedBackground = Color.Black,
                    cardBackground = Color(0xFF141416),
                    elevatedBackground = Color(0xFF1F1F22),
                    separator = Color(0xFF6C6C70).copy(alpha = 0.7f),
                )
            else this
        }

    val colorScheme =
        (if (iosColors.isDark) IosDarkColorScheme else IosLightColorScheme).run {
            copy(
                background = Color.Transparent,
                surface = iosColors.cardBackground,
                surfaceContainer = iosColors.cardBackground,
                surfaceContainerLow = iosColors.cardBackground,
                surfaceContainerLowest = if (iosColors.isDark) Color.Black else iosColors.cardBackground,
                surfaceContainerHigh = iosColors.elevatedBackground,
                surfaceContainerHighest = iosColors.fillTertiary,
            )
        }

    val textStyle =
        LocalTextStyle.current.copy(
            lineBreak = LineBreak.Paragraph,
            textDirection = TextDirection.Content,
        )

    CompositionLocalProvider(
        LocalIosColors provides iosColors,
        LocalFixedColorRoles provides iosColors.fixedRoles,
        LocalTextStyle provides textStyle,
    ) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = Typography,
            shapes = Shapes,
            content = content,
        )
    }
}

@Composable
@Deprecated("Use SealTheme instead", replaceWith = ReplaceWith("SealTheme(content)"))
fun PreviewThemeLight(content: @Composable () -> Unit) {
    SealTheme(darkTheme = false, content = content)
}
