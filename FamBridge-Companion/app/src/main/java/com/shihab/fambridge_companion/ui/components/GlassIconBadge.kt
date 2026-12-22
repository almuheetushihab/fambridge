package com.shihab.fambridge_companion.ui.components

import android.content.res.Configuration
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Call
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import com.shihab.fambridge_companion.R
import com.shihab.fambridge_companion.ui.theme.Dimens
import com.shihab.fambridge_companion.ui.theme.FamBridgeCompanionTheme
import com.shihab.fambridge_companion.ui.theme.FamBridgeTheme

@Composable
fun GlassIconBadge(
    icon: ImageVector,
    contentDescription: String,
    modifier: Modifier = Modifier,
    size: Dp = Dimens.iconBadgeContact,
    iconSize: Dp = Dimens.iconSizeButton,
    iconTint: Color = FamBridgeTheme.extendedColors.onGradient,
    shape: Shape = CircleShape,
    backgroundBrush: Brush = SolidColor(
        FamBridgeTheme.extendedColors.glassHighlight.copy(
            alpha = FamBridgeTheme.extendedColors.contactIconBackgroundAlpha,
        ),
    ),
    borderBrush: Brush = SolidColor(
        FamBridgeTheme.extendedColors.glassHighlight.copy(
            alpha = FamBridgeTheme.extendedColors.contactIconBorderAlpha,
        ),
    ),
    borderWidth: Dp = Dimens.borderThick,
) {
    Box(
        modifier = modifier
            .size(size)
            .clip(shape)
            .background(backgroundBrush)
            .border(
                width = borderWidth,
                brush = borderBrush,
                shape = shape,
            ),
        contentAlignment = Alignment.Center,
    ) {
        Icon(
            imageVector = icon,
            contentDescription = contentDescription,
            tint = iconTint,
            modifier = Modifier.size(iconSize),
        )
    }
}

@Preview(name = "Glass Icon Badge Light")
@Composable
private fun GlassIconBadgeLightPreview() {
    FamBridgeCompanionTheme(darkTheme = false) {
        Box(
            modifier = Modifier
                .background(MaterialTheme.colorScheme.primary)
                .padding(Dimens.paddingMedium),
        ) {
            GlassIconBadge(
                icon = Icons.Rounded.Call,
                contentDescription = stringResource(R.string.cd_quick_call_icon),
            )
        }
    }
}

@Preview(
    name = "Glass Icon Badge Dark",
    uiMode = Configuration.UI_MODE_NIGHT_YES,
)
@Composable
private fun GlassIconBadgeDarkPreview() {
    FamBridgeCompanionTheme(darkTheme = true) {
        Box(
            modifier = Modifier
                .background(MaterialTheme.colorScheme.primaryContainer)
                .padding(Dimens.paddingMedium),
        ) {
            GlassIconBadge(
                icon = Icons.Rounded.Call,
                contentDescription = stringResource(R.string.cd_quick_call_icon),
            )
        }
    }
}
