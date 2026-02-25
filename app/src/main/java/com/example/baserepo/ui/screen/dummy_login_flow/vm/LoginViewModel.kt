package com.example.baserepo.ui.screen.dummy_login_flow.vm

import android.util.Log
import androidx.compose.runtime.collectAsState
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.baserepo.ui.screen.dummy_login_flow.state.LoginEffect
import com.example.baserepo.ui.screen.dummy_login_flow.state.LoginEvent
import com.example.baserepo.ui.screen.dummy_login_flow.state.LoginUiState
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

class LoginViewModel @Inject constructor(): ViewModel() {
    private val _uiState = MutableStateFlow(LoginUiState())
    val uiState = _uiState.asStateFlow()

    private val _effect = Channel<LoginEffect>(Channel.BUFFERED)
    val effect = _effect.receiveAsFlow()

    fun onEvent(event: LoginEvent){
        when(event){
            is LoginEvent.UpdateEmail -> {
                _uiState.update { it.copy(userName = event.userName, errorMessage = null)
                }
            }
            is LoginEvent.UpdatePassword -> {
                _uiState.update {
                    it.copy(password = event.password, errorMessage = null)
                }

            }
            is LoginEvent.LoginClicked -> {
                 login()
            }
            is LoginEvent.ClearError -> {
                _uiState.update { it.copy(errorMessage = null) }
            }
        }

    }
    fun login(){
        val current = _uiState.value
        when{
            current.userName?.isBlank() ?: true ->{
                _uiState.update { it.copy(errorMessage = "Email is required") }
                return
            }
            current.password?.isBlank() == true && current.password.length > 6  -> {
                _uiState.update { it.copy(errorMessage = "password is required") }
                return
            }

        }
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, errorMessage = null) }
            delay(1500) // fake delay from my side
            val success = current.userName == "mohit@gmail.com" && current.password == "123456"
            if (success) {
                _uiState.update {
                    it.copy(isLoading = false, isSuccess = true)
                }
                _effect.send(LoginEffect.NavigateToHome)
                Log.d("check status","loginSuccess")

            }
            else{
                _uiState.update { it.copy(isLoading = false, errorMessage = "invalid credential * try mohit@gmail.com and 123456 as pass") }
                _effect.send(LoginEffect.ShowSnackbar("Login Failed"))
            }
        }
    }
}