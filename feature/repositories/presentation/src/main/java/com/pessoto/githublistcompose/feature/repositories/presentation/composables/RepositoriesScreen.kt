package com.pessoto.githublistcompose.feature.repositories.presentation.composables

import android.content.Intent
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.grid.rememberLazyGridState
import androidx.compose.material3.adaptive.currentWindowAdaptiveInfo
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.PreviewScreenSizes
import androidx.compose.ui.unit.dp
import androidx.core.net.toUri
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.window.core.layout.WindowSizeClass
import androidx.window.core.layout.WindowWidthSizeClass
import com.pessoto.githublistcompose.core.presentation.collectAsEventWithLifecycle
import com.pessoto.githublistcompose.feature.repositories.presentation.viewmodel.RepositoriesEvent.NavigateToGitHub
import com.pessoto.githublistcompose.feature.repositories.presentation.viewmodel.RepositoriesViewEvent.OnInit
import com.pessoto.githublistcompose.feature.repositories.presentation.viewmodel.RepositoriesViewModel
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
import org.koin.compose.getKoin
import org.koin.core.parameter.parametersOf

@Composable
internal fun RepositoriesScreen(
    language: String,
    viewModel: RepositoriesViewModel = getKoin().get(parameters = { parametersOf(language) })
) {
    val context = LocalContext.current
    val viewState = viewModel.viewState.collectAsStateWithLifecycle(viewModel.currentState()).value
    viewModel.event.collectAsEventWithLifecycle {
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
    windowSizeClass: WindowSizeClass = currentWindowAdaptiveInfo().windowSizeClass,
) {
    val gridCells = when (windowSizeClass.windowWidthSizeClass) {
        WindowWidthSizeClass.COMPACT -> 1
        else -> 2
    }

    GitHubListScaffold(
        loadingState = loadingState,
        errorHandler = errorHandler,
        loadingContent = { RepositoriesSkeleton(Modifier.padding(it), gridCells) },
    ) { paddingValues ->
        LazyVerticalGrid(
            state = rememberLazyGridState(),
            columns = GridCells.Fixed(gridCells),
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
    }
}

@OptIn(ExperimentalFoundationApi::class)
@Composable
private fun RepositoriesSkeleton(modifier: Modifier, gridCells: Int) {
    LazyVerticalGrid(
        columns = GridCells.Fixed(gridCells),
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
                RepositoryItemArguments(
                    id = 4L,
                    name = TextContentType.Text("Repository 3"),
                    ownerName = TextContentType.Text("Owner 3"),
                    ownerAvatarUrl = "https://avatars.githubusercontent.com/u/9919?v=4",
                    stars = TextContentType.Text("100"),
                    forks = TextContentType.Text("100"),
                    onClick = {},
                    onLongClick = {}
                ),
                RepositoryItemArguments(
                    id = 5L,
                    name = TextContentType.Text("Repository 3"),
                    ownerName = TextContentType.Text("Owner 3"),
                    ownerAvatarUrl = "https://avatars.githubusercontent.com/u/9919?v=4",
                    stars = TextContentType.Text("100"),
                    forks = TextContentType.Text("100"),
                    onClick = {},
                    onLongClick = {}
                ),
                RepositoryItemArguments(
                    id = 6L,
                    name = TextContentType.Text("Repository 3"),
                    ownerName = TextContentType.Text("Owner 3"),
                    ownerAvatarUrl = "https://avatars.githubusercontent.com/u/9919?v=4",
                    stars = TextContentType.Text("100"),
                    forks = TextContentType.Text("100"),
                    onClick = {},
                    onLongClick = {}
                ),
                RepositoryItemArguments(
                    id = 7L,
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
