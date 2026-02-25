package com.example.baserepo.ui.bottom_nav.viewmodel

import androidx.compose.runtime.State
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor() : ViewModel() {
   private val _state = mutableStateOf(HomeState())
    val state: State<HomeState> = _state

    init {
        viewModelScope.launch {
            delay(600)
            _state.value = HomeState(
                greeting = "Hello Mohit buddy",
                lastBooking = "12 feb XcsG Apartment"
            )
        }
    }
}

data class HomeState(
    val isLoading: Boolean = true,
    val greeting: String = "",
    val lastBooking: String = ""
)

@HiltViewModel
class ProfileViewModel @Inject constructor() : ViewModel() {
    val name = "Mohit"
    val location = "Bhopal, Madhya Pradesh"
    val joined = "January 2024"
}


@HiltViewModel
class SettingsViewModel @Inject constructor() : ViewModel() {
    var darkTheme by mutableStateOf(false)
}