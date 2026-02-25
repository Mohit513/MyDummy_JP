package com.example.baserepo.ui.screen.dummy_login_flow.state

data class LoginUiState(
    val userName: String? = "",
    val password: String? = "",
    val  isLoading: Boolean = false,
    val errorMessage: String? = "",
    val  isSuccess: Boolean = false
)

sealed interface LoginEvent{
    data class UpdateEmail(val userName: String) : LoginEvent
    data class UpdatePassword(val password: String) : LoginEvent
    object LoginClicked : LoginEvent
    object ClearError : LoginEvent
}
// LoginEffect.kt  (one-shot side effects: navigation, toast...)
sealed class LoginEffect {
    object NavigateToHome : LoginEffect()
    data class ShowSnackbar(val message: String) : LoginEffect()
}

