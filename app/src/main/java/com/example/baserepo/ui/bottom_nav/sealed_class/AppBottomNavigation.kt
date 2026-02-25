package com.example.baserepo.ui.bottom_nav.sealed_class


sealed class AppBottomNavigation(val route: String) {
    data object Home : AppBottomNavigation("home")
    data object Profile : AppBottomNavigation("profile")
    data object Settings : AppBottomNavigation("settings")

    companion object {
        val bottomNavItems = listOf(Home, Profile, Settings)
    }
}