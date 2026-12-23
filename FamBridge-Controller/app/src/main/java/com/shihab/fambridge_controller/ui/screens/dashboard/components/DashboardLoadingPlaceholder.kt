package com.shihab.fambridge_controller.ui.screens.dashboard.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.LiveRegionMode
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.liveRegion
import androidx.compose.ui.tooling.preview.Preview
import com.shihab.fambridge_controller.R
import com.shihab.fambridge_controller.ui.components.PlaceholderBox
import com.shihab.fambridge_controller.ui.theme.Dimens
import com.shihab.fambridge_controller.ui.theme.FamBridgeControllerTheme

@Composable
fun DashboardLoadingPlaceholder(
    modifier: Modifier = Modifier,
) {
    val loadingDescription = stringResource(R.string.dashboard_loading_cd)

    Column(
        modifier = modifier
            .fillMaxWidth()
            .clearAndSetSemantics {
                contentDescription = loadingDescription
                liveRegion = LiveRegionMode.Polite
            },
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        PlaceholderBox(
            modifier = Modifier.size(Dimens.statusIndicatorSize),
            shape = CircleShape,
            contentDescription = loadingDescription
        )

        Spacer(modifier = Modifier.height(Dimens.paddingMedium))

        PlaceholderBox(
            modifier = Modifier
                .width(Dimens.placeholderTitleWidth)
                .height(Dimens.placeholderTitleHeight),
            contentDescription = loadingDescription
        )

        Spacer(modifier = Modifier.height(Dimens.paddingSmall))

        PlaceholderBox(
            modifier = Modifier
                .fillMaxWidth()
                .height(Dimens.placeholderSubtitleHeight),
            contentDescription = loadingDescription
        )

        Spacer(modifier = Modifier.height(Dimens.paddingSmall))

        PlaceholderBox(
            modifier = Modifier
                .fillMaxWidth(Dimens.placeholderSubtitleSecondLineFraction)
                .height(Dimens.placeholderSubtitleHeight),
            contentDescription = loadingDescription
        )

        Spacer(modifier = Modifier.height(Dimens.paddingXLarge))

        PlaceholderBox(
            modifier = Modifier
                .fillMaxWidth()
                .height(Dimens.buttonHeightLarge),
            shape = RoundedCornerShape(Dimens.cornerRadius),
            contentDescription = loadingDescription
        )

        Spacer(modifier = Modifier.height(Dimens.paddingMedium))

        PlaceholderBox(
            modifier = Modifier
                .fillMaxWidth()
                .height(Dimens.buttonHeightMedium),
            shape = RoundedCornerShape(Dimens.cornerRadius),
            contentDescription = loadingDescription
        )
    }
}

@Preview(showBackground = true)
@Composable
fun DashboardLoadingPlaceholderPreview() {
    FamBridgeControllerTheme {
        DashboardLoadingPlaceholder(
            modifier = Modifier.padding(Dimens.paddingLarge)
        )
    }
}
