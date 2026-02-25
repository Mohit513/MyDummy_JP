package com.example.baserepo.ui.screen.learn_coroutines

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.baserepo.ui.screen.learn_coroutines.viewmodel.UserStateViewModel
import com.example.baserepo.ui.theme.Parsely

/** todo Coroutines + Flow + Compose **/

@Composable
fun UserCoroutinesScreen(viewModel : UserStateViewModel = viewModel()){
    val users by viewModel.uiState.collectAsStateWithLifecycle()
    LaunchedEffect(Unit)
    {
        viewModel.loadUsers() //coroutine start
    }
    LazyColumn {
        items(users) {user->
            Column(modifier = Modifier.fillMaxSize()
                .padding(top = 42.dp),
                verticalArrangement = Arrangement.SpaceEvenly,
                horizontalAlignment = Alignment.CenterHorizontally) {
                Text(text = user)
                Spacer(modifier = Modifier.height(12.dp).background(Parsely))
            }
        }
    }
}