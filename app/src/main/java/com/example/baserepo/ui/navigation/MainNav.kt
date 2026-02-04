package com.example.baserepo.ui.navigation

sealed class MainNav(val route: String) {
    object Home : MainNav("home")
    object Detail : MainNav("detail/{userId}") {
        fun createRoute(userId: Int) = "detail/$userId"
    }
}
