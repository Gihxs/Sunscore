package com.github.gihxs.sunscore.navigation


import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.github.gihxs.sunscore.ui.theme.screens.DashboardScreen
import com.github.gihxs.sunscore.ui.theme.screens.HomeScreen
import com.github.gihxs.sunscore.ui.theme.screens.SimulationScreen
import com.github.gihxs.sunscore.viewmodel.SunScoreViewModel

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    val viewModel: SunScoreViewModel = viewModel()

    NavHost(navController = navController, startDestination = "home") {
        composable("home") {
            HomeScreen(onNavigate = { navController.navigate("simulation") })
        }
        composable("simulation") {
            SimulationScreen(
                onBack = { navController.popBackStack() },
                onGenerateReport = { address, roofSize ->
                    viewModel.generateReport(address, roofSize)
                    navController.navigate("dashboard")
                }
            )
        }
        composable("dashboard") {
            DashboardScreen(
                viewModel = viewModel,
                onBack = {
                    viewModel.resetToInitial()
                    navController.popBackStack()
                }
            )
        }
    }
}