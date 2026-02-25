package com.example.baserepo.ui.screen.learn_collection

import android.annotation.SuppressLint
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.Button
import androidx.compose.material.Divider
import androidx.compose.material.Scaffold
import androidx.compose.material.Text
import androidx.compose.material.TopAppBar
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@SuppressLint("RememberReturnType")
@Composable
fun LearnCollectionTransformation() {
    val listNames = listOf("Mohit", "MOhini", "Mihit")
    listNames.map { it.uppercase() }
    val users = remember {
        listOf(
            User(id = 1, names = "Mohit", age = 23, isActive = true),
            User(id = 2, names = "Amit", age = 25, isActive = false),
            User(id = 3, names = "Sanjana", age = 21, isActive = false),
            User(id = 4, names = "Teju", age = 22, isActive = true),
            User(id = 5, names = "Mohit", age = 23, isActive = false)
        )
    }
    var showOnlyActive by remember { mutableStateOf(false) }
    var sortByAge by remember { mutableStateOf(false) }

    val transformedList = remember(users, showOnlyActive, sortByAge) {
        users
            .let { list ->
                if (showOnlyActive) list.filter { it.isActive }
                else list
            }
            .let { list ->
                if (sortByAge) list.sortedBy { it.age }
                else list
            }
            .map { user ->
                user.copy(names = user.names.uppercase())
            }
    }
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Compose Collection Demo") }
            )
        }
    ) { padding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            Text("Total Users: ${transformedList.size}")

            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {

                Button(onClick = { showOnlyActive = !showOnlyActive }) {
                    Text(if (showOnlyActive) "Show All" else "Only Active")
                }

                Button(onClick = { sortByAge = !sortByAge }) {
                    Text(if (sortByAge) "Clear Sort" else "Sort by Age")
                }
            }

            Divider()

            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(
                    items = transformedList,
                    key = { it.id }
                ) { user ->

                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        elevation = CardDefaults.cardElevation(4.dp)
                    ) {
                        Column(
                            modifier = Modifier.padding(12.dp)
                        ) {
                            Text("Name: ${user.names}")
                            Text("Age: ${user.age}")
                            Text("Status: ${if (user.isActive) "Active" else "Inactive"}")
                        }
                    }
                }
            }
        }
    }
}


//    Column(
//        modifier = Modifier
//            .fillMaxSize()
//            .padding(12.dp),
//        horizontalAlignment = Alignment.CenterHorizontally,
//        verticalArrangement = Arrangement.Center
//    ) {
//        listNames.forEach {
//            Text(text = it)
//        }
//        Spacer(modifier = Modifier.height(8.dp))
//
//        names.forEach { it->
//            Text(text = it)
//        }
//        Spacer(modifier = Modifier.height(8.dp))
//
//        names.forEach { it->
//            val valueNames = it.lowercase()
//            Text(text = valueNames)
//        }
//        Spacer(modifier = Modifier.height(8.dp))
//        Button(onClick = { count++}) {
//            Text(text = "dabao: $count")
//        }


data class User(
    val id: Int,
    val names: String,
    val age: Int,
    val isActive: Boolean,
)