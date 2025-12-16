package com.pessoto.githublistcompose.feature.repositories.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.PagingData
import androidx.paging.cachedIn
import androidx.paging.map
import com.pessoto.githublistcompose.core.presentation.StateHandler
import com.pessoto.githublistcompose.core.presentation.StateHandlerDelegate
import com.pessoto.githublistcompose.feature.repositories.domain.repository.RepositoriesRepository
import com.pessoto.githublistcompose.ui.extension.toAbbreviatedString
import com.pessoto.githublistcompose.ui.molecule.ErrorHandler
import com.pessoto.githublistcompose.ui.molecule.RepositoryItemArguments
import com.pessoto.githublistcompose.ui.organism.LoadingState
import com.pessoto.githublistcompose.ui.util.TextContentType
import com.pessoto.githublistcompose.ui.util.getHandleError
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.launch

sealed class RepositoriesViewEvent {
    data object OnInit : RepositoriesViewEvent()
    data class OnLongClick(val repositoryUrl: String) : RepositoriesViewEvent()
}

data class RepositoriesViewState(
    val loadingState: LoadingState = LoadingState.Loaded,
    val errorHandler: ErrorHandler? = null,
    val lazyRepositories: StateFlow<PagingData<RepositoryItemArguments>> = MutableStateFlow(
        PagingData.empty()
    ),
)

sealed class RepositoriesEvent {
    data class NavigateToGitHub(val repositoryUrl: String) : RepositoriesEvent()
}

internal class RepositoriesViewModel(
    private val language: String,
    private val repository: RepositoriesRepository,
    private val dispatcher: CoroutineDispatcher = Dispatchers.IO
) : ViewModel(),
    StateHandler<RepositoriesViewState, RepositoriesEvent> by StateHandlerDelegate(
        initialState = RepositoriesViewState(loadingState = LoadingState.Loading)
    ) {

    init {
        setupStateHandler(viewModelScope)
    }

    fun dispatch(event: RepositoriesViewEvent) {
        when (event) {
            is RepositoriesViewEvent.OnInit -> {
                fetchRepositories()
            }
            is RepositoriesViewEvent.OnLongClick -> {
                sendEvent(RepositoriesEvent.NavigateToGitHub(event.repositoryUrl))
            }
        }
    }

    private fun fetchRepositories() {
        viewModelScope.launch(dispatcher) {
            repository.fetchRepositories(language)
                .onStart {
                    changeState(
                        currentState().copy(
                            loadingState = LoadingState.Loading,
                            errorHandler = null
                        )
                    )
                }.catch {
                    handleError(it)
                }
                .cachedIn(viewModelScope)
                .collect { repositories ->
                    val arguments = repositories.map {
                        RepositoryItemArguments(
                            id = it.id,
                            name = TextContentType.Text(it.name),
                            stars = it.stars.toAbbreviatedString(),
                            forks = it.forks.toAbbreviatedString(),
                            ownerName = TextContentType.Text(it.owner.name),
                            ownerAvatarUrl = it.owner.urlAvatar,
                            onClick = {},
                            onLongClick = {
                                dispatch(RepositoriesViewEvent.OnLongClick(it.urlRepository))
                            }
                        )
                    }
                    changeState(
                        RepositoriesViewState(
                            errorHandler = null,
                            loadingState = LoadingState.Loaded,
                            lazyRepositories = MutableStateFlow(arguments).asStateFlow()
                        )
                    )
                }
        }
    }

    private fun handleError(throwable: Throwable) {
        val errorHandler = getHandleError(throwable) {
            dispatch(RepositoriesViewEvent.OnInit)
        }
        changeState(
            currentState().copy(
                loadingState = LoadingState.Loaded,
                errorHandler = errorHandler
            )
        )
    }
}
