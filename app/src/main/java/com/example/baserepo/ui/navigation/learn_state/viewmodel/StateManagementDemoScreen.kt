package com.example.baserepo.ui.navigation.learn_state.viewmodel

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.TopAppBar
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.baserepo.ui.navigation.learn_state.CounterSection
import com.example.baserepo.ui.navigation.learn_state.DemoItemRow
import com.example.baserepo.ui.navigation.learn_state.DerivedStateSection
import com.example.baserepo.ui.navigation.learn_state.FormSection

@Composable
fun StateDemoScreen(viewModel: StateDemoViewModel = viewModel()){
  val uiState by viewModel.uiState.collectAsState()
    val snackBarHostState = remember { SnackbarHostState() }

    //one time event - -
    LaunchedEffect(Unit){
        viewModel.event.collect{message->
            snackBarHostState.showSnackbar(message)
        }
    }
    Scaffold(
        snackbarHost = { SnackbarHost(snackBarHostState) },
        topBar = {
            TopAppBar(
                title =  {Text("My State Screen", style = MaterialTheme.typography.titleLarge)},
                backgroundColor = MaterialTheme.colorScheme.primary
            )
        }
    ) {paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ){
            item { CounterSection() }

            item { FormSection() }

            item { DerivedStateSection() }

            item {
                Button(
                    onClick = { viewModel.showSnackBar() },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Trigger One-Time Snackbar Event")
                }
            }

            item {
                Text(
                    text = "LazyColumn with State Splitting",
                    style = MaterialTheme.typography.titleMedium
                )
            }

            items(
                items = uiState.itemsList,
                key = { it.id }
            ) { item ->
                DemoItemRow(
                    item = item,
                    onClick = { viewModel.toggleItem(item.id) }
                )
            }
        }
    }
}