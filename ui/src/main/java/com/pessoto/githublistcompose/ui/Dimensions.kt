package com.pessoto.githublistcompose.ui

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.ui.unit.dp

val DefaultContentPadding = PaddingValues(
    start = Padding.Horizontal,
    top = Padding.Vertical,
    end = Padding.Horizontal,
    bottom = Padding.Vertical,
)

object Padding {
    val Horizontal = 16.dp
    val Vertical = 16.dp
}

object Spacing {
    val Small = 8.dp
    val Medium = 16.dp
}

object CornerRadius {
    val Small = 8.dp
}
