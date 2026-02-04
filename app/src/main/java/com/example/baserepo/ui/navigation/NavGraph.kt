package com.example.baserepo.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.baserepo.ui.screen.detail.DetailScreen
import com.example.baserepo.ui.screen.home.HomeScreen

@Composable
fun NavGraph(
    navController: NavHostController
) {
    NavHost(
        navController = navController,
        startDestination = MainNav.Home.route
    ) {
        composable(route = MainNav.Home.route) {
            HomeScreen(
                onNavigateToDetail = { userId ->
                    navController.navigate(MainNav.Detail.createRoute(userId))
                }
            )
        }

        composable(
            route = MainNav.Detail.route,
            arguments = listOf(
                navArgument("userId") {
                    type = NavType.IntType
                }
            )
        ) { backStackEntry ->
            val userId = backStackEntry.arguments?.getInt("userId") ?: 0
            DetailScreen(
                userId = userId,
                onNavigateBack = {
                    navController.popBackStack()
                }
            )
        }
    }
}
