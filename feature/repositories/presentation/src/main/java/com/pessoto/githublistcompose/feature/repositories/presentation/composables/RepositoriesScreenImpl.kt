package com.pessoto.githublistcompose.feature.repositories.presentation.composables

import android.content.Intent
import android.content.res.Configuration
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.grid.rememberLazyGridState
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.PreviewScreenSizes
import androidx.compose.ui.unit.dp
import androidx.core.net.toUri
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.pessoto.githublistcompose.core.presentation.collectAsEffect
import com.pessoto.githublistcompose.feature.repositories.presentation.viewmodel.RepositoriesEvent.NavigateToGitHub
import com.pessoto.githublistcompose.feature.repositories.presentation.viewmodel.RepositoriesViewEvent.OnInit
import com.pessoto.githublistcompose.feature.repositories.presentation.viewmodel.RepositoriesViewModel
import com.pessoto.githublistcompose.navigation.feature.RepositoriesScreen
import com.pessoto.githublistcompose.ui.DefaultContentPadding
import com.pessoto.githublistcompose.ui.Padding
import com.pessoto.githublistcompose.ui.Spacing
import com.pessoto.githublistcompose.ui.atom.BoxSkeleton
import com.pessoto.githublistcompose.ui.molecule.ErrorHandler
import com.pessoto.githublistcompose.ui.molecule.RepositoryItem
import com.pessoto.githublistcompose.ui.molecule.RepositoryItemArguments
import com.pessoto.githublistcompose.ui.organism.GitHubListScaffold
import com.pessoto.githublistcompose.ui.organism.LoadingState
import com.pessoto.githublistcompose.ui.theme.GithubListComposeThemePreview
import com.pessoto.githublistcompose.ui.util.TextContentType
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.filterNotNull
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch
import org.koin.androidx.compose.koinViewModel
import org.koin.core.parameter.parametersOf

internal class RepositoriesScreenImpl : RepositoriesScreen {

    @Composable
    override fun Content() {
        RepositoriesScreen()
    }
}

@Composable
private fun RepositoriesScreen(
    language: String = "kotlin",
    viewModel: RepositoriesViewModel = koinViewModel(parameters = { parametersOf(language) })
) {
    val context = LocalContext.current
    val viewState = viewModel.viewState.collectAsStateWithLifecycle(viewModel.currentState()).value
    viewModel.event.collectAsEffect {
        when (it) {
            is NavigateToGitHub -> {
                context.startActivity(Intent(Intent.ACTION_VIEW, it.repositoryUrl.toUri()))
            }
        }
    }

    LaunchedEffect(language) {
        viewModel.dispatch(OnInit)
    }

    RepositoriesScreenContent(
        loadingState = viewState.loadingState,
        errorHandler = viewState.errorHandler,
        repositories = viewState.repositories,
    )
}

@OptIn(ExperimentalFoundationApi::class)
@Composable
private fun RepositoriesScreenContent(
    loadingState: LoadingState,
    errorHandler: ErrorHandler?,
    repositories: List<RepositoryItemArguments>,
) {
    val configuration = LocalConfiguration.current
    val isLandscape = configuration.orientation == Configuration.ORIENTATION_LANDSCAPE
    val coroutineScope = rememberCoroutineScope()

    var firstVisibleKey by rememberSaveable { mutableStateOf<Long?>(null) }

    val listState = rememberLazyListState()
    val gridState = rememberLazyGridState()

    fun getVisibleIndex(): Int =
        if (isLandscape) gridState.firstVisibleItemIndex else listState.firstVisibleItemIndex

    fun scrollToIndex(index: Int) {
        coroutineScope.launch {
            if (isLandscape) gridState.scrollToItem(index) else listState.scrollToItem(index)
        }
    }

    LaunchedEffect(isLandscape, repositories) {
        if (repositories.isEmpty()) return@LaunchedEffect
        snapshotFlow { getVisibleIndex() }
            .map { index -> repositories.getOrNull(index)?.id }
            .filterNotNull()
            .distinctUntilChanged()
            .collectLatest { id: Long? ->
                firstVisibleKey = id
            }
    }

    LaunchedEffect(isLandscape, repositories, firstVisibleKey) {
        if (repositories.isEmpty()) return@LaunchedEffect
        val index = firstVisibleKey?.let { key -> repositories.indexOfFirst { it.id == key } }
            .takeIf { it != null && it >= 0 } ?: 0
        if (getVisibleIndex() != index) scrollToIndex(index)
    }

    GitHubListScaffold(
        loadingState = loadingState,
        errorHandler = errorHandler,
        loadingContent = { RepositoriesSkeleton(Modifier.padding(it), isLandscape) },
    ) { paddingValues ->
        if (isLandscape) {
            LazyVerticalGrid(
                state = gridState,
                columns = GridCells.Fixed(2),
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
                    .padding(horizontal = Padding.Horizontal),
                horizontalArrangement = Arrangement.spacedBy(Spacing.Small),
                verticalArrangement = Arrangement.spacedBy(Spacing.Small)
            ) {
                items(repositories, key = { it.id }) { repository ->
                    RepositoryItem(modifier = Modifier.fillMaxWidth(), arguments = repository)
                }
            }
        } else {
            LazyColumn(
                state = listState,
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
                    .padding(horizontal = Padding.Horizontal),
                verticalArrangement = Arrangement.spacedBy(Spacing.Small)
            ) {
                items(repositories, key = { it.id }) { repository ->
                    RepositoryItem(arguments = repository)
                }
            }
        }
    }
}

@OptIn(ExperimentalFoundationApi::class)
@Composable
private fun RepositoriesSkeleton(modifier: Modifier, isLandscape: Boolean = false) {
    if (isLandscape) {
        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            modifier = modifier
                .fillMaxSize()
                .padding(DefaultContentPadding),
            verticalArrangement = Arrangement.spacedBy(Spacing.Small),
            horizontalArrangement = Arrangement.spacedBy(Spacing.Small)
        ) {
            items(10) {
                BoxSkeleton(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(88.dp)
                )
            }
        }
    } else {
        LazyColumn(
            modifier = modifier
                .fillMaxSize()
                .padding(DefaultContentPadding),
            verticalArrangement = Arrangement.spacedBy(Spacing.Small)
        ) {
            items(10) {
                BoxSkeleton(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(88.dp)
                )
            }
        }
    }
}

@Preview
@PreviewScreenSizes()
@Composable
private fun RepositoriesScreenContentPreview() {
    GithubListComposeThemePreview {
        RepositoriesScreenContent(
            LoadingState.Loaded,
            null,
            listOf(
                RepositoryItemArguments(
                    id = 1L,
                    name = TextContentType.Text("Repository 1"),
                    ownerName = TextContentType.Text("Owner 1"),
                    ownerAvatarUrl = "https://avatars.githubusercontent.com/u/9919?v=4",
                    stars = TextContentType.Text("100"),
                    forks = TextContentType.Text("100"),
                    onClick = {},
                    onLongClick = {}),
                RepositoryItemArguments(
                    id = 2L,
                    name = TextContentType.Text("Repository 2"),
                    ownerName = TextContentType.Text("Owner 2"),
                    ownerAvatarUrl = "https://avatars.githubusercontent.com/u/9919?v=4",
                    stars = TextContentType.Text("100"),
                    forks = TextContentType.Text("100"),
                    onClick = {},
                    onLongClick = {}
                ),
                RepositoryItemArguments(
                    id = 3L,
                    name = TextContentType.Text("Repository 3"),
                    ownerName = TextContentType.Text("Owner 3"),
                    ownerAvatarUrl = "https://avatars.githubusercontent.com/u/9919?v=4",
                    stars = TextContentType.Text("100"),
                    forks = TextContentType.Text("100"),
                    onClick = {},
                    onLongClick = {}
                ),
            )
        )
    }
}

@Preview
@PreviewScreenSizes()
@Composable
private fun RepositoriesScreenContentLoadingPreview() {
    GithubListComposeThemePreview {
        RepositoriesScreenContent(
            LoadingState.Loading,
            null,
            emptyList(),
        )
    }
}
