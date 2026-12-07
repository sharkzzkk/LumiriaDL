package com.junkfood.seal.ui.theme

import androidx.compose.material3.ColorScheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

/**
 * Semantic palette modelled on the iOS system colors ("systemGroupedBackground",
 * "secondarySystemGroupedBackground", "label", "separator", "systemBlue", ...).
 *
 * Everything is tuned so that the app reads like a native iOS 27 app: grouped backgrounds,
 * inset cards, hairline separators and a single vivid blue tint.
 */
@Immutable
data class IosColors(
    val isDark: Boolean,
    // Backgrounds
    val groupedBackground: Color,
    val cardBackground: Color,
    val elevatedBackground: Color,
    val fill: Color,
    val fillSecondary: Color,
    val fillTertiary: Color,
    // Labels
    val label: Color,
    val secondaryLabel: Color,
    val tertiaryLabel: Color,
    val quaternaryLabel: Color,
    // Separators & borders
    val separator: Color,
    val separatorOpaque: Color,
    val border: Color,
    // Tints
    val tint: Color,
    val onTint: Color,
    val tintSoft: Color,
    // Glass
    val glass: Color,
    val glassStrong: Color,
    val glassBorder: Color,
    val glassHighlight: Color,
    val scrim: Color,
    // System colors
    val red: Color,
    val orange: Color,
    val yellow: Color,
    val green: Color,
    val mint: Color,
    val teal: Color,
    val cyan: Color,
    val blue: Color,
    val indigo: Color,
    val purple: Color,
    val pink: Color,
    val brown: Color,
    val gray: Color,
) {
    /** Palette used for the little rounded icon tiles of the Settings screen. */
    val iconTileColors: List<Color>
        get() = listOf(blue, green, orange, purple, pink, teal, indigo, yellow, gray, red)

    val fixedRoles: FixedColorRoles
        get() =
            FixedColorRoles(
                primaryFixed = tint,
                primaryFixedDim = tint,
                onPrimaryFixed = onTint,
                onPrimaryFixedVariant = tint,
                secondaryFixed = cardBackground,
                secondaryFixedDim = tint,
                onSecondaryFixed = tint,
                onSecondaryFixedVariant = secondaryLabel,
                tertiaryFixed = tint,
                tertiaryFixedDim = tint,
                onTertiaryFixed = onTint,
                onTertiaryFixedVariant = onTint,
            )
}

val IosLightColors =
    IosColors(
        isDark = false,
        groupedBackground = Color(0xFFF2F2F7),
        cardBackground = Color(0xFFFFFFFF),
        elevatedBackground = Color(0xFFFFFFFF),
        fill = Color(0xFFE9E9EF),
        fillSecondary = Color(0xFFF2F2F7),
        fillTertiary = Color(0xFFE5E5EA),
        label = Color(0xFF000000),
        secondaryLabel = Color(0xFF6C6C70),
        tertiaryLabel = Color(0xFF9A9AA0),
        quaternaryLabel = Color(0xFFC4C4C8),
        separator = Color(0xFF3C3C43).copy(alpha = 0.18f),
        separatorOpaque = Color(0xFFC6C6C8),
        border = Color(0xFF000000).copy(alpha = 0.05f),
        tint = Color(0xFF007AFF),
        onTint = Color(0xFFFFFFFF),
        tintSoft = Color(0xFF007AFF).copy(alpha = 0.12f),
        glass = Color(0xFFFFFFFF).copy(alpha = 0.56f),
        glassStrong = Color(0xFFFFFFFF).copy(alpha = 0.78f),
        glassBorder = Color(0xFFFFFFFF).copy(alpha = 0.75f),
        glassHighlight = Color(0xFFFFFFFF).copy(alpha = 0.9f),
        scrim = Color(0xFF000000).copy(alpha = 0.18f),
        red = Color(0xFFFF3B30),
        orange = Color(0xFFFF9500),
        yellow = Color(0xFFFFCC00),
        green = Color(0xFF34C759),
        mint = Color(0xFF00C7BE),
        teal = Color(0xFF30B0C7),
        cyan = Color(0xFF32ADE6),
        blue = Color(0xFF007AFF),
        indigo = Color(0xFF5856D6),
        purple = Color(0xFFAF52DE),
        pink = Color(0xFFFF2D55),
        brown = Color(0xFFA2845E),
        gray = Color(0xFF8E8E93),
    )

val IosDarkColors =
    IosColors(
        isDark = true,
        groupedBackground = Color(0xFF000000),
        cardBackground = Color(0xFF1C1C1E),
        elevatedBackground = Color(0xFF2C2C2E),
        fill = Color(0xFF2C2C2E),
        fillSecondary = Color(0xFF1C1C1E),
        fillTertiary = Color(0xFF3A3A3C),
        label = Color(0xFFFFFFFF),
        secondaryLabel = Color(0xFFAEAEB2),
        tertiaryLabel = Color(0xFF8E8E93),
        quaternaryLabel = Color(0xFF5A5A5E),
        separator = Color(0xFF545458).copy(alpha = 0.55f),
        separatorOpaque = Color(0xFF38383A),
        border = Color(0xFFFFFFFF).copy(alpha = 0.08f),
        tint = Color(0xFF0A84FF),
        onTint = Color(0xFFFFFFFF),
        tintSoft = Color(0xFF0A84FF).copy(alpha = 0.22f),
        glass = Color(0xFF1C1C1E).copy(alpha = 0.48f),
        glassStrong = Color(0xFF1C1C1E).copy(alpha = 0.74f),
        glassBorder = Color(0xFFFFFFFF).copy(alpha = 0.12f),
        glassHighlight = Color(0xFFFFFFFF).copy(alpha = 0.10f),
        scrim = Color(0xFF000000).copy(alpha = 0.5f),
        red = Color(0xFFFF453A),
        orange = Color(0xFFFF9F0A),
        yellow = Color(0xFFFFD60A),
        green = Color(0xFF30D158),
        mint = Color(0xFF63E6E2),
        teal = Color(0xFF40C8E0),
        cyan = Color(0xFF64D2FF),
        blue = Color(0xFF0A84FF),
        indigo = Color(0xFF5E5CE6),
        purple = Color(0xFFBF5AF2),
        pink = Color(0xFFFF375F),
        brown = Color(0xFFAC8E68),
        gray = Color(0xFF8E8E93),
    )

val LocalIosColors = staticCompositionLocalOf { IosLightColors }

val IosLightColorScheme: ColorScheme =
    lightColorScheme(
        primary = IosLightColors.tint,
        onPrimary = IosLightColors.onTint,
        primaryContainer = Color(0xFFE3F0FF),
        onPrimaryContainer = Color(0xFF004A99),
        inversePrimary = Color(0xFF7FB6FF),
        secondary = Color(0xFF8E8E93),
        onSecondary = Color(0xFFFFFFFF),
        secondaryContainer = Color(0xFFE5E5EA),
        onSecondaryContainer = Color(0xFF1C1C1E),
        tertiary = IosLightColors.tint,
        onTertiary = Color(0xFFFFFFFF),
        tertiaryContainer = Color(0xFFE9E9EF),
        onTertiaryContainer = Color(0xFF000000),
        background = IosLightColors.groupedBackground,
        onBackground = IosLightColors.label,
        surface = IosLightColors.cardBackground,
        onSurface = IosLightColors.label,
        surfaceVariant = IosLightColors.fill,
        onSurfaceVariant = IosLightColors.secondaryLabel,
        surfaceTint = Color.Transparent,
        inverseSurface = Color(0xFF1C1C1E),
        inverseOnSurface = Color(0xFFF2F2F7),
        error = IosLightColors.red,
        onError = Color(0xFFFFFFFF),
        errorContainer = Color(0xFFFFE5E3),
        onErrorContainer = Color(0xFF8E0F0A),
        outline = IosLightColors.separatorOpaque,
        outlineVariant = Color(0xFFE5E5EA),
        scrim = Color(0xFF000000),
        surfaceBright = Color(0xFFFFFFFF),
        surfaceDim = Color(0xFFE5E5EA),
        surfaceContainer = Color(0xFFFFFFFF),
        surfaceContainerHigh = Color(0xFFF2F2F7),
        surfaceContainerHighest = Color(0xFFE5E5EA),
        surfaceContainerLow = Color(0xFFFFFFFF),
        surfaceContainerLowest = Color(0xFFFFFFFF),
    )

val IosDarkColorScheme: ColorScheme =
    darkColorScheme(
        primary = IosDarkColors.tint,
        onPrimary = IosDarkColors.onTint,
        primaryContainer = Color(0xFF0A3A66),
        onPrimaryContainer = Color(0xFF9CCBFF),
        inversePrimary = Color(0xFF007AFF),
        secondary = Color(0xFF8E8E93),
        onSecondary = Color(0xFFFFFFFF),
        secondaryContainer = Color(0xFF2C2C2E),
        onSecondaryContainer = Color(0xFFFFFFFF),
        tertiary = IosDarkColors.tint,
        onTertiary = Color(0xFFFFFFFF),
        tertiaryContainer = Color(0xFF2C2C2E),
        onTertiaryContainer = Color(0xFFFFFFFF),
        background = IosDarkColors.groupedBackground,
        onBackground = IosDarkColors.label,
        surface = IosDarkColors.cardBackground,
        onSurface = IosDarkColors.label,
        surfaceVariant = IosDarkColors.fill,
        onSurfaceVariant = IosDarkColors.secondaryLabel,
        surfaceTint = Color.Transparent,
        inverseSurface = Color(0xFFF2F2F7),
        inverseOnSurface = Color(0xFF1C1C1E),
        error = IosDarkColors.red,
        onError = Color(0xFFFFFFFF),
        errorContainer = Color(0xFF5A1A16),
        onErrorContainer = Color(0xFFFFB4AB),
        outline = IosDarkColors.separatorOpaque,
        outlineVariant = Color(0xFF38383A),
        scrim = Color(0xFF000000),
        surfaceBright = Color(0xFF2C2C2E),
        surfaceDim = Color(0xFF000000),
        surfaceContainer = Color(0xFF1C1C1E),
        surfaceContainerHigh = Color(0xFF2C2C2E),
        surfaceContainerHighest = Color(0xFF3A3A3C),
        surfaceContainerLow = Color(0xFF1C1C1E),
        surfaceContainerLowest = Color(0xFF000000),
    )

/** Convenience accessor: `IosTheme.colors.tint` */
object IosTheme {
    val colors: IosColors
        @androidx.compose.runtime.Composable
        @androidx.compose.runtime.ReadOnlyComposable
        get() = LocalIosColors.current
}
