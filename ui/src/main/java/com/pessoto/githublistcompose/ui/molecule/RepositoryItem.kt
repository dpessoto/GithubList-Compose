package com.pessoto.githublistcompose.ui.molecule

import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Stable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.pessoto.githublistcompose.ui.CornerShape
import com.pessoto.githublistcompose.ui.DefaultContentPadding
import com.pessoto.githublistcompose.ui.Elevation
import com.pessoto.githublistcompose.ui.R
import com.pessoto.githublistcompose.ui.Spacing
import com.pessoto.githublistcompose.ui.atom.BoxSkeleton
import com.pessoto.githublistcompose.ui.atom.SubcomposeAsyncImageCache
import com.pessoto.githublistcompose.ui.theme.GithubListComposeThemePreview
import com.pessoto.githublistcompose.ui.util.TextContentType

@Stable
data class RepositoryItemArguments(
    val id: Long,
    val name: TextContentType,
    val stars: TextContentType,
    val forks: TextContentType,
    val ownerName: TextContentType,
    val ownerAvatarUrl: Any,
    val onClick: () -> Unit,
    val onLongClick: () -> Unit,
)

@Composable
fun RepositoryItem(modifier: Modifier = Modifier, arguments: RepositoryItemArguments) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .combinedClickable(
                onClick = arguments.onClick,
                onLongClick = arguments.onLongClick
            ),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant
        ),
        shape = CornerShape.SmallCornerShape,
        elevation = CardDefaults.cardElevation(Elevation.Tiny)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(80.dp)
                    .border(
                        width = 1.dp,
                        color = MaterialTheme.colorScheme.inversePrimary,
                        shape = CornerShape.SmallCornerShape
                    ), contentAlignment = Alignment.Center
            ) {
                SubcomposeAsyncImageCache(
                    model = arguments.ownerAvatarUrl,
                    contentDescription = null,
                    modifier = Modifier
                        .fillMaxSize()
                        .clip(CornerShape.SmallCornerShape),
                    loading = { _, _ ->
                        BoxSkeleton(Modifier.fillMaxSize())
                    },
                    error = { _, _ ->
                        Image(
                            modifier = Modifier
                                .fillMaxSize()
                                .clip(CornerShape.SmallCornerShape),
                            painter = painterResource(id = R.drawable.ic_warning_generic_error),
                            contentDescription = null,
                        )
                    }

                )
            }
            Spacer(modifier = Modifier.width(Spacing.Small))
            Column(modifier = Modifier.weight(1f)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        painter = painterResource(id = R.drawable.ic_baseline_book_24),
                        contentDescription = null,
                        tint = Color.Black
                    )
                    Spacer(modifier = Modifier.width(Spacing.Mini))
                    Text(
                        text = arguments.name.content().orEmpty(),
                        style = MaterialTheme.typography.titleMedium,
                        modifier = Modifier.weight(1f)
                    )
                    Spacer(modifier = Modifier.width(Spacing.Small))
                    Icon(
                        modifier = Modifier.size(24.dp),
                        painter = painterResource(id = R.drawable.ic_baseline_star_24),
                        contentDescription = null
                    )
                    Spacer(modifier = Modifier.width(Spacing.Mini))
                    Text(
                        text = arguments.stars.content().orEmpty(),
                        style = MaterialTheme.typography.bodyMedium
                    )
                }
                Spacer(modifier = Modifier.height(Spacing.Small))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        modifier = Modifier.size(24.dp),
                        painter = painterResource(id = R.drawable.ic_baseline_person_24),
                        contentDescription = null,
                        tint = Color.Black
                    )
                    Spacer(modifier = Modifier.width(Spacing.Mini))
                    Text(
                        text = arguments.ownerName.content().orEmpty(),
                        style = MaterialTheme.typography.bodyMedium,
                        modifier = Modifier.weight(1f)
                    )
                    Spacer(modifier = Modifier.height(Spacing.Small))
                    Icon(
                        modifier = Modifier.size(24.dp),
                        painter = painterResource(id = R.drawable.ic_fork_24),
                        contentDescription = null
                    )
                    Spacer(modifier = Modifier.width(Spacing.Mini))
                    Text(
                        text = arguments.forks.content().orEmpty(),
                        style = MaterialTheme.typography.bodyMedium
                    )
                }
            }
        }
    }
}

@Preview
@Composable
private fun RepositoriesScreenContentPreview() {
    GithubListComposeThemePreview {
        val items = listOf(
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
                id = 1L,
                name = TextContentType.Text("Repository 2"),
                ownerName = TextContentType.Text("Owner 2"),
                ownerAvatarUrl = "https://avatars.githubusercontent.com/u/9919?v=4",
                stars = TextContentType.Text("100"),
                forks = TextContentType.Text("100"),
                onClick = {},
                onLongClick = {}
            ),
        )
        Column(Modifier.padding(DefaultContentPadding)) {
            items.forEach {
                RepositoryItem(arguments = it)
                Spacer(Modifier.height(Spacing.Small))
            }
        }
    }
}
