package com.shihab.fambridge_companion.ui.components

import android.content.res.Configuration
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.tooling.preview.Preview
import com.shihab.fambridge_companion.R
import com.shihab.fambridge_companion.ui.theme.Dimens
import com.shihab.fambridge_companion.ui.theme.FamBridgeCompanionTheme
import com.shihab.fambridge_companion.ui.theme.FamBridgeTheme
import com.shihab.fambridge_companion.ui.theme.GlassInnerShape

private const val SHIMMER_DURATION_MS = 1200
private const val SHIMMER_START_OFFSET = -400f
private const val SHIMMER_END_OFFSET = 1200f
private const val SHIMMER_BAND_WIDTH = 360f
private const val SHIMMER_TRANSITION_LABEL = "shimmerTransition"
private const val SHIMMER_OFFSET_LABEL = "shimmerOffset"

@Composable
fun ShimmerBox(
    modifier: Modifier = Modifier,
    shape: Shape = GlassInnerShape,
    description: String = stringResource(R.string.cd_loading_placeholder),
) {
    val extendedColors = FamBridgeTheme.extendedColors
    val transition = rememberInfiniteTransition(label = SHIMMER_TRANSITION_LABEL)
    val translateOffset by transition.animateFloat(
        initialValue = SHIMMER_START_OFFSET,
        targetValue = SHIMMER_END_OFFSET,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = SHIMMER_DURATION_MS, easing = LinearEasing),
            repeatMode = RepeatMode.Restart,
        ),
        label = SHIMMER_OFFSET_LABEL,
    )

    val shimmerBrush = Brush.linearGradient(
        colors = listOf(
            extendedColors.shimmerBase,
            extendedColors.shimmerHighlight,
            extendedColors.shimmerBase,
        ),
        start = Offset(x = translateOffset, y = 0f),
        end = Offset(x = translateOffset + SHIMMER_BAND_WIDTH, y = SHIMMER_BAND_WIDTH),
    )

    Box(
        modifier = modifier
            .clip(shape)
            .background(shimmerBrush)
            .semantics {
                contentDescription = description
            },
    )
}

@Preview(name = "Shimmer Box Light", showBackground = true)
@Composable
private fun ShimmerBoxLightPreview() {
    FamBridgeCompanionTheme(darkTheme = false) {
        ShimmerBox(
            modifier = Modifier
                .fillMaxWidth()
                .padding(Dimens.paddingMedium)
                .height(Dimens.shimmerCardHeight),
        )
    }
}

@Preview(
    name = "Shimmer Box Dark",
    showBackground = true,
    uiMode = Configuration.UI_MODE_NIGHT_YES,
)
@Composable
private fun ShimmerBoxDarkPreview() {
    FamBridgeCompanionTheme(darkTheme = true) {
        ShimmerBox(
            modifier = Modifier
                .fillMaxWidth()
                .padding(Dimens.paddingMedium)
                .height(Dimens.shimmerCardHeight),
        )
    }
}
