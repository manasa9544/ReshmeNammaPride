package com.reshme.nammapride.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.reshme.nammapride.ui.screens.*
import com.reshme.nammapride.viewmodel.ReshmeViewModel

sealed class Screen(val route: String) {
    object Home : Screen("home")
    object NewBatch : Screen("new_batch")
    object BatchHistory : Screen("batch_history")
    object ClimateEntry : Screen("climate_entry/{batchId}/{startDate}") {
        fun createRoute(batchId: Int, startDate: Long) = "climate_entry/$batchId/$startDate"
    }
    object Dashboard : Screen("dashboard/{batchId}/{startDate}") {
        fun createRoute(batchId: Int, startDate: Long) = "dashboard/$batchId/$startDate"
    }
}

@Composable
fun ReshmeNavGraph(navController: NavHostController, viewModel: ReshmeViewModel) {
    NavHost(navController = navController, startDestination = Screen.Home.route) {
        composable(Screen.Home.route) { HomeScreen(navController) }
        composable(Screen.NewBatch.route) { NewBatchScreen(navController, viewModel) }
        composable(Screen.BatchHistory.route) { BatchHistoryScreen(navController, viewModel) }
        composable(
            route = Screen.ClimateEntry.route,
            arguments = listOf(
                navArgument("batchId") { type = NavType.IntType },
                navArgument("startDate") { type = NavType.LongType }
            )
        ) { backStackEntry ->
            val batchId = backStackEntry.arguments?.getInt("batchId") ?: 0
            val startDate = backStackEntry.arguments?.getLong("startDate") ?: 0L
            ClimateEntryScreen(navController, viewModel, batchId, startDate)
        }
        composable(
            route = Screen.Dashboard.route,
            arguments = listOf(
                navArgument("batchId") { type = NavType.IntType },
                navArgument("startDate") { type = NavType.LongType }
            )
        ) { backStackEntry ->
            val batchId = backStackEntry.arguments?.getInt("batchId") ?: 0
            val startDate = backStackEntry.arguments?.getLong("startDate") ?: 0L
            DashboardScreen(navController, viewModel, batchId, startDate)
        }
    }
}