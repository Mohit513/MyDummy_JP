package com.example.baserepo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.baserepo.ui.screen.cards.MyCommonCard
import com.example.baserepo.ui.theme.BaseRepoTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
       // enableEdgeToEdge()
        setContent {
//            Myapp()
            BaseRepoTheme {
                MyCommonCard()
            }
        }
    }
}
