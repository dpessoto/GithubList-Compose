package com.pessoto.githublistcompose.ui.organism

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBars
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.pessoto.githublistcompose.ui.DefaultContentPadding
import com.pessoto.githublistcompose.ui.Spacing
import com.pessoto.githublistcompose.ui.atom.BoxSkeleton
import com.pessoto.githublistcompose.ui.molecule.ErrorHandler
import com.pessoto.githublistcompose.ui.molecule.ErrorView
import com.pessoto.githublistcompose.ui.theme.GithubListComposeTheme
import com.pessoto.githublistcompose.ui.util.TextContentType

sealed class LoadingState {
    data object Loaded : LoadingState()
    data object Loading : LoadingState()

    fun isLoading() = this == Loading
}

@Composable
fun GitHubListScaffold(
    modifier: Modifier,
    errorHandler: ErrorHandler? = null,
    loadingState: LoadingState,
    loadingContent: @Composable (PaddingValues) -> Unit,
    content: @Composable (PaddingValues) -> Unit,
) {
    Scaffold(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .windowInsetsPadding(WindowInsets.systemBars),
    ) { innerPadding ->
        when {
            errorHandler != null -> ErrorView(
                modifier = Modifier.padding(innerPadding),
                errorHandler = errorHandler
            )

            loadingState.isLoading() -> loadingContent(innerPadding)
            else -> content(innerPadding)
        }
    }
}

@Preview
@Composable
fun GitHubListScaffoldPreview() {
    GithubListComposeTheme {
        GitHubListScaffold(
            modifier = Modifier,
            errorHandler = null,
            loadingState = LoadingState.Loaded,
            loadingContent = { _ -> },
            content = { padding ->
                Column(
                    modifier = Modifier
                        .padding(padding)
                        .padding(DefaultContentPadding)
                ) {
                    Text(text = "Lorem ipsum dolor sit amet, consectetur adipiscing elit.")
                    Spacer(Modifier.height(Spacing.Small))
                    Text(text = "Lorem ipsum dolor sit amet, consectetur adipiscing elit.")
                    Spacer(Modifier.height(Spacing.Small))
                    Text(text = "Lorem ipsum dolor sit amet, consectetur adipiscing elit.")
                    Spacer(Modifier.height(Spacing.Small))
                    Text(text = "Lorem ipsum dolor sit amet, consectetur adipiscing elit.")
                }
            },
        )
    }
}

@Preview
@Composable
fun GitHubListScaffoldLoadingPreview() {
    GithubListComposeTheme {
        GitHubListScaffold(
            modifier = Modifier,
            errorHandler = null,
            loadingState = LoadingState.Loading,
            loadingContent = { padding ->
                Column(
                    modifier = Modifier
                        .padding(padding)
                        .padding(DefaultContentPadding)
                ) {
                    BoxSkeleton(
                        width = 91.dp,
                        height = 30.dp,
                    )
                    Spacer(modifier = Modifier.height(Spacing.Small))
                    BoxSkeleton(
                        width = 50.dp,
                        height = 50.dp,
                    )
                    Spacer(modifier = Modifier.height(Spacing.Small))
                    BoxSkeleton(
                        width = 91.dp,
                        height = 30.dp,
                    )
                    Spacer(modifier = Modifier.height(Spacing.Small))
                    BoxSkeleton(
                        width = 50.dp,
                        height = 50.dp,
                    )
                }
            },
            content = { _ -> },
        )
    }
}

@Preview
@Composable
fun GitHubListScaffoldErrorPreview() {
    GithubListComposeTheme {
        GitHubListScaffold(
            modifier = Modifier,
            errorHandler = ErrorHandler(
                error = com.pessoto.githublistcompose.ui.molecule.ErrorTypes.Simple(
                    iconRes = android.R.drawable.ic_dialog_alert,
                    title = TextContentType.Text("Error Title"),
                    subtitle = TextContentType.Text("This is an error message to inform the user about what went wrong."),
                    buttonText = TextContentType.Text("Retry"),
                ),
                onClick = {}
            ),
            loadingState = LoadingState.Loaded,
            loadingContent = { _ -> },
            content = { _ -> },
        )
    }
}
