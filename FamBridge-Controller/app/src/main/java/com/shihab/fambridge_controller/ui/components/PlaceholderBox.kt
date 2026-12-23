package com.shihab.fambridge_controller.ui.components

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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.tooling.preview.Preview
import com.shihab.fambridge_controller.R
import com.shihab.fambridge_controller.ui.theme.Dimens
import com.shihab.fambridge_controller.ui.theme.FamBridgeControllerTheme

private const val PLACEHOLDER_PULSE_MIN_ALPHA = 0.08f
private const val PLACEHOLDER_PULSE_MAX_ALPHA = 0.18f
private const val PLACEHOLDER_PULSE_DURATION_MS = 900
private const val PLACEHOLDER_ANIMATION_LABEL = "PlaceholderPulse"

@Composable
fun PlaceholderBox(
    modifier: Modifier = Modifier,
    shape: Shape = RoundedCornerShape(Dimens.placeholderCornerRadius),
    contentDescription: String = stringResource(R.string.loading_placeholder_cd),
) {
    val infiniteTransition = rememberInfiniteTransition(label = PLACEHOLDER_ANIMATION_LABEL)
    val alpha by infiniteTransition.animateFloat(
        initialValue = PLACEHOLDER_PULSE_MIN_ALPHA,
        targetValue = PLACEHOLDER_PULSE_MAX_ALPHA,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = PLACEHOLDER_PULSE_DURATION_MS),
            repeatMode = RepeatMode.Reverse
        ),
        label = PLACEHOLDER_ANIMATION_LABEL
    )

    Box(
        modifier = modifier
            .clip(shape)
            .background(MaterialTheme.colorScheme.onSurface.copy(alpha = alpha))
            .semantics { this.contentDescription = contentDescription }
    )
}

@Preview(showBackground = true)
@Composable
fun PlaceholderBoxPreview() {
    FamBridgeControllerTheme {
        PlaceholderBox(
            modifier = Modifier
                .fillMaxWidth()
                .padding(Dimens.paddingMedium)
                .height(Dimens.placeholderTitleHeight)
        )
    }
}
