package com.pessoto.githublistcompose.ui.atom

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import com.pessoto.githublistcompose.ui.CornerRadius
import com.pessoto.githublistcompose.ui.DefaultContentPadding
import com.pessoto.githublistcompose.ui.Spacing
import com.pessoto.githublistcompose.ui.theme.GithubListComposeTheme
import com.pessoto.githublistcompose.ui.util.TextContentType

@Composable
fun GitHubListButton(
    modifier: Modifier = Modifier,
    text: TextContentType,
    onClick: () -> Unit,
) {
    Button(
        modifier = modifier,
        shape = RoundedCornerShape(CornerRadius.Small),
        onClick = onClick,
    ) {
        Text(
            text = text.content().orEmpty(),
            maxLines = 2,
            overflow = TextOverflow.Ellipsis,
            style = MaterialTheme.typography.bodyMedium,
        )
    }
}

@Preview(
    backgroundColor = 0xFFFFFFFF,
    showBackground = true,
)
@Composable
fun GitHubListButtonPreview() {
    GithubListComposeTheme {
        Column(Modifier.padding(DefaultContentPadding)) {
            GitHubListButton(
                text = TextContentType.Text("Ok"),
                onClick = {}
            )
            Spacer(modifier = Modifier.height(Spacing.Medium))
            GitHubListButton(
                modifier = Modifier.fillMaxWidth(),
                text = TextContentType.Text("Ok"),
                onClick = {}
            )

        }
    }
}