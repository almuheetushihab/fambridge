package com.shihab.fambridge_companion.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.shihab.fambridge_companion.ui.screens.home.HomeScreen
import com.shihab.fambridge_companion.ui.screens.pricing.PairingScreen
import com.shihab.fambridge_companion.ui.screens.welcome.WelcomeScreen

object Routes {
    const val WELCOME = "welcome"
    const val PAIRING = "pairing"
    const val HOME = "home"
}

@Composable
fun FamBridgeNavGraph(
    modifier: Modifier = Modifier,
    navController: NavHostController = rememberNavController(),
) {
    NavHost(
        navController = navController,
        startDestination = Routes.WELCOME,
        modifier = modifier,
    ) {
        composable(Routes.WELCOME) {
            WelcomeScreen(
                onContinueClick = {
                    navController.navigate(Routes.PAIRING)
                },
            )
        }
        composable(Routes.PAIRING) {
            PairingScreen(
                onConnected = {
                    navController.navigate(Routes.HOME) {
                        popUpTo(Routes.PAIRING) { inclusive = true }
                    }
                },
            )
        }
        composable(Routes.HOME) {
            HomeScreen()
        }
    }
}
