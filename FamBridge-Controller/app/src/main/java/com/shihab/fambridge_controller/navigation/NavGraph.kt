package com.shihab.fambridge_controller.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.shihab.fambridge_controller.ui.screens.dashboard.DashboardScreen
import com.shihab.fambridge_controller.ui.screens.pairing.PairingScreen


object Routes {
    const val PAIRING = "pairing"
    const val DASHBOARD = "dashboard"
}

@Composable
fun FamBridgeControllerNavGraph(
    navController: NavHostController = rememberNavController()
) {
    NavHost(
        navController = navController,
        startDestination = Routes.PAIRING
    ) {
        composable(Routes.PAIRING) {
            PairingScreen(
                onConnectClick = { code ->
                    navController.navigate(Routes.DASHBOARD)
                }
            )
        }
        composable(Routes.DASHBOARD) {
            DashboardScreen(
                onViewScreenClick = {
                },
                onDisconnectClick = {
                    navController.popBackStack()
                }
            )
        }
    }
}