package com.shihab.fambridge_companion.ui.screens.home.components

import android.content.res.Configuration
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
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
import androidx.compose.material.icons.rounded.FamilyRestroom
import androidx.compose.material.icons.rounded.VerifiedUser
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp
import com.shihab.fambridge_companion.R
import com.shihab.fambridge_companion.ui.components.GlassIconBadge
import com.shihab.fambridge_companion.ui.theme.Dimens
import com.shihab.fambridge_companion.ui.theme.FamBridgeCompanionTheme
import com.shihab.fambridge_companion.ui.theme.FamBridgeTheme
import com.shihab.fambridge_companion.ui.theme.PillShape

private const val BADGE_ANIMATION_MS = 400
private const val BADGE_ANIMATION_LABEL = "headerBadgeTint"

@Composable
fun HomeHeader(
    modifier: Modifier = Modifier,
    isSharingActive: Boolean = false,
) {
    val extendedColors = FamBridgeTheme.extendedColors
    val badgeTint by animateColorAsState(
        targetValue = if (isSharingActive) {
            if (extendedColors.isDark) extendedColors.careTealLight else extendedColors.careTeal
        } else {
            extendedColors.trustBlue
        },
        animationSpec = tween(durationMillis = BADGE_ANIMATION_MS),
        label = BADGE_ANIMATION_LABEL,
    )

    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .clip(PillShape)
                    .background(extendedColors.glassPillBackground)
                    .border(
                        width = Dimens.borderThin,
                        color = extendedColors.glassPillBorder,
                        shape = PillShape,
                    )
                    .padding(
                        horizontal = Dimens.pillHorizontalPadding,
                        vertical = Dimens.pillVerticalPadding,
                    ),
            ) {
                Icon(
                    imageVector = Icons.Rounded.VerifiedUser,
                    contentDescription = stringResource(R.string.cd_verified_family_badge),
                    tint = badgeTint,
                    modifier = Modifier.size(Dimens.iconSizeSmall),
                )
                Spacer(modifier = Modifier.width(Dimens.spacingXSmall))
                Text(
                    text = stringResource(R.string.app_name),
                    fontSize = 13.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = extendedColors.brandText,
                )
            }

            Spacer(modifier = Modifier.height(Dimens.spacingBadgeGap))

            Text(
                text = stringResource(R.string.home_title),
                style = MaterialTheme.typography.headlineLarge,
                fontSize = 32.sp,
                fontWeight = FontWeight.ExtraBold,
                color = MaterialTheme.colorScheme.onBackground,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
            )
        }

        Spacer(modifier = Modifier.width(Dimens.paddingMedium))

        GlassIconBadge(
            icon = Icons.Rounded.FamilyRestroom,
            contentDescription = stringResource(R.string.cd_family_emblem),
            size = Dimens.iconBadgeEmblem,
            iconSize = Dimens.iconSizeEmblem,
            iconTint = badgeTint,
            shape = CircleShape,
            backgroundBrush = Brush.linearGradient(
                colors = listOf(
                    extendedColors.emblemSurfaceStart,
                    badgeTint.copy(alpha = if (extendedColors.isDark) 0.22f else 0.18f),
                ),
            ),
            borderBrush = Brush.linearGradient(
                colors = listOf(
                    extendedColors.emblemBorderStart,
                    badgeTint.copy(alpha = 0.40f),
                ),
            ),
            borderWidth = Dimens.borderThick,
            modifier = Modifier.shadow(
                elevation = Dimens.elevationMedium,
                shape = CircleShape,
                ambientColor = badgeTint.copy(alpha = 0.25f),
                spotColor = badgeTint.copy(alpha = 0.25f),
            ),
        )
    }
}

@Preview(name = "Home Header Light", showBackground = true)
@Composable
private fun HomeHeaderLightPreview() {
    FamBridgeCompanionTheme(darkTheme = false) {
        HomeHeader(
            isSharingActive = false,
            modifier = Modifier.padding(Dimens.paddingMedium),
        )
    }
}

@Preview(
    name = "Home Header Dark Active",
    showBackground = true,
    uiMode = Configuration.UI_MODE_NIGHT_YES,
)
@Composable
private fun HomeHeaderDarkActivePreview() {
    FamBridgeCompanionTheme(darkTheme = true) {
        HomeHeader(
            isSharingActive = true,
            modifier = Modifier.padding(Dimens.paddingMedium),
        )
    }
}
