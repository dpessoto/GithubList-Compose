package com.pessoto.githublistcompose.feature.repositories.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.pessoto.githublistcompose.core.presentation.StateHandler
import com.pessoto.githublistcompose.core.presentation.StateHandlerDelegate
import com.pessoto.githublistcompose.feature.repositories.domain.repository.LanguagesRepository
import com.pessoto.githublistcompose.ui.molecule.ErrorHandler
import com.pessoto.githublistcompose.ui.organism.LoadingState
import com.pessoto.githublistcompose.ui.util.getHandleError
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.launch

sealed class LanguagesViewEvent {
    data object OnInit : LanguagesViewEvent()
}

data class LanguagesViewState(
    val loadingState: LoadingState = LoadingState.Loaded,
    val errorHandler: ErrorHandler? = null,
    val languages: List<String> = emptyList(),
)

class LanguagesViewModel(
    private val repository: LanguagesRepository,
    private val dispatcher: CoroutineDispatcher = Dispatchers.IO
) : ViewModel(),
    StateHandler<LanguagesViewState, Unit> by StateHandlerDelegate(
        initialState = LanguagesViewState(loadingState = LoadingState.Loading)
    ) {

    init {
        setupStateHandler(viewModelScope)
    }

    fun dispatch(event: LanguagesViewEvent) {
        when (event) {
            is LanguagesViewEvent.OnInit -> {
                fetchLanguages()
            }
        }
    }

    private fun fetchLanguages() {
        viewModelScope.launch(dispatcher) {
            repository.fetchLanguages()
                .onStart {
                    changeState(
                        currentState().copy(
                            loadingState = LoadingState.Loading,
                            errorHandler = null
                        )
                    )
                }.catch {
                    handleError(it)
                }.collect { languages ->
                    changeState(
                        LanguagesViewState(
                            errorHandler = null,
                            loadingState = LoadingState.Loaded,
                            languages = languages
                        )
                    )
                }
        }
    }

    private fun handleError(throwable: Throwable) {
        val errorHandler = getHandleError(throwable) {
            dispatch(LanguagesViewEvent.OnInit)
        }
        changeState(
            currentState().copy(
                loadingState = LoadingState.Loaded,
                errorHandler = errorHandler
            )
        )
    }
}
