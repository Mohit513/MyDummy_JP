package com.example.baserepo.ui.screen.home

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.baserepo.data.remote.model.UserResponse
import com.example.baserepo.ui.components.emptyView
import com.example.baserepo.ui.components.ErrorView
import com.example.baserepo.ui.components.LoadingIndicator
import com.example.baserepo.ui.viewmodel.MainViewModel
import com.example.baserepo.util.Resource

@Composable
fun HomeScreen(
    onNavigateToDetail: (Int) -> Unit,
    viewModel: MainViewModel = hiltViewModel()
) {
    val usersState by viewModel.usersState.collectAsState()

    when (usersState) {
        is Resource.Loading -> {
            LoadingIndicator()
        }

        is Resource.Success -> {
            val users = (usersState as Resource.Success).data
            if (users.isNullOrEmpty()) {
                emptyView(message = "No users found")
            } else {
                UsersList(
                    users = users,
                    onUserClick = onNavigateToDetail
                )
            }
        }

        is Resource.Error -> {
            ErrorView(
                message = (usersState as Resource.Error).message ?: "Unknown error",
                onRetry = { viewModel.refreshUsers() }
            )
        }
    }
}

@Composable
fun UsersList(
    users: List<UserResponse>,
    onUserClick: (Int) -> Unit
) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(users) { user ->
            UserItem(
                user = user,
                onClick = { onUserClick(user.id) }
            )
        }
    }
}

@Composable
fun UserItem(
    user: UserResponse,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            Text(
                text = user.name,
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurface
            )

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 8.dp),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = user.email,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )

                Text(
                    text = "ID: ${user.id}",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.primary
                )
            }
        }
    }
}
