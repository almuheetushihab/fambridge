package com.shihab.fambridge_companion.ui.components

import android.content.res.Configuration
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import com.shihab.fambridge_companion.ui.theme.FamBridgeCompanionTheme
import com.shihab.fambridge_companion.ui.theme.FamBridgeTheme

private const val ORB_COLOR_ANIMATION_MS = 500
private const val ORB_COLOR_ANIMATION_LABEL = "activeOrbColor"

@Composable
fun AmbientGlassBackground(
    modifier: Modifier = Modifier,
    isAccentActive: Boolean = false,
) {
    val extendedColors = FamBridgeTheme.extendedColors
    val activeOrbColor by animateColorAsState(
        targetValue = if (isAccentActive) {
            extendedColors.careTeal
        } else {
            extendedColors.trustBlue
        },
        animationSpec = tween(durationMillis = ORB_COLOR_ANIMATION_MS),
        label = ORB_COLOR_ANIMATION_LABEL,
    )

    val baseBrush = Brush.verticalGradient(colors = extendedColors.ambientGradientColors)

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(baseBrush),
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(
                        activeOrbColor.copy(alpha = extendedColors.ambientPrimaryOrbAlpha),
                        Color.Transparent,
                    ),
                    center = Offset(size.width * 0.90f, size.height * 0.12f),
                    radius = size.width * 0.78f,
                ),
                center = Offset(size.width * 0.90f, size.height * 0.12f),
                radius = size.width * 0.78f,
            )

            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(
                        extendedColors.careTeal.copy(alpha = extendedColors.ambientSecondaryOrbAlpha),
                        Color.Transparent,
                    ),
                    center = Offset(size.width * 0.08f, size.height * 0.42f),
                    radius = size.width * 0.70f,
                ),
                center = Offset(size.width * 0.08f, size.height * 0.42f),
                radius = size.width * 0.70f,
            )

            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(
                        extendedColors.alertCoral.copy(alpha = extendedColors.ambientAlertOrbAlpha),
                        Color.Transparent,
                    ),
                    center = Offset(size.width * 0.85f, size.height * 0.76f),
                    radius = size.width * 0.65f,
                ),
                center = Offset(size.width * 0.85f, size.height * 0.76f),
                radius = size.width * 0.65f,
            )
        }
    }
}

@Preview(name = "Ambient Glass Background Light")
@Composable
private fun AmbientGlassBackgroundLightPreview() {
    FamBridgeCompanionTheme(darkTheme = false) {
        AmbientGlassBackground(isAccentActive = false)
    }
}

@Preview(
    name = "Ambient Glass Background Dark Active",
    uiMode = Configuration.UI_MODE_NIGHT_YES,
)
@Composable
private fun AmbientGlassBackgroundDarkActivePreview() {
    FamBridgeCompanionTheme(darkTheme = true) {
        AmbientGlassBackground(isAccentActive = true)
    }
}
