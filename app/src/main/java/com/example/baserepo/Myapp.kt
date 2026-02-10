package com.example.baserepo

import androidx.compose.runtime.Composable
import androidx.navigation.compose.rememberNavController
import com.example.baserepo.ui.navigation.NavGraph
import com.example.baserepo.ui.theme.BaseRepoTheme

@Composable
fun Myapp() {
    BaseRepoTheme {
        val navController = rememberNavController()
        NavGraph(navController = navController)
    }
}

