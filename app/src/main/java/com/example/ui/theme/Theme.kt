package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.dp

private val LightColorScheme = lightColorScheme(
    primary = TealPrimary,
    onPrimary = OnTealPrimary,
    primaryContainer = TealContainer,
    onPrimaryContainer = OnTealContainer,
    secondary = CoralSecondary,
    onSecondary = OnCoralSecondary,
    secondaryContainer = CoralContainer,
    onSecondaryContainer = OnCoralContainer,
    tertiary = JadeTertiary,
    onTertiary = OnJadeTertiary,
    tertiaryContainer = JadeContainer,
    onTertiaryContainer = OnJadeContainer,
    background = CanvasLight,
    onBackground = InkLight,
    surface = CardLight,
    onSurface = InkLight,
    surfaceVariant = SurfaceVariantLight,
    onSurfaceVariant = InkMutedLight,
    surfaceContainerLowest = CardLight,
    surfaceContainerLow = SurfaceLowLight,
    surfaceContainer = SurfaceVariantLight,
    surfaceContainerHigh = SurfaceHighLight,
    surfaceContainerHighest = OutlineVariantLight,
    outline = OutlineLight,
    outlineVariant = OutlineVariantLight,
    error = GentleError,
    onError = Color.White,
    errorContainer = GentleErrorContainer,
    onErrorContainer = OnGentleErrorContainer,
)

private val DarkColorScheme = darkColorScheme(
    primary = DarkTealPrimary,
    onPrimary = DarkOnTealPrimary,
    primaryContainer = DarkTealContainer,
    onPrimaryContainer = DarkOnTealContainer,
    secondary = DarkCoralSecondary,
    onSecondary = DarkOnCoralSecondary,
    secondaryContainer = DarkCoralContainer,
    onSecondaryContainer = DarkOnCoralContainer,
    tertiary = DarkJadeTertiary,
    onTertiary = DarkOnJadeTertiary,
    tertiaryContainer = DarkJadeContainer,
    onTertiaryContainer = DarkOnJadeContainer,
    background = CanvasDark,
    onBackground = InkDark,
    surface = CardDark,
    onSurface = InkDark,
    surfaceVariant = SurfaceVariantDark,
    onSurfaceVariant = InkMutedDark,
    surfaceContainerLowest = CanvasDark,
    surfaceContainerLow = SurfaceLowDark,
    surfaceContainer = CardDark,
    surfaceContainerHigh = SurfaceVariantDark,
    surfaceContainerHighest = SurfaceHighDark,
    outline = OutlineDark,
    outlineVariant = OutlineVariantDark,
    error = DarkError,
    onError = DarkErrorContainer,
    errorContainer = DarkErrorContainer,
    onErrorContainer = DarkOnErrorContainer,
)

val AppShapes = Shapes(
    small = RoundedCornerShape(12.dp),
    medium = RoundedCornerShape(18.dp),
    large = RoundedCornerShape(24.dp),
    extraLarge = RoundedCornerShape(30.dp),
)

@Immutable
data class StudySemanticColors(
    val success: Color,
    val successContainer: Color,
    val warning: Color,
    val warningContainer: Color,
    val indigo: Color,
    val indigoContainer: Color,
    val onIndigoContainer: Color,
    val streak: Color,
    val gold: Color,
    val heroGradient: Brush,
    val accentGradient: Brush,
    val cardGlowGradient: Brush,
    val indigoGradient: Brush,
    val isDark: Boolean,
)

val LocalStudyColors = staticCompositionLocalOf {
    StudySemanticColors(
        success = SuccessJadeLight,
        successContainer = JadeContainer,
        warning = WarningGoldLight,
        warningContainer = CoralContainer,
        indigo = IndigoAccent,
        indigoContainer = IndigoContainer,
        onIndigoContainer = OnIndigoContainer,
        streak = StreakFlame,
        gold = GoldBadge,
        heroGradient = Brush.linearGradient(listOf(TealDeep, TealPrimary, TealPrimaryBright)),
        accentGradient = Brush.linearGradient(listOf(CoralSecondary, PeachGlow)),
        cardGlowGradient = Brush.linearGradient(listOf(TealContainer, IndigoContainer)),
        indigoGradient = Brush.linearGradient(listOf(IndigoAccent, TealPrimary)),
        isDark = false,
    )
}

enum class ThemeMode(val label: String) {
    SYSTEM("Sistem"),
    LIGHT("Açık"),
    DARK("Karanlık"),
}

enum class FontScaleOption(val label: String, val multiplier: Float) {
    NORMAL("Normal", 1.0f),
    LARGE("Büyük", 1.12f),
    XLARGE("Çok Büyük", 1.24f),
}

@Composable
fun SifirdanMatTheme(
    themeMode: ThemeMode = ThemeMode.SYSTEM,
    fontScaleOption: FontScaleOption = FontScaleOption.NORMAL,
    content: @Composable () -> Unit,
) {
    val useDarkTheme = when (themeMode) {
        ThemeMode.SYSTEM -> isSystemInDarkTheme()
        ThemeMode.LIGHT -> false
        ThemeMode.DARK -> true
    }

    val colorScheme = if (useDarkTheme) DarkColorScheme else LightColorScheme
    val semanticColors = if (useDarkTheme) {
        StudySemanticColors(
            success = SuccessJadeDark,
            successContainer = DarkJadeContainer,
            warning = WarningGoldDark,
            warningContainer = DarkCoralContainer,
            indigo = DarkIndigoAccent,
            indigoContainer = DarkIndigoContainer,
            onIndigoContainer = DarkOnIndigoContainer,
            streak = StreakFlame,
            gold = GoldBadge,
            heroGradient = Brush.linearGradient(listOf(Color(0xFF0A2E35), Color(0xFF0F4C54), Color(0xFF1D6B68))),
            accentGradient = Brush.linearGradient(listOf(Color(0xFFD9693E), Color(0xFFF3A15D))),
            cardGlowGradient = Brush.linearGradient(listOf(DarkTealContainer, DarkIndigoContainer)),
            indigoGradient = Brush.linearGradient(listOf(Color(0xFF28346F), Color(0xFF124F56))),
            isDark = true,
        )
    } else {
        StudySemanticColors(
            success = SuccessJadeLight,
            successContainer = JadeContainer,
            warning = WarningGoldLight,
            warningContainer = CoralContainer,
            indigo = IndigoAccent,
            indigoContainer = IndigoContainer,
            onIndigoContainer = OnIndigoContainer,
            streak = StreakFlame,
            gold = GoldBadge,
            heroGradient = Brush.linearGradient(listOf(TealDeep, TealPrimary, TealPrimaryBright)),
            accentGradient = Brush.linearGradient(listOf(CoralSecondary, PeachGlow)),
            cardGlowGradient = Brush.linearGradient(listOf(TealContainer, IndigoContainer)),
            indigoGradient = Brush.linearGradient(listOf(IndigoAccent, TealPrimary)),
            isDark = false,
        )
    }

    val currentDensity = LocalDensity.current
    val scaledDensity = Density(
        density = currentDensity.density,
        fontScale = (currentDensity.fontScale * fontScaleOption.multiplier).coerceIn(0.85f, 1.6f)
    )

    CompositionLocalProvider(
        LocalStudyColors provides semanticColors,
        LocalDensity provides scaledDensity,
    ) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = AppTypography,
            shapes = AppShapes,
            content = content,
        )
    }
}
