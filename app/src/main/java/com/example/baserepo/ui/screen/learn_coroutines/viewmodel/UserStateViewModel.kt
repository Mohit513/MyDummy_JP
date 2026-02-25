package com.example.baserepo.ui.screen.learn_coroutines.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.baserepo.ui.screen.learn_coroutines.repository.UserRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class UserStateViewModel(private val userRepository: UserRepository = UserRepository())
    : ViewModel() {
    private val _uiState = MutableStateFlow<List<String>>(emptyList())
    val uiState = _uiState.asStateFlow()

    fun loadUsers(){
        viewModelScope.launch {
//            supervisorScope {  }
            // better for
            //network call suspend
            // not block the thread
            val users = userRepository.fetchUser()   //calling data holder repository
            _uiState.value = users   //update data
        }
    }
}