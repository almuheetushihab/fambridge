package com.shihab.fambridge_controller.ui.screens.dashboard.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import com.shihab.fambridge_controller.R
import com.shihab.fambridge_controller.ui.components.PrimaryActionButton
import com.shihab.fambridge_controller.ui.theme.Dimens
import com.shihab.fambridge_controller.ui.theme.FamBridgeControllerTheme

@Composable
fun DashboardActions(
    modifier: Modifier = Modifier,
    onViewScreenClick: () -> Unit = {},
    onDisconnectClick: () -> Unit = {},
    isConnected: Boolean = true,
) {
    Column(modifier = modifier.fillMaxWidth()) {
        PrimaryActionButton(
            text = stringResource(R.string.view_screen_button),
            onClick = onViewScreenClick,
            enabled = isConnected
        )

        Spacer(modifier = Modifier.height(Dimens.paddingMedium))

        OutlinedButton(
            onClick = onDisconnectClick,
            modifier = Modifier
                .fillMaxWidth()
                .height(Dimens.buttonHeightMedium),
            colors = ButtonDefaults.outlinedButtonColors(
                contentColor = MaterialTheme.colorScheme.error
            )
        ) {
            Text(
                text = stringResource(R.string.disconnect_button),
                style = MaterialTheme.typography.labelLarge
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun DashboardActionsPreview() {
    FamBridgeControllerTheme {
        DashboardActions(
            modifier = Modifier.padding(Dimens.paddingLarge)
        )
    }
}

@Preview(showBackground = true)
@Composable
fun DashboardActionsDisconnectedPreview() {
    FamBridgeControllerTheme {
        DashboardActions(
            modifier = Modifier.padding(Dimens.paddingLarge),
            isConnected = false
        )
    }
}
