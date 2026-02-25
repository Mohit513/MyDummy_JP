package com.example.baserepo.ui.navigation.learn_state.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class StateDemoViewModel @Inject constructor() : ViewModel() {
    private val _uiStateItem = MutableStateFlow(
        UiStateModel(itemsList = List(20) {
            DemoItem(
                id = it, title = "Item - #$it"
            )
        }
        )
    )
    val uiState = _uiStateItem.asStateFlow()

    private val _event = MutableSharedFlow<String>()
    val event = _event.asSharedFlow()

    fun toggleItem(id:Int){
        _uiStateItem.update { state ->
          state.copy(itemsList = state.itemsList.map {
              if (id == it.id) it.copy(isSelected = !it.isSelected)
              else it
          })
        }
    }
    fun showSnackBar(){
        viewModelScope.launch {
            _event.emit("Hello from my side")
        }
    }
}

/**todo ui state model **/
data class UiStateModel(
    var itemsList: List<DemoItem> = emptyList(),
    var isLoading: Boolean = false,
)

/** todo demoModel**/
data class DemoItem(
    val id: Int,
    val title: String,
    val isSelected: Boolean = false,
)
