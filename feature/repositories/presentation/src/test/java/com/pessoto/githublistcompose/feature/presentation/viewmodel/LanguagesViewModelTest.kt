package com.pessoto.githublistcompose.feature.presentation.viewmodel

import app.cash.turbine.test
import com.pessoto.githublistcompose.feature.repositories.domain.repository.LanguagesRepository
import com.pessoto.githublistcompose.feature.repositories.presentation.viewmodel.LanguagesViewEvent
import com.pessoto.githublistcompose.feature.repositories.presentation.viewmodel.LanguagesViewModel
import com.pessoto.githublistcompose.ui.organism.LoadingState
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
class LanguagesViewModelTest {

    @MockK
    private lateinit var repository: LanguagesRepository

    private lateinit var viewModel: LanguagesViewModel

    @Before
    fun setUp() {
        MockKAnnotations.init(this)
        Dispatchers.setMain(UnconfinedTestDispatcher())
    }

    @Test
    fun testOnInitSuccessUpdatesViewStateWithLanguages() = runTest {
        val languages = Constants.languages
        coEvery { repository.fetchLanguages() } returns flowOf(languages)
        viewModel = LanguagesViewModel(repository, UnconfinedTestDispatcher())

        viewModel.viewState.test {
            viewModel.dispatch(LanguagesViewEvent.OnInit)

            val loadingState = awaitItem()
            assertTrue { loadingState.loadingState == LoadingState.Loading }
            assertTrue { loadingState.languages.isEmpty() }
            assertTrue { loadingState.errorHandler == null }

            val successState = awaitItem()
            assertTrue { successState.errorHandler == null }
            assertTrue { successState.loadingState == LoadingState.Loaded }
            assertTrue { successState.languages == languages }
        }
    }

    @Test
    fun testOnInitGenericErrorUpdatesViewStateWithError() = runTest {
        coEvery { repository.fetchLanguages() } returns flow { throw Exception("") }
        viewModel = LanguagesViewModel(repository, UnconfinedTestDispatcher())

        viewModel.viewState.test {
            viewModel.dispatch(LanguagesViewEvent.OnInit)

            val loadingState = awaitItem()
            assertTrue { loadingState.loadingState == LoadingState.Loading }
            assertTrue { loadingState.languages.isEmpty() }
            assertTrue { loadingState.errorHandler == null }

            val errorState = awaitItem()
            assertTrue { errorState.errorHandler != null }
            assertTrue { errorState.loadingState == LoadingState.Loaded }
            assertTrue { errorState.languages.isEmpty() }
        }
    }

    @Test
    fun testOnInitIOExceptionUpdatesViewStateWithNetworkError() = runTest {
        coEvery { repository.fetchLanguages() } returns flow { throw IOException("") }
        viewModel = LanguagesViewModel(repository, UnconfinedTestDispatcher())

        viewModel.viewState.test {
            viewModel.dispatch(LanguagesViewEvent.OnInit)

            val loadingState = awaitItem()
            assertTrue { loadingState.loadingState == LoadingState.Loading }
            assertTrue { loadingState.languages.isEmpty() }
            assertTrue { loadingState.errorHandler == null }

            val errorState = awaitItem()
            assertTrue { errorState.errorHandler != null }
            assertTrue { errorState.loadingState == LoadingState.Loaded }
            assertTrue { errorState.languages.isEmpty() }
        }
    }

    private object Constants {
        val languages = listOf("Kotlin", "Java", "Swift")
    }
}
