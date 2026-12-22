package com.shihab.fambridge_companion.ui.screens.home.components

import android.content.res.Configuration
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ScreenShare
import androidx.compose.material.icons.automirrored.rounded.StopScreenShare
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import com.shihab.fambridge_companion.R
import com.shihab.fambridge_companion.ui.components.GlassIconBadge
import com.shihab.fambridge_companion.ui.theme.Dimens
import com.shihab.fambridge_companion.ui.theme.FamBridgeCompanionTheme
import com.shihab.fambridge_companion.ui.theme.FamBridgeTheme
import com.shihab.fambridge_companion.ui.theme.GlassCornerShape
import com.shihab.fambridge_companion.ui.theme.GlassInnerShape

private const val SHARING_ANIMATION_MS = 400
private const val SHARING_ANIMATION_LABEL = "sharingAccent"

@Composable
fun ScreenSharingCard(
    modifier: Modifier = Modifier,
    isSharingActive: Boolean = false,
    onToggleSharing: (Boolean) -> Unit = {},
) {
    val extendedColors = FamBridgeTheme.extendedColors
    val accentColor by animateColorAsState(
        targetValue = if (isSharingActive) extendedColors.careTeal else extendedColors.trustBlue,
        animationSpec = tween(durationMillis = SHARING_ANIMATION_MS),
        label = SHARING_ANIMATION_LABEL,
    )
    val accentTextColor = if (extendedColors.isDark && isSharingActive) {
        extendedColors.careTealLight
    } else {
        accentColor
    }
    val toggleContentDescription = stringResource(R.string.cd_screen_sharing_toggle)

    val glassSurfaceBrush = Brush.linearGradient(
        colors = if (extendedColors.isDark) {
            listOf(
                extendedColors.glassSurfaceTop,
                accentColor.copy(alpha = 0.10f),
            )
        } else {
            listOf(
                extendedColors.glassSurfaceTop,
                extendedColors.glassSurfaceBottom,
            )
        },
    )

    val glassBorderBrush = Brush.linearGradient(
        colors = listOf(
            extendedColors.glassBorderStrong,
            accentColor.copy(alpha = if (isSharingActive) 0.45f else 0.22f),
        ),
    )

    val cardElevation = if (extendedColors.cardShadowElevationActive) {
        Dimens.elevationHigh
    } else {
        Dimens.elevationNone
    }

    Column(
        modifier = modifier
            .fillMaxWidth()
            .shadow(
                elevation = cardElevation,
                shape = GlassCornerShape,
                ambientColor = accentColor.copy(alpha = 0.18f),
                spotColor = accentColor.copy(alpha = 0.18f),
            )
            .clip(GlassCornerShape)
            .background(glassSurfaceBrush)
            .border(
                width = Dimens.borderMedium,
                brush = glassBorderBrush,
                shape = GlassCornerShape,
            )
            .padding(Dimens.paddingLarge),
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            GlassIconBadge(
                icon = if (isSharingActive) {
                    Icons.AutoMirrored.Rounded.ScreenShare
                } else {
                    Icons.AutoMirrored.Rounded.StopScreenShare
                },
                contentDescription = stringResource(
                    if (isSharingActive) {
                        R.string.cd_screen_sharing_active
                    } else {
                        R.string.cd_screen_sharing_inactive
                    },
                ),
                size = Dimens.iconBadgeCard,
                iconSize = Dimens.iconSizeStatus,
                iconTint = accentTextColor,
                shape = GlassInnerShape,
                backgroundBrush = SolidColor(
                    accentColor.copy(alpha = extendedColors.iconBadgeContainerAlpha),
                ),
                borderBrush = SolidColor(
                    accentColor.copy(alpha = extendedColors.iconBadgeBorderAlpha),
                ),
                borderWidth = Dimens.borderThin,
            )

            Spacer(modifier = Modifier.width(Dimens.spacingMediumCompact))

            Text(
                text = stringResource(R.string.sharing_toggle_label),
                style = MaterialTheme.typography.bodyLarge,
                fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.colorScheme.onBackground,
                modifier = Modifier.weight(1f),
            )

            Spacer(modifier = Modifier.width(Dimens.paddingSmall))

            Switch(
                checked = isSharingActive,
                onCheckedChange = onToggleSharing,
                modifier = Modifier.semantics {
                    contentDescription = toggleContentDescription
                },
                colors = SwitchDefaults.colors(
                    checkedThumbColor = extendedColors.switchThumb,
                    checkedTrackColor = extendedColors.careTeal,
                    checkedBorderColor = extendedColors.careTeal,
                    uncheckedThumbColor = extendedColors.switchThumb,
                    uncheckedTrackColor = extendedColors.switchTrackUnchecked,
                    uncheckedBorderColor = Color.Transparent,
                ),
            )
        }

        Spacer(modifier = Modifier.height(Dimens.paddingMedium))

        HorizontalDivider(
            thickness = Dimens.borderThin,
            color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.08f),
        )

        Spacer(modifier = Modifier.height(Dimens.paddingMedium))

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clip(GlassInnerShape)
                .background(accentColor.copy(alpha = extendedColors.statusPillContainerAlpha))
                .border(
                    width = Dimens.borderThin,
                    color = accentColor.copy(alpha = extendedColors.statusPillBorderAlpha),
                    shape = GlassInnerShape,
                )
                .padding(
                    horizontal = Dimens.statusPillHorizontalPadding,
                    vertical = Dimens.statusPillVerticalPadding,
                ),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Box(
                modifier = Modifier
                    .size(Dimens.statusDotOuter)
                    .clip(CircleShape)
                    .background(accentColor.copy(alpha = 0.24f)),
                contentAlignment = Alignment.Center,
            ) {
                Box(
                    modifier = Modifier
                        .size(Dimens.statusDotInner)
                        .clip(CircleShape)
                        .background(accentTextColor),
                )
            }

            Spacer(modifier = Modifier.width(Dimens.paddingCompact))

            Text(
                text = if (isSharingActive) {
                    stringResource(R.string.status_active)
                } else {
                    stringResource(R.string.status_waiting)
                },
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.Medium,
                color = if (isSharingActive) {
                    accentTextColor
                } else {
                    MaterialTheme.colorScheme.onBackground.copy(alpha = 0.80f)
                },
            )
        }
    }
}

@Preview(name = "Screen Sharing Card Waiting", showBackground = true)
@Composable
private fun ScreenSharingCardLightPreview() {
    FamBridgeCompanionTheme(darkTheme = false) {
        ScreenSharingCard(
            isSharingActive = false,
            modifier = Modifier.padding(Dimens.paddingMedium),
        )
    }
}

@Preview(
    name = "Screen Sharing Card Dark Active",
    showBackground = true,
    uiMode = Configuration.UI_MODE_NIGHT_YES,
)
@Composable
private fun ScreenSharingCardDarkActivePreview() {
    FamBridgeCompanionTheme(darkTheme = true) {
        ScreenSharingCard(
            isSharingActive = true,
            modifier = Modifier.padding(Dimens.paddingMedium),
        )
    }
}
