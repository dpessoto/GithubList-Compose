package com.pessoto.githublistcompose.feature.repositories.presentation.composables

import android.content.Intent
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.rememberLazyGridState
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.adaptive.currentWindowAdaptiveInfo
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.PreviewScreenSizes
import androidx.compose.ui.unit.dp
import androidx.core.net.toUri
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.paging.LoadState
import androidx.paging.PagingData
import androidx.paging.compose.LazyPagingItems
import androidx.paging.compose.collectAsLazyPagingItems
import androidx.window.core.layout.WindowSizeClass
import androidx.window.core.layout.WindowWidthSizeClass
import com.pessoto.githublistcompose.core.presentation.collectAsEventWithLifecycle
import com.pessoto.githublistcompose.feature.repositories.presentation.viewmodel.RepositoriesEvent.NavigateToGitHub
import com.pessoto.githublistcompose.feature.repositories.presentation.viewmodel.RepositoriesViewEvent.OnInit
import com.pessoto.githublistcompose.feature.repositories.presentation.viewmodel.RepositoriesViewModel
import com.pessoto.githublistcompose.ui.DefaultContentPadding
import com.pessoto.githublistcompose.ui.Padding
import com.pessoto.githublistcompose.ui.R
import com.pessoto.githublistcompose.ui.Spacing
import com.pessoto.githublistcompose.ui.atom.BoxSkeleton
import com.pessoto.githublistcompose.ui.molecule.ErrorHandler
import com.pessoto.githublistcompose.ui.molecule.RepositoryItem
import com.pessoto.githublistcompose.ui.molecule.RepositoryItemArguments
import com.pessoto.githublistcompose.ui.organism.GitHubListScaffold
import com.pessoto.githublistcompose.ui.organism.LoadingState
import com.pessoto.githublistcompose.ui.theme.GithubListComposeThemePreview
import com.pessoto.githublistcompose.ui.util.TextContentType
import kotlinx.coroutines.flow.flowOf
import org.koin.compose.getKoin
import org.koin.core.parameter.parametersOf
import androidx.compose.runtime.getValue

@Composable
internal fun RepositoriesScreen(
    language: String,
    viewModel: RepositoriesViewModel = getKoin().get(parameters = { parametersOf(language) })
) {
    val context = LocalContext.current
    val viewState by viewModel.viewState.collectAsStateWithLifecycle(viewModel.currentState())
    val repositories = viewState.lazyRepositories.collectAsLazyPagingItems()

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
        lazyRepositories = repositories,
    )
}

@OptIn(ExperimentalFoundationApi::class)
@Composable
private fun RepositoriesScreenContent(
    loadingState: LoadingState,
    errorHandler: ErrorHandler?,
    lazyRepositories: LazyPagingItems<RepositoryItemArguments>,
    windowSizeClass: WindowSizeClass = currentWindowAdaptiveInfo().windowSizeClass,
) {
    val gridCellsQuantity = when (windowSizeClass.windowWidthSizeClass) {
        WindowWidthSizeClass.COMPACT -> 1
        else -> 2
    }

    GitHubListScaffold(
        loadingState = loadingState,
        errorHandler = errorHandler,
        loadingContent = {
            RepositoriesSkeleton(
                Modifier
                    .fillMaxSize()
                    .padding(it)
                    .padding(DefaultContentPadding),
                gridCellsQuantity,
            )
        },
    ) { paddingValues ->

        RepositoriesListContent(
            gridCellsQuantity,
            paddingValues,
            lazyRepositories,
        )
    }
}

@Composable
private fun RepositoriesListContent(
    gridCells: Int,
    paddingValues: PaddingValues,
    lazyRepositories: LazyPagingItems<RepositoryItemArguments>,
) {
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
        items(
            count = lazyRepositories.itemCount,
            key = { lazyRepositories[it]?.id ?: it }) { index ->
            lazyRepositories[index]?.let { repositoryItem ->
                RepositoryItem(
                    modifier = Modifier.fillMaxWidth(),
                    arguments = repositoryItem
                )
            }
        }

        lazyRepositories.apply {
            when {
                loadState.refresh is LoadState.Loading -> repeat(10) {
                    item {
                        BoxSkeleton(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(88.dp)
                        )
                    }
                }
                loadState.refresh is LoadState.Error -> item {
                    ErrorMessage(
                        message = stringResource(id = R.string.generic_message_error),
                        onRetry = { retry() },
                    )
                }
                loadState.append is LoadState.Loading -> item {
                    BoxSkeleton(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(88.dp)
                    )
                }
                loadState.append is LoadState.Error -> item {
                    ErrorMessage(
                        modifier = Modifier,
                        message = stringResource(id = R.string.generic_message_error),
                        onRetry = { retry() })
                }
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

@Composable
private fun ErrorMessage(
    modifier: Modifier = Modifier,
    message: String,
    onRetry: () -> Unit
) {
    Row(
        modifier = modifier.padding(10.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = message,
            color = MaterialTheme.colorScheme.error,
            modifier = Modifier.weight(1f),
            maxLines = 2
        )
        OutlinedButton(onClick = onRetry) {
            Text(text = stringResource(id = R.string.generic_button_error))
        }
    }
}

@Preview
@PreviewScreenSizes()
@Composable
private fun RepositoriesScreenContentPreview() {
    val repositories = List(7) { index ->
        RepositoryItemArguments(
            id = index.toLong(),
            name = TextContentType.Text("Repository $index"),
            ownerName = TextContentType.Text("Owner $index"),
            ownerAvatarUrl = "https://avatars.githubusercontent.com/",
            stars = TextContentType.Text("100"),
            forks = TextContentType.Text("100"),
            onClick = {},
            onLongClick = {})
    }

    val lazyRepositories = flowOf(PagingData.from(repositories)).collectAsLazyPagingItems()
    GithubListComposeThemePreview {
        RepositoriesScreenContent(
            LoadingState.Loaded,
            null,
            lazyRepositories,
        )
    }
}

@Preview
@PreviewScreenSizes()
@Composable
private fun RepositoriesScreenContentLoadingPreview() {
    val lazyRepositories =
        flowOf(PagingData.empty<RepositoryItemArguments>()).collectAsLazyPagingItems()
    GithubListComposeThemePreview {
        RepositoriesScreenContent(
            LoadingState.Loading,
            null,
            lazyRepositories,
        )
    }
}
