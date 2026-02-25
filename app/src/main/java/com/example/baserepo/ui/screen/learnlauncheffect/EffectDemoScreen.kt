package com.example.baserepo.ui.screen.learnlauncheffect

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.Scaffold
import androidx.compose.material.SnackbarHost
import androidx.compose.material.SnackbarHostState
import androidx.compose.material.Text
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@Composable
fun EffectDemoScreen(){
    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()
    var counter by rememberSaveable { mutableStateOf(0) }
    var userKey by rememberSaveable { mutableStateOf("1") }

    val latestCounter by rememberUpdatedState(counter)
    // 1 LaunchedEffect - runs once on first composition
    LaunchedEffect(Unit) {
        println("Screen First Time Opened")
    }

    //  LaunchedEffect with key
    LaunchedEffect(userKey) {
        println("UserId changed → Fetch user $userKey")
        delay(1000)
    }

//    DisposableEffect
    DisposableEffect(Unit) {
        println("Listener Registered")

        onDispose {
            println("Listener Removed")
        }
    }


    //  SideEffect - runs after every recomposition
    SideEffect {
        println("Recomposition happened")
    }

    //  LaunchedEffect + rememberUpdatedState example
    LaunchedEffect(Unit) {
        delay(5000)
        println("Latest Counter after 5 sec: $latestCounter")
    }

    Scaffold(
        snackbarHost = { SnackbarHost(snackbarHostState) }
    ) { padding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {

            Text("Effect Demo Screen", style = MaterialTheme.typography.bodyMedium )

            Text("Counter: $counter")

            Button(onClick = {
                counter++
            }) {
                Text("Increase Counter")
            }

            Button(onClick = {
                userKey = (userKey.toInt() + 1).toString()
            }) {
                Text("Change UserId (Triggers LaunchedEffect)")
            }

            Button(onClick = {
                scope.launch {
                    snackbarHostState.showSnackbar("Snackbar from rememberCoroutineScope")
                }
            }) {
                Text("Show Snackbar")
            }
        }
    }
}