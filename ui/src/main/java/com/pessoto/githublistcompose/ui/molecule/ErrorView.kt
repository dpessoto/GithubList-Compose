package com.pessoto.githublistcompose.ui.molecule

import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.PreviewScreenSizes
import androidx.compose.ui.unit.dp
import com.pessoto.githublistcompose.ui.Padding
import com.pessoto.githublistcompose.ui.R
import com.pessoto.githublistcompose.ui.Spacing
import com.pessoto.githublistcompose.ui.atom.GitHubListButton
import com.pessoto.githublistcompose.ui.theme.GithubListComposeTheme
import com.pessoto.githublistcompose.ui.util.TextContentType

data class ErrorHandler(
    val error: ErrorTypes,
    val onClick: () -> Unit,
)

sealed class ErrorTypes(
    @DrawableRes open val iconRes: Int,
    open val title: TextContentType,
    open val subtitle: TextContentType,
    open val buttonText: TextContentType,
) {
    data class Simple(
        override val iconRes: Int,
        override val title: TextContentType,
        override val subtitle: TextContentType,
        override val buttonText: TextContentType,
    ) : ErrorTypes(iconRes, title, subtitle, buttonText)
}

@Composable
fun ErrorView(
    modifier: Modifier = Modifier,
    errorHandler: ErrorHandler,
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Image(
            painter = painterResource(id = errorHandler.error.iconRes),
            contentDescription = "",
        )
        Spacer(modifier = Modifier.height(Spacing.Small))
        Text(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = Padding.Horizontal),
            text = errorHandler.error.title.content().orEmpty(),
            style = MaterialTheme.typography.titleLarge,
            textAlign = TextAlign.Center,
        )
        Spacer(modifier = Modifier.height(Spacing.Small))
        Text(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = Padding.Horizontal),
            text = errorHandler.error.subtitle.content().orEmpty(),
            style = MaterialTheme.typography.bodySmall,
            textAlign = TextAlign.Center,
        )
        Spacer(modifier = Modifier.height(Spacing.Medium))
        GitHubListButton(
            modifier = Modifier.padding(horizontal = Padding.Horizontal),
            text = errorHandler.error.buttonText,
            onClick = errorHandler.onClick,
        )
    }
}

@Preview()
@PreviewScreenSizes()
@Composable
fun ErrorViewPreview() {
    GithubListComposeTheme {
        ErrorView(
            errorHandler = ErrorHandler(
                error = ErrorTypes.Simple(
                    iconRes = R.drawable.ic_warning_generic_error,
                    title = TextContentType.Text("Lorem Ipsum"),
                    subtitle = TextContentType.Text("Lorem Ipsum dolor sit amet, consectetur adipiscing elit. Sed do eiusmod tempor incididunt ut labore et dolore magna aliqua."),
                    buttonText = TextContentType.Text("Ok"),
                ), onClick = {}
            ))
    }
}
