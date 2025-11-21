package com.pessoto.githublistcompose.feature.repositories.presentation.composables

import android.content.res.Configuration
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material3.ScrollableTabRow
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.PreviewScreenSizes
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.pessoto.githublistcompose.feature.repositories.presentation.viewmodel.LanguagesViewEvent
import com.pessoto.githublistcompose.feature.repositories.presentation.viewmodel.LanguagesViewModel
import com.pessoto.githublistcompose.navigation.feature.ListRepositoriesScreen
import com.pessoto.githublistcompose.ui.DefaultContentPadding
import com.pessoto.githublistcompose.ui.Spacing
import com.pessoto.githublistcompose.ui.atom.BoxSkeleton
import com.pessoto.githublistcompose.ui.atom.Chip
import com.pessoto.githublistcompose.ui.molecule.ErrorHandler
import com.pessoto.githublistcompose.ui.organism.GitHubListScaffold
import com.pessoto.githublistcompose.ui.organism.LoadingState
import com.pessoto.githublistcompose.ui.theme.GithubListComposeThemePreview
import com.pessoto.githublistcompose.ui.util.TextContentType
import kotlinx.coroutines.launch
import org.koin.androidx.compose.koinViewModel

internal class ListRepositoriesImpl : ListRepositoriesScreen {

    @Composable
    override fun Content() {
        ListRepositoriesScreen()
    }
}

@Composable
internal fun ListRepositoriesScreen(
    viewModel: LanguagesViewModel = koinViewModel()
) {
    val viewState = viewModel.viewState.collectAsStateWithLifecycle(viewModel.currentState()).value

    LaunchedEffect(Unit) {
        viewModel.dispatch(LanguagesViewEvent.OnInit)
    }

    ListRepositoriesContent(
        loadingState = viewState.loadingState,
        errorHandler = viewState.errorHandler,
        languages = viewState.languages,
    )
}

@Composable
private fun ListRepositoriesContent(
    loadingState: LoadingState,
    errorHandler: ErrorHandler?,
    languages: List<String>,
) {
    val coroutineScope = rememberCoroutineScope()
    val pagerState = rememberPagerState(0) { languages.size }

    GitHubListScaffold(
        loadingState = loadingState,
        errorHandler = errorHandler,
        loadingContent = { ListRepositoriesSkeleton() },
    ) { paddingValues ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            ScrollableTabRow(
                selectedTabIndex = pagerState.currentPage,
                modifier = Modifier.fillMaxWidth(),
                containerColor = Color.Transparent,
                indicator = {},
                divider = {},
            ) {
                languages.forEachIndexed { index, language ->
                    Chip(
                        modifier = Modifier.wrapContentSize(),
                        text = TextContentType.Text(language),
                        selected = pagerState.currentPage == index,
                    ) {
                        coroutineScope.launch {
                            pagerState.animateScrollToPage(index)
                        }
                    }
                }
            }

            HorizontalPager(
                state = pagerState,
                modifier = Modifier.fillMaxSize(),
                beyondViewportPageCount = languages.size,
                key = { page -> languages[page] }
            ) { page ->
                RepositoriesScreen(language = languages[page])
            }
        }
    }
}

@OptIn(ExperimentalFoundationApi::class)
@Composable
private fun ListRepositoriesSkeleton(modifier: Modifier = Modifier) {
    val configuration = LocalConfiguration.current
    val isLandscape = configuration.orientation == Configuration.ORIENTATION_LANDSCAPE
    Column(modifier = modifier.fillMaxSize()) {
        Row {
            repeat(5) {
                Spacer(Modifier.width(Spacing.Medium))
                BoxSkeleton(Modifier.size(65.dp, 46.dp))
            }
        }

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
}

@Preview
@PreviewScreenSizes()
@Composable
private fun ListRepositoriesContentPreview() {
    GithubListComposeThemePreview {
        ListRepositoriesContent(
            LoadingState.Loaded,
            null,
            listOf(
                "kotlin",
                "java",
                "swift",
                "javascript",
                "dart",
            )
        )
    }
}

@Preview
@PreviewScreenSizes()
@Composable
private fun ListRepositoriesContentLoadingPreview() {
    GithubListComposeThemePreview {
        ListRepositoriesContent(
            LoadingState.Loading,
            null,
            emptyList(),
        )
    }
}
