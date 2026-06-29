package dev.icerock.education.gitview.ui.auth

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableSharedFlow
import dev.icerock.education.gitview.data.AppRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class AuthViewModel(
    private val repository: AppRepository
) : ViewModel() {

    val token = MutableStateFlow("")
    private val _state = MutableStateFlow<State>(State.Idle)
    val state: StateFlow<State> = _state

    private val _actions = MutableSharedFlow<Action>()
    val actions: Flow<Action> = _actions

    fun onSignButtonPressed() {
        val currentToken = token.value

        if (currentToken.isBlank()) {
            _state.value = State.InvalidInput("Токен не может быть пустым")
            return
        }

        viewModelScope.launch {
            _state.value = State.Loading
            try {
                repository.signIn(currentToken)
                _actions.emit(Action.RouteToMain)
            } catch (e: Exception) {
                _actions.emit(Action.ShowError(e.message ?: "Ошибка авторизации"))
                _state.value = State.Idle
            }
        }
    }

    sealed interface State {
        object Idle : State
        object Loading : State
        data class InvalidInput(val reason: String) : State
    }

    sealed interface Action {
        data class ShowError(val message: String) : Action
        object RouteToMain : Action
    }
}