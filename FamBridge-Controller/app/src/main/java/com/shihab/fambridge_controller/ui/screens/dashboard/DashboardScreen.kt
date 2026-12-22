package com.shihab.fambridge_controller.ui.screens.dashboard

import android.content.res.Configuration
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.shihab.fambridge_controller.ui.screens.dashboard.components.ConnectionStatusHeader
import com.shihab.fambridge_controller.ui.screens.dashboard.components.DashboardActions
import com.shihab.fambridge_controller.ui.screens.dashboard.components.DashboardLoadingPlaceholder
import com.shihab.fambridge_controller.ui.theme.Dimens
import com.shihab.fambridge_controller.ui.theme.FamBridgeControllerTheme

@Composable
fun DashboardScreen(
    modifier: Modifier = Modifier,
    onViewScreenClick: () -> Unit = {},
    onDisconnectClick: () -> Unit = {},
    isConnected: Boolean = true,
    isLoading: Boolean = false,
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(Dimens.paddingLarge),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        if (isLoading) {
            DashboardLoadingPlaceholder()
        } else {
            ConnectionStatusHeader(isConnected = isConnected)

            Spacer(modifier = Modifier.height(Dimens.paddingXLarge))

            DashboardActions(
                onViewScreenClick = onViewScreenClick,
                onDisconnectClick = onDisconnectClick,
                isConnected = isConnected
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun DashboardScreenPreview() {
    FamBridgeControllerTheme {
        Surface {
            DashboardScreen()
        }
    }
}

@Preview(showBackground = true, uiMode = Configuration.UI_MODE_NIGHT_YES)
@Composable
fun DashboardScreenDarkPreview() {
    FamBridgeControllerTheme(darkTheme = true) {
        Surface {
            DashboardScreen()
        }
    }
}

@Preview(showBackground = true)
@Composable
fun DashboardScreenLoadingPreview() {
    FamBridgeControllerTheme {
        Surface {
            DashboardScreen(isLoading = true)
        }
    }
}

@Preview(showBackground = true)
@Composable
fun DashboardScreenDisconnectedPreview() {
    FamBridgeControllerTheme {
        Surface {
            DashboardScreen(isConnected = false)
        }
    }
}
