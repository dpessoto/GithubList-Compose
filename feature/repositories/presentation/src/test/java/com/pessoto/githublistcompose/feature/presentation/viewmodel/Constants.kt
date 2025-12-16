package com.pessoto.githublistcompose.feature.presentation.viewmodel

import com.pessoto.githublistcompose.feature.repositories.domain.entity.Owner
import com.pessoto.githublistcompose.feature.repositories.domain.entity.Repository

object Constants {
    val languages = listOf("Kotlin", "Java", "Swift")

    val repositories = listOf(
        Repository(
            id = 1L,
            fullName = "User/Repo1",
            name = "Repo1",
            description = "Test Repo",
            owner = Owner(
                urlAvatar = "https://avatar.url",
                name = "https://owner.url"
            ),
            stars = 100L,
            forks = 10L,
            urlRepository = "https://repo.url"
        )
    )
}
