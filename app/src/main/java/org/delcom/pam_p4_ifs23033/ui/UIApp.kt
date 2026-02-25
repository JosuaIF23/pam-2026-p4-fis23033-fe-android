package org.delcom.pam_p4_ifs23033.ui

import android.annotation.SuppressLint
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import org.delcom.pam_p4_ifs23033.helper.ConstHelper
import org.delcom.pam_p4_ifs23033.ui.components.CustomSnackbar
import org.delcom.pam_p4_ifs23033.ui.screens.*
import org.delcom.pam_p4_ifs23033.ui.viewmodels.PlantViewModel
import org.delcom.pam_p4_ifs23033.ui.viewmodels.WatchViewModel

@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Composable
fun UIApp(
    navController: NavHostController = rememberNavController(),
    plantViewModel: PlantViewModel,
    watchViewModel: WatchViewModel // <-- Tambahan WatchViewModel
) {
    // Inisialisasi SnackbarHostState
    val snackbarHostState = remember { SnackbarHostState() }

    Scaffold(
        snackbarHost = { SnackbarHost(snackbarHostState){ snackbarData ->
            CustomSnackbar(snackbarData, onDismiss = { snackbarHostState.currentSnackbarData?.dismiss() })
        } },
    ) { _ ->
        NavHost(
            navController = navController,
            startDestination = ConstHelper.RouteNames.Home.path,
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFFF7F8FA))

        ) {
            // === RUTE BAWAAN (PLANTS) ===
            composable(route = ConstHelper.RouteNames.Home.path) {
                HomeScreen(navController = navController)
            }

            composable(route = ConstHelper.RouteNames.Profile.path) {
                ProfileScreen(navController = navController, plantViewModel = plantViewModel)
            }

            composable(route = ConstHelper.RouteNames.Plants.path) {
                PlantsScreen(navController = navController, plantViewModel = plantViewModel)
            }

            composable(route = ConstHelper.RouteNames.PlantsAdd.path) {
                PlantsAddScreen(navController = navController, snackbarHost = snackbarHostState, plantViewModel = plantViewModel)
            }

            composable(
                route = ConstHelper.RouteNames.PlantsDetail.path,
                arguments = listOf(navArgument("plantId") { type = NavType.StringType })
            ) { backStackEntry ->
                val plantId = backStackEntry.arguments?.getString("plantId") ?: ""
                PlantsDetailScreen(navController = navController, snackbarHost = snackbarHostState, plantViewModel = plantViewModel, plantId = plantId)
            }

            composable(
                route = ConstHelper.RouteNames.PlantsEdit.path,
                arguments = listOf(navArgument("plantId") { type = NavType.StringType })
            ) { backStackEntry ->
                val plantId = backStackEntry.arguments?.getString("plantId") ?: ""
                PlantsEditScreen(navController = navController, snackbarHost = snackbarHostState, plantViewModel = plantViewModel, plantId = plantId)
            }

            // === RUTE BARU (WATCHES) ===
            composable(route = ConstHelper.RouteNames.Watches.path) {
                WatchesScreen(navController = navController, watchViewModel = watchViewModel)
            }

            composable(route = ConstHelper.RouteNames.WatchesAdd.path) {
                WatchesAddScreen(navController = navController, snackbarHost = snackbarHostState, watchViewModel = watchViewModel)
            }

            composable(
                route = ConstHelper.RouteNames.WatchesDetail.path,
                arguments = listOf(navArgument("watchId") { type = NavType.StringType })
            ) { backStackEntry ->
                val watchId = backStackEntry.arguments?.getString("watchId") ?: ""
                WatchesDetailScreen(navController = navController, snackbarHost = snackbarHostState, watchViewModel = watchViewModel, watchId = watchId)
            }

            composable(
                route = ConstHelper.RouteNames.WatchesEdit.path,
                arguments = listOf(navArgument("watchId") { type = NavType.StringType })
            ) { backStackEntry ->
                val watchId = backStackEntry.arguments?.getString("watchId") ?: ""
                WatchesEditScreen(navController = navController, snackbarHost = snackbarHostState, watchViewModel = watchViewModel, watchId = watchId)
            }
        }
    }
}