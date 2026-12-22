package com.shihab.fambridge_companion.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext

private val LightColors = lightColorScheme(
    primary = TrustBlue,
    onPrimary = PureWhite,
    primaryContainer = TrustBlueDark,
    onPrimaryContainer = PureWhite,
    secondary = CareTeal,
    onSecondary = PureWhite,
    secondaryContainer = CareTealLight,
    onSecondaryContainer = DeepTeal,
    error = AlertCoral,
    onError = PureWhite,
    errorContainer = AlertCoralDark,
    onErrorContainer = PureWhite,
    background = LightBackground,
    onBackground = LightOnSurface,
    surface = LightSurface,
    onSurface = LightOnSurface,
)

private val DarkColors = darkColorScheme(
    primary = TrustBlue,
    onPrimary = PureWhite,
    primaryContainer = TrustBlueDark,
    onPrimaryContainer = PureWhite,
    secondary = CareTealLight,
    onSecondary = DeepTeal,
    secondaryContainer = CareTeal,
    onSecondaryContainer = PureWhite,
    error = AlertCoral,
    onError = PureWhite,
    errorContainer = AlertCoralDark,
    onErrorContainer = PureWhite,
    background = DarkBackground,
    onBackground = DarkOnSurface,
    surface = DarkSurface,
    onSurface = DarkOnSurface,
)

@Immutable
data class FamBridgeExtendedColors(
    val isDark: Boolean,
    val trustBlue: Color,
    val trustBlueDark: Color,
    val careTeal: Color,
    val careTealLight: Color,
    val alertCoral: Color,
    val alertCoralDark: Color,
    val onGradient: Color,
    val onGradientMuted: Color,
    val onGradientSubtle: Color,
    val glassHighlight: Color,
    val glassSurfaceTop: Color,
    val glassSurfaceBottom: Color,
    val glassBorderStrong: Color,
    val glassBorderSoft: Color,
    val glassPillBackground: Color,
    val glassPillBorder: Color,
    val brandText: Color,
    val emblemSurfaceStart: Color,
    val emblemBorderStart: Color,
    val switchThumb: Color,
    val switchTrackUnchecked: Color,
    val ambientGradientColors: List<Color>,
    val shimmerBase: Color,
    val shimmerHighlight: Color,
    val ambientPrimaryOrbAlpha: Float,
    val ambientSecondaryOrbAlpha: Float,
    val ambientAlertOrbAlpha: Float,
    val cardShadowElevationActive: Boolean,
    val contactGradientStartAlpha: Float,
    val contactGradientEndAlpha: Float,
    val contactBorderStartAlpha: Float,
    val contactIconBackgroundAlpha: Float,
    val contactIconBorderAlpha: Float,
    val contactSheenAlpha: Float,
    val iconBadgeContainerAlpha: Float,
    val iconBadgeBorderAlpha: Float,
    val statusPillContainerAlpha: Float,
    val statusPillBorderAlpha: Float,
    val quickCallIconGradientStartAlpha: Float,
    val quickCallIconGradientEndAlpha: Float,
    val quickCallIconBorderColor: Color,
    val quickCallIconTint: Color,
)

private val LightExtendedColors = FamBridgeExtendedColors(
    isDark = false,
    trustBlue = TrustBlue,
    trustBlueDark = TrustBlueDark,
    careTeal = CareTeal,
    careTealLight = CareTealLight,
    alertCoral = AlertCoral,
    alertCoralDark = AlertCoralDark,
    onGradient = PureWhite,
    onGradientMuted = PureWhite.copy(alpha = 0.92f),
    onGradientSubtle = PureWhite.copy(alpha = 0.88f),
    glassHighlight = PureWhite,
    glassSurfaceTop = PureWhite.copy(alpha = 0.82f),
    glassSurfaceBottom = PureWhite.copy(alpha = 0.56f),
    glassBorderStrong = PureWhite.copy(alpha = 0.95f),
    glassBorderSoft = PureWhite.copy(alpha = 0.14f),
    glassPillBackground = PureWhite.copy(alpha = 0.68f),
    glassPillBorder = PureWhite.copy(alpha = 0.90f),
    brandText = TrustBlueDark,
    emblemSurfaceStart = PureWhite.copy(alpha = 0.88f),
    emblemBorderStart = PureWhite.copy(alpha = 0.95f),
    switchThumb = PureWhite,
    switchTrackUnchecked = TrustBlue.copy(alpha = 0.24f),
    ambientGradientColors = listOf(AmbientLightTop, AmbientLightMiddle, AmbientLightBottom),
    shimmerBase = ShimmerLightBase,
    shimmerHighlight = ShimmerLightHighlight,
    ambientPrimaryOrbAlpha = 0.24f,
    ambientSecondaryOrbAlpha = 0.18f,
    ambientAlertOrbAlpha = 0.14f,
    cardShadowElevationActive = true,
    contactGradientStartAlpha = 0.90f,
    contactGradientEndAlpha = 0.82f,
    contactBorderStartAlpha = 0.62f,
    contactIconBackgroundAlpha = 0.22f,
    contactIconBorderAlpha = 0.45f,
    contactSheenAlpha = 0.28f,
    iconBadgeContainerAlpha = 0.14f,
    iconBadgeBorderAlpha = 0.16f,
    statusPillContainerAlpha = 0.10f,
    statusPillBorderAlpha = 0.14f,
    quickCallIconGradientStartAlpha = 0.16f,
    quickCallIconGradientEndAlpha = 0.12f,
    quickCallIconBorderColor = TrustBlue.copy(alpha = 0.22f),
    quickCallIconTint = TrustBlueDark,
)

private val DarkExtendedColors = FamBridgeExtendedColors(
    isDark = true,
    trustBlue = TrustBlue,
    trustBlueDark = TrustBlueDark,
    careTeal = CareTeal,
    careTealLight = CareTealLight,
    alertCoral = AlertCoral,
    alertCoralDark = AlertCoralDark,
    onGradient = PureWhite,
    onGradientMuted = PureWhite.copy(alpha = 0.92f),
    onGradientSubtle = PureWhite.copy(alpha = 0.88f),
    glassHighlight = PureWhite,
    glassSurfaceTop = PureWhite.copy(alpha = 0.14f),
    glassSurfaceBottom = PureWhite.copy(alpha = 0.08f),
    glassBorderStrong = PureWhite.copy(alpha = 0.28f),
    glassBorderSoft = PureWhite.copy(alpha = 0.14f),
    glassPillBackground = PureWhite.copy(alpha = 0.09f),
    glassPillBorder = PureWhite.copy(alpha = 0.16f),
    brandText = PureWhite.copy(alpha = 0.88f),
    emblemSurfaceStart = PureWhite.copy(alpha = 0.16f),
    emblemBorderStart = PureWhite.copy(alpha = 0.35f),
    switchThumb = PureWhite,
    switchTrackUnchecked = PureWhite.copy(alpha = 0.22f),
    ambientGradientColors = listOf(AmbientDarkTop, AmbientDarkMiddle, AmbientDarkBottom),
    shimmerBase = ShimmerDarkBase,
    shimmerHighlight = ShimmerDarkHighlight,
    ambientPrimaryOrbAlpha = 0.34f,
    ambientSecondaryOrbAlpha = 0.24f,
    ambientAlertOrbAlpha = 0.20f,
    cardShadowElevationActive = false,
    contactGradientStartAlpha = 0.84f,
    contactGradientEndAlpha = 0.72f,
    contactBorderStartAlpha = 0.42f,
    contactIconBackgroundAlpha = 0.22f,
    contactIconBorderAlpha = 0.45f,
    contactSheenAlpha = 0.28f,
    iconBadgeContainerAlpha = 0.26f,
    iconBadgeBorderAlpha = 0.28f,
    statusPillContainerAlpha = 0.18f,
    statusPillBorderAlpha = 0.24f,
    quickCallIconGradientStartAlpha = 0.30f,
    quickCallIconGradientEndAlpha = 0.24f,
    quickCallIconBorderColor = PureWhite.copy(alpha = 0.18f),
    quickCallIconTint = CareTealLight,
)

val LocalFamBridgeColors = staticCompositionLocalOf { LightExtendedColors }

object FamBridgeTheme {
    val extendedColors: FamBridgeExtendedColors
        @Composable
        @ReadOnlyComposable
        get() = LocalFamBridgeColors.current
}

@Composable
fun FamBridgeCompanionTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit,
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }
        darkTheme -> DarkColors
        else -> LightColors
    }
    val extendedColors = if (darkTheme) DarkExtendedColors else LightExtendedColors

    CompositionLocalProvider(LocalFamBridgeColors provides extendedColors) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = FamBridgeTypography,
            shapes = FamBridgeShapes,
            content = content,
        )
    }
}
