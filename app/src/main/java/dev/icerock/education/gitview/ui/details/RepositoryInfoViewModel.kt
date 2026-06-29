package dev.icerock.education.gitview.ui.details

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dev.icerock.education.gitview.data.AppRepository
import dev.icerock.education.gitview.data.Repository
import dev.icerock.education.gitview.data.storage.KeyValueStorage
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class RepositoryInfoViewModel(
    private val repository: AppRepository,
    private val storage: KeyValueStorage,
    private val ownerName: String,
    private val repoName: String
) : ViewModel() {

    private val _state = MutableStateFlow<State>(State.Loading)
    val state: StateFlow<State> = _state

    init {
        loadRepo()
    }

    fun retry() {
        loadRepo()
    }

    fun logout() {
        storage.authToken = null
    }

    private fun loadRepo() {
        viewModelScope.launch {
            _state.value = State.Loading
            try {
                val repo = repository.getRepository(ownerName, repoName)
                _state.value = State.Loaded(repo, ReadmeState.Loading)
                loadReadme(repo)
            } catch (e: Exception) {
                _state.value = State.Error(e.message ?: "Ошибка")
            }
        }
    }

    private suspend fun loadReadme(repo: Repository) {
        try {
            val readme = repository.getRepositoryReadme(
                ownerName, repoName, repo.defaultBranch
            )
            val current = _state.value
            if (current is State.Loaded) {
                _state.value = current.copy(readmeState = ReadmeState.Loaded(readme))
            }
        } catch (e: Exception) {
            val current = _state.value
            if (current is State.Loaded) {
                _state.value = current.copy(readmeState = ReadmeState.Empty)
            }
        }
    }

    sealed interface State {
        object Loading : State
        data class Error(val error: String) : State
        data class Loaded(val repo: Repository, val readmeState: ReadmeState) : State
    }

    sealed interface ReadmeState {
        object Loading : ReadmeState
        object Empty : ReadmeState
        data class Error(val error: String) : ReadmeState
        data class Loaded(val markdown: String) : ReadmeState
    }
}