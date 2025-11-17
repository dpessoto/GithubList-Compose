package com.pessoto.githublistcompose.ui.atom

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.pessoto.githublistcompose.ui.CornerRadius
import com.pessoto.githublistcompose.ui.DefaultContentPadding
import com.pessoto.githublistcompose.ui.Spacing
import com.pessoto.githublistcompose.ui.extension.shimmerEffect
import com.pessoto.githublistcompose.ui.theme.GithubListComposeTheme

@Composable
fun BoxSkeleton(
    modifier: Modifier = Modifier,
    width: Dp,
    height: Dp,
    shape: Shape = RoundedCornerShape(CornerRadius.Small),
) {
    Box(
        modifier
            .size(width, height)
            .shimmerEffect(shape),
    )
}

@Preview(
    backgroundColor = 0xFFFFFFFF,
    showBackground = true,
)
@Composable
fun BoxSkeletonPreview() {
    GithubListComposeTheme {
        Column(Modifier.padding(DefaultContentPadding)) {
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
    }
}
