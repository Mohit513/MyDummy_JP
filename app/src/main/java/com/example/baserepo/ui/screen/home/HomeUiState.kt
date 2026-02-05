package com.example.baserepo.ui.screen.home

import com.example.baserepo.data.remote.model.UserResponse

data class HomeUiState(
    val users: List<UserResponse> = emptyList(),
    val isRefreshing: Boolean = false,
    val message: String? = null
)
