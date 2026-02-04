package com.example.baserepo.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.baserepo.data.remote.model.UserResponse
import com.example.baserepo.data.repository.MainRepository
import com.example.baserepo.util.Resource
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MainViewModel @Inject constructor(
    private val repository: MainRepository
) : ViewModel() {

    private val _usersState = MutableStateFlow<Resource<List<UserResponse>>>(Resource.Loading())
    val usersState: StateFlow<Resource<List<UserResponse>>> = _usersState.asStateFlow()

    private val _localUsersState = MutableStateFlow<List<UserResponse>>(emptyList())
    val localUsersState: StateFlow<List<UserResponse>> = _localUsersState.asStateFlow()

    init {
        fetchUsers()
    }

    fun fetchUsers() {
        viewModelScope.launch {
            repository.getUsers().collect { resource ->
                _usersState.value = resource
            }
        }
    }

    fun getUsersFromDatabase() {
        viewModelScope.launch {
            repository.getUsersFromDb().collect { users ->
                _localUsersState.value = users
            }
        }
    }

    fun clearUsers() {
        viewModelScope.launch {
            repository.clearUsers()
            _localUsersState.value = emptyList()
        }
    }

    fun refreshUsers() {
        _usersState.value = Resource.Loading()
        fetchUsers()
    }
}
