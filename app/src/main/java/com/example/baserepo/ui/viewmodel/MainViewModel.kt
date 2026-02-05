package com.example.baserepo.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.baserepo.ui.screen.home.HomeUiState
import com.example.baserepo.data.repository.MainRepository
import com.example.baserepo.util.ApiResult
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MainViewModel @Inject constructor(
    private val repository: MainRepository
) : ViewModel() {

    private val refreshState = MutableStateFlow<ApiResult<Unit>>(ApiResult.Success(Unit))

    private val usersFlow = repository.observeUsers()

    val uiState: StateFlow<HomeUiState> = combine(usersFlow, refreshState) { users, refresh ->
        HomeUiState(
            users = users,
            isRefreshing = refresh is ApiResult.Loading,
            message = when (refresh) {
                is ApiResult.NoInternet -> "No internet (showing saved data)"
                is ApiResult.HttpError -> refresh.message
                is ApiResult.Failure -> refresh.throwable.localizedMessage ?: "Something went wrong"
                else -> null
            }
        )
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), HomeUiState())

    fun refresh() {
        viewModelScope.launch {
            repository.refreshUsers().collect { refreshState.value = it }
        }
    }

    fun clearMessage() {
        refreshState.value = ApiResult.Success(Unit)
    }

    init {
        refresh()
    }
}
