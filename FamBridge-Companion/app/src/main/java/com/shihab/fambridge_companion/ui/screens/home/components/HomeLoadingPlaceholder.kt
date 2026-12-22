package com.shihab.fambridge_companion.ui.screens.home.components

import android.content.res.Configuration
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
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.tooling.preview.Preview
import com.shihab.fambridge_companion.R
import com.shihab.fambridge_companion.ui.components.ShimmerBox
import com.shihab.fambridge_companion.ui.theme.Dimens
import com.shihab.fambridge_companion.ui.theme.FamBridgeCompanionTheme
import com.shihab.fambridge_companion.ui.theme.GlassCornerShape
import com.shihab.fambridge_companion.ui.theme.PillShape

@Composable
fun HomeLoadingPlaceholder(
    modifier: Modifier = Modifier,
) {
    val loadingDescription = stringResource(R.string.cd_home_loading)

    Column(
        modifier = modifier
            .fillMaxWidth()
            .semantics {
                contentDescription = loadingDescription
            },
    ) {
        Spacer(modifier = Modifier.height(Dimens.paddingSmall))

        // Header skeleton
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Column(modifier = Modifier.weight(1f)) {
                ShimmerBox(
                    modifier = Modifier
                        .fillMaxWidth(0.38f)
                        .height(Dimens.paddingLarge),
                    shape = PillShape,
                )
                Spacer(modifier = Modifier.height(Dimens.spacingBadgeGap))
                ShimmerBox(
                    modifier = Modifier
                        .fillMaxWidth(0.62f)
                        .height(Dimens.shimmerTextHeightLarge),
                )
            }

            Spacer(modifier = Modifier.width(Dimens.paddingMedium))

            ShimmerBox(
                modifier = Modifier.size(Dimens.iconBadgeEmblem),
                shape = CircleShape,
            )
        }

        Spacer(modifier = Modifier.height(Dimens.paddingLarge))

        // Screen sharing card skeleton
        ShimmerBox(
            modifier = Modifier
                .fillMaxWidth()
                .height(Dimens.shimmerCardHeight),
            shape = GlassCornerShape,
        )

        Spacer(modifier = Modifier.height(Dimens.paddingXLarge))

        // Quick call header skeleton
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            ShimmerBox(
                modifier = Modifier.size(Dimens.iconBadgeSmall),
                shape = CircleShape,
            )
            Spacer(modifier = Modifier.width(Dimens.paddingCompact))
            ShimmerBox(
                modifier = Modifier
                    .fillMaxWidth(0.40f)
                    .height(Dimens.shimmerTextHeightMedium),
            )
        }

        Spacer(modifier = Modifier.height(Dimens.paddingMedium))

        // Family contact tiles skeleton
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(Dimens.paddingMedium),
        ) {
            ShimmerBox(
                modifier = Modifier
                    .weight(1f)
                    .height(Dimens.shimmerContactHeight),
                shape = GlassCornerShape,
            )
            ShimmerBox(
                modifier = Modifier
                    .weight(1f)
                    .height(Dimens.shimmerContactHeight),
                shape = GlassCornerShape,
            )
        }

        Spacer(modifier = Modifier.height(Dimens.paddingMedium))

        // Emergency contact hero skeleton
        ShimmerBox(
            modifier = Modifier
                .fillMaxWidth()
                .height(Dimens.shimmerEmergencyHeight),
            shape = GlassCornerShape,
        )

        Spacer(modifier = Modifier.height(Dimens.paddingLarge))
    }
}

@Preview(name = "Home Loading Light", showBackground = true)
@Composable
private fun HomeLoadingPlaceholderLightPreview() {
    FamBridgeCompanionTheme(darkTheme = false) {
        HomeLoadingPlaceholder(modifier = Modifier.padding(Dimens.paddingLarge))
    }
}

@Preview(
    name = "Home Loading Dark",
    showBackground = true,
    uiMode = Configuration.UI_MODE_NIGHT_YES,
)
@Composable
private fun HomeLoadingPlaceholderDarkPreview() {
    FamBridgeCompanionTheme(darkTheme = true) {
        HomeLoadingPlaceholder(modifier = Modifier.padding(Dimens.paddingLarge))
    }
}
