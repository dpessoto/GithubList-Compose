package com.pessoto.githublistcompose.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.pessoto.githublistcompose.navigation.feature.ListRepositoriesScreen
import com.pessoto.githublistcompose.navigation.route.LocalNavController
import com.pessoto.githublistcompose.navigation.route.repositories.RepositoriesScreens
import org.koin.compose.getKoin

@Composable
fun GitHubListNavigation(
    repositoriesScreen: ListRepositoriesScreen = getKoin().get(),
) {
    val navController = rememberNavController()
    CompositionLocalProvider(LocalNavController provides navController) {
        NavHost(
            navController = navController,
            startDestination = RepositoriesScreens.ListRepositories,
        ) {
            composable<RepositoriesScreens.ListRepositories> {
                repositoriesScreen.Content()
            }
        }
    }
}
