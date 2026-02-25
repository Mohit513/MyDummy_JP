package com.example.baserepo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.example.baserepo.ui.components.ImageSourceBottomSheet
import com.example.baserepo.ui.navigation.NavGraph
import com.example.baserepo.ui.theme.BaseRepoTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            var isDarkMode by rememberSaveable { mutableStateOf(false) }
            val navController = rememberNavController()
            BaseRepoTheme(
                darkTheme = isDarkMode,
                dynamicColor = true
            ) {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
//                    SampleMenus()
                      NavGraph(navController = navController)
//                    LoginScreen()
//                    LearnCollectionTransformation()
//                    EffectDemoScreen()
//                    UserCoroutinesScreen()
//                    StateDemoScreen()
//                    myStateScreen()
//                    Screen()
//                    MainScreen(
//                        isDarkMode = isDarkMode,
//                        onDarkModeChange = { newValue -> isDarkMode = newValue }
//                    )
                }
            }
        }
    }
}
