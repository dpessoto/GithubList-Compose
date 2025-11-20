package com.pessoto.githublistcompose.core.presentation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import kotlinx.coroutines.flow.Flow

@Composable
fun <T> Flow<T>.collectAsEffect(block: (T) -> Unit) {
    LaunchedEffect(Unit) {
        collect {
            block(it)
        }
    }
}