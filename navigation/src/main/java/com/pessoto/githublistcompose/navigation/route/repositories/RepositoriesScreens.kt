package com.pessoto.githublistcompose.navigation.route.repositories

import kotlinx.serialization.Serializable

@Serializable
sealed class RepositoriesScreens {

    @Serializable
    object ListRepositories : RepositoriesScreens()
}
