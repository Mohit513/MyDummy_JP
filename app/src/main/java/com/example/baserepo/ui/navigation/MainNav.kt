package com.example.baserepo.ui.navigation

sealed class MainNav(val route: String) {
    object Login : MainNav("login")
    object Home : MainNav("home")
    object Detail : MainNav("detail/{userId}") {
        fun createRoute(userId: String) = "detail/$userId"
    }
    object Techno : MainNav("techno/{userId}"){
        fun createRoute(userId: Int) = "techno/$userId"
    }
    object TechnoPreReg : MainNav("techno_pre_reg")

    object TechnoCompleteReg : MainNav("techno_complete_reg")
}
