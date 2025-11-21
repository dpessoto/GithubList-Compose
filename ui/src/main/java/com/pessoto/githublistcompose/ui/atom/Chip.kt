package com.pessoto.githublistcompose.ui.atom

import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.ripple
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.pessoto.githublistcompose.ui.CornerShape
import com.pessoto.githublistcompose.ui.Padding
import com.pessoto.githublistcompose.ui.Spacing
import com.pessoto.githublistcompose.ui.theme.GithubListComposeThemePreview
import com.pessoto.githublistcompose.ui.util.TextContentType

data class ChipColorScheme(
    val containerSelectedColor: Color,
    val containerUnselectedColor: Color,
    val contentSelectedColor: Color,
    val contentUnselectedColor: Color,
)

object ChipDefaults {

    @Composable
    fun ChipColors(
        containerSelectedColor: Color = MaterialTheme.colorScheme.secondaryContainer,
        containerUnselectedColor: Color = Color.Transparent,
        contentSelectedColor: Color = MaterialTheme.colorScheme.primary,
        contentUnselectedColor: Color = MaterialTheme.colorScheme.primary,
    ): ChipColorScheme {
        return ChipColorScheme(
            containerSelectedColor = containerSelectedColor,
            containerUnselectedColor = containerUnselectedColor,
            contentSelectedColor = contentSelectedColor,
            contentUnselectedColor = contentUnselectedColor,
        )
    }
}

@Composable
fun Chip(
    modifier: Modifier = Modifier,
    chipColorScheme: ChipColorScheme = ChipDefaults.ChipColors(),
    text: TextContentType,
    selected: Boolean,
    onClick: () -> Unit,
) {
    Card(
        modifier = modifier,
        colors =
            CardDefaults.cardColors(
                containerColor = if (selected) {
                    chipColorScheme.containerSelectedColor
                } else {
                    chipColorScheme.containerUnselectedColor
                },
            ),
        shape = CornerShape.SmallCornerShape,
        onClick = onClick,
        elevation = CardDefaults.elevatedCardElevation(defaultElevation = 0.dp),
    ) {
        Text(
            text = text.content().orEmpty(),
            style = MaterialTheme.typography.labelLarge,
            color = if (selected) chipColorScheme.contentSelectedColor else chipColorScheme.contentUnselectedColor,
            modifier =
                Modifier
                    .padding(Padding.InBetween)
                    .clickable(
                        interactionSource = remember { MutableInteractionSource() },
                        indication = ripple(bounded = false, radius = Dp.Infinity),
                    ) {
                        onClick()
                    }
                    .align(Alignment.CenterHorizontally),
        )
    }
}

@Preview
@Composable
private fun ChipPreview() {
    GithubListComposeThemePreview {
        Column {
            Chip(text = TextContentType.Text("Koltin"), selected = true, onClick = { })
            Spacer(Modifier.height(Spacing.Small))
            Chip(text = TextContentType.Text("Java"), selected = false, onClick = { })
        }
    }
}
