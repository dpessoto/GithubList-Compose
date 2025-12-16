package com.pessoto.githublistcompose.feature.presentation.viewmodel

import androidx.paging.PagingData
import app.cash.turbine.test
import com.pessoto.githublistcompose.feature.repositories.domain.repository.RepositoriesRepository
import com.pessoto.githublistcompose.feature.repositories.presentation.viewmodel.RepositoriesEvent
import com.pessoto.githublistcompose.feature.repositories.presentation.viewmodel.RepositoriesViewEvent
import com.pessoto.githublistcompose.feature.repositories.presentation.viewmodel.RepositoriesViewModel
import com.pessoto.githublistcompose.ui.organism.LoadingState
import com.pessoto.githublistcompose.util.collectPagingDataItems
import io.mockk.MockKAnnotations
import io.mockk.coEvery
import io.mockk.impl.annotations.MockK
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.Before
import org.junit.Test
import java.io.IOException
import kotlin.test.assertTrue

@OptIn(ExperimentalCoroutinesApi::class)
class RepositoriesViewModelTest {

    @MockK
    private lateinit var repository: RepositoriesRepository

    private lateinit var viewModel: RepositoriesViewModel

    @Before
    fun setUp() {
        MockKAnnotations.init(this)
        Dispatchers.setMain(UnconfinedTestDispatcher())
    }

    @Test
    fun `GIVEN Language WHEN OnInit THEN should update ViewState`() = runTest {
        val language = "kotlin"
        val repositories = PagingData.from(Constants.repositories)
        coEvery { repository.fetchRepositories(language) } returns flowOf(repositories)
        viewModel = RepositoriesViewModel(language, repository, UnconfinedTestDispatcher())

        viewModel.viewState.test {
            viewModel.dispatch(RepositoriesViewEvent.OnInit)

            val loadingState = awaitItem()
            assertTrue { loadingState.loadingState == LoadingState.Loading }
            val loadingItems = collectPagingDataItems(loadingState.lazyRepositories.value)
            assertTrue { loadingItems.isEmpty() }
            assertTrue { loadingState.errorHandler == null }

            val successState = awaitItem()
            assertTrue { successState.errorHandler == null }
            assertTrue { successState.loadingState == LoadingState.Loaded }
            val items = collectPagingDataItems(successState.lazyRepositories.value)
            assertTrue { items.size == 1 }
            assertTrue { items[0].id == 1L }
        }
    }

    @Test
    fun `GIVEN Language WHEN OnInit THEN should update ViewState generic error`() = runTest {
        val language = "kotlin"
        coEvery { repository.fetchRepositories(language) } returns flow { throw Exception("") }
        viewModel = RepositoriesViewModel(language, repository, UnconfinedTestDispatcher())

        viewModel.viewState.test {
            viewModel.dispatch(RepositoriesViewEvent.OnInit)

            val loadingState = awaitItem()
            assertTrue { loadingState.loadingState == LoadingState.Loading }
            val loadingItems = collectPagingDataItems(loadingState.lazyRepositories.value)
            assertTrue { loadingItems.isEmpty() }
            assertTrue { loadingState.errorHandler == null }

            val errorState = awaitItem()
            assertTrue { errorState.errorHandler != null }
            assertTrue { errorState.loadingState == LoadingState.Loaded }
            val errorItems = collectPagingDataItems(errorState.lazyRepositories.value)
            assertTrue { errorItems.isEmpty() }
        }
    }

    @Test
    fun `GIVEN Language WHEN OnInit THEN should update ViewState IOException error`() = runTest {
        val language = "kotlin"
        coEvery { repository.fetchRepositories(language) } returns flow { throw IOException("") }
        viewModel = RepositoriesViewModel(language, repository, UnconfinedTestDispatcher())

        viewModel.viewState.test {
            viewModel.dispatch(RepositoriesViewEvent.OnInit)

            val loadingState = awaitItem()
            assertTrue { loadingState.loadingState == LoadingState.Loading }
            val loadingItems = collectPagingDataItems(loadingState.lazyRepositories.value)
            assertTrue { loadingItems.isEmpty() }
            assertTrue { loadingState.errorHandler == null }

            val errorState = awaitItem()
            assertTrue { errorState.errorHandler != null }
            assertTrue { errorState.loadingState == LoadingState.Loaded }
            val errorItems = collectPagingDataItems(errorState.lazyRepositories.value)
            assertTrue { errorItems.isEmpty() }
        }
    }

    @Test
    fun `GIVEN OnLongClick WHEN Repository is clicked THEN should NavigateToGitHub`() = runTest {
        val language = "kotlin"
        val repositories = PagingData.from(Constants.repositories)
        coEvery { repository.fetchRepositories(language) } returns flowOf(repositories)
        viewModel = RepositoriesViewModel(language, repository, UnconfinedTestDispatcher())

        viewModel.event.test {
            viewModel.dispatch(RepositoriesViewEvent.OnInit)
            viewModel.dispatch(RepositoriesViewEvent.OnLongClick(""))

            val event = expectMostRecentItem()
            assertTrue { event is RepositoriesEvent.NavigateToGitHub }
        }
    }
}
