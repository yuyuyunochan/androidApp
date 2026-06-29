package dev.icerock.education.gitview.ui.list

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dev.icerock.education.gitview.data.AppRepository
import dev.icerock.education.gitview.data.Repository
import dev.icerock.education.gitview.data.storage.KeyValueStorage
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class RepositoriesListViewModel(
    private val repository: AppRepository,
    private val storage: KeyValueStorage
) : ViewModel() {

    private val _state = MutableStateFlow<State>(State.Loading)
    val state: StateFlow<State> = _state

    init {
        loadRepositories()
    }

    fun retry() {
        loadRepositories()
    }

    fun logout() {
        storage.authToken = null
    }

    private fun loadRepositories() {
        viewModelScope.launch {
            _state.value = State.Loading
            try {
                val repos = repository.getRepositories()
                _state.value = if (repos.isEmpty()) {
                    State.Empty
                } else {
                    State.Loaded(repos)
                }
            } catch (e: Exception) {
                _state.value = State.Error(e.message ?: "Ошибка загрузки")
            }
        }
    }

    sealed interface State {
        object Loading : State
        data class Loaded(val repos: List<Repository>) : State
        data class Error(val error: String) : State
        object Empty : State
    }
}