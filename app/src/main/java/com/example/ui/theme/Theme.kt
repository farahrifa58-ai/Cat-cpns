package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

@Immutable
data class NeuColors(
    val background: Color,
    val surface: Color,
    val elevated: Color,
    val lightShadow: Color,
    val darkShadow: Color,
    val insetShadow: Color,
    val success: Color,
    val successSoft: Color,
    val doubtful: Color,
    val doubtfulSoft: Color,
    val danger: Color,
    val dangerSoft: Color,
    val textMuted: Color,
    val twkAccent: Color,
    val twkSoft: Color,
    val tiuAccent: Color,
    val tiuSoft: Color,
    val tkpAccent: Color,
    val tkpSoft: Color
)

private val LightNeuColors = NeuColors(
    background = NeuBgLight,
    surface = NeuSurfaceLight,
    elevated = NeuElevatedLight,
    lightShadow = NeuHighlightLight,
    darkShadow = NeuShadowDarkLight,
    insetShadow = NeuInsetDarkLight,
    success = TealSuccess,
    successSoft = TealSuccessSoft,
    doubtful = AmberDoubtful,
    doubtfulSoft = AmberDoubtfulSoft,
    danger = CoralDanger,
    dangerSoft = CoralDangerSoft,
    textMuted = TextMutedLight,
    twkAccent = TwkAccent,
    twkSoft = TwkSoft,
    tiuAccent = TiuAccent,
    tiuSoft = TiuSoft,
    tkpAccent = TkpAccent,
    tkpSoft = TkpSoft
)

private val DarkNeuColors = NeuColors(
    background = NeuBgDark,
    surface = NeuSurfaceDark,
    elevated = NeuElevatedDark,
    lightShadow = NeuHighlightDark,
    darkShadow = NeuShadowDarkDark,
    insetShadow = NeuInsetDarkDark,
    success = TealSuccessDark,
    successSoft = TealSuccessSoftDark,
    doubtful = AmberDoubtfulDark,
    doubtfulSoft = AmberDoubtfulSoftDark,
    danger = CoralDangerDark,
    dangerSoft = CoralDangerSoftDark,
    textMuted = TextMutedDark,
    twkAccent = TwkAccentDark,
    twkSoft = TwkSoftDark,
    tiuAccent = TiuAccentDark,
    tiuSoft = TiuSoftDark,
    tkpAccent = TkpAccentDark,
    tkpSoft = TkpSoftDark
)

val LocalNeuColors = staticCompositionLocalOf { LightNeuColors }

private val LightColorScheme = lightColorScheme(
    primary = EmeraldPrimaryLight,
    onPrimary = Color.White,
    primaryContainer = EmeraldPrimaryContainerLight,
    onPrimaryContainer = EmeraldPrimaryLight,
    secondary = RoyalBlueSecondaryLight,
    onSecondary = Color.White,
    secondaryContainer = RoyalBlueContainerLight,
    onSecondaryContainer = RoyalBlueSecondaryLight,
    tertiary = TkpAccent,
    onTertiary = Color.White,
    tertiaryContainer = TkpSoft,
    onTertiaryContainer = TkpAccent,
    background = NeuBgLight,
    onBackground = TextPrimaryLight,
    surface = NeuSurfaceLight,
    onSurface = TextPrimaryLight,
    surfaceVariant = NeuElevatedLight,
    onSurfaceVariant = TextSecondaryLight,
    outline = NeuShadowDarkLight,
    error = CoralDanger,
    onError = Color.White,
    errorContainer = CoralDangerSoft,
    onErrorContainer = CoralDanger
)

private val DarkColorScheme = darkColorScheme(
    primary = BrightTealPrimaryDark,
    onPrimary = Color(0xFF042F2C),
    primaryContainer = BrightTealContainerDark,
    onPrimaryContainer = Color(0xFF99F6E4),
    secondary = SkyBlueSecondaryDark,
    onSecondary = Color(0xFF082F49),
    secondaryContainer = SkyBlueContainerDark,
    onSecondaryContainer = SkyBlueSecondaryDark,
    tertiary = TkpAccentDark,
    onTertiary = Color(0xFF2E1065),
    tertiaryContainer = TkpSoftDark,
    onTertiaryContainer = TkpAccentDark,
    background = NeuBgDark,
    onBackground = TextPrimaryDark,
    surface = NeuSurfaceDark,
    onSurface = TextPrimaryDark,
    surfaceVariant = NeuElevatedDark,
    onSurfaceVariant = TextSecondaryDark,
    outline = Color(0xFF334155),
    error = CoralDangerDark,
    onError = Color(0xFF450A0A),
    errorContainer = CoralDangerSoftDark,
    onErrorContainer = CoralDangerDark
)

@Composable
fun CatCpnsTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme
    val neuColors = if (darkTheme) DarkNeuColors else LightNeuColors

    CompositionLocalProvider(LocalNeuColors provides neuColors) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = Typography,
            content = content
        )
    }
}
