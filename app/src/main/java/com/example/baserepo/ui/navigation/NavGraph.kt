package com.example.baserepo.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.baserepo.ui.screen.detail.DetailScreen
import com.example.baserepo.ui.screen.dummy_login_flow.LoginScreen
import com.example.baserepo.ui.screen.home.HomeScreen
import com.example.baserepo.ui.screen.techno_screen.TechnoCompleteRegScreen
import com.example.baserepo.ui.screen.techno_screen.TechnoPreRegScreen
import com.example.baserepo.ui.screen.techno_screen.viewmodel.TechnoViewModel

@Composable
fun NavGraph(
    navController: NavHostController,
) {
    LocalContext.current
    val viewModel: TechnoViewModel = viewModel()

//    LaunchedEffect(Unit) {
//        viewModel.checkAppEntryState(context)
//        viewModel.loadSavedData(context)
//    }
//
//    LaunchedEffect(state.appEntryState) {
//        when (state.appEntryState) {
//
//            AppEntryState.PRE_LAUNCH -> {
//                navController.navigate(MainNav.TechnoPreReg.route) {
//                    popUpTo(0)
//                }
//            }
//
//            AppEntryState.COMPLETE_PRE_BOOKING,
//            AppEntryState.COMPLETED -> {
//                navController.navigate(MainNav.TechnoCompleteReg.route) {
//                    popUpTo(0)
//                }
//            }
//
//            else -> Unit
//        }
//    }


    NavHost(
        navController = navController,
        startDestination = MainNav.Login.route
    ) {

        composable(MainNav.Login.route) {
            LoginScreen(
                onNavigateToHome = { userKey ->

                    navController.navigate(
                        MainNav.Detail.createRoute(userKey)
                    ) {
                        popUpTo(MainNav.Login.route) {
                            inclusive = true
                        }
                        launchSingleTop = true
                    }
                }
            )
        }


        composable(MainNav.TechnoPreReg.route) {
            TechnoPreRegScreen(
                viewModel = viewModel,
                navController = navController
            )
        }

        composable(MainNav.TechnoCompleteReg.route) {
            TechnoCompleteRegScreen(
                viewModel = viewModel,
                navController = navController
            )
        }
        composable(route = MainNav.Home.route) {
            HomeScreen(
                onNavigateToDetail = { userId ->
                    navController.navigate(MainNav.Detail.createRoute(userId.toString()))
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
        composable(
            route = MainNav.Techno.route,
            arguments = listOf(
                navArgument("userId") {
                    type = NavType.StringType
                }
            )
        ) { backStackEntry ->
            val userId = backStackEntry.arguments?.getString("userId") ?: ""
            TechnoPreRegScreen(
                userKey = userId,
                navController = navController
            )
        }
    }
}
