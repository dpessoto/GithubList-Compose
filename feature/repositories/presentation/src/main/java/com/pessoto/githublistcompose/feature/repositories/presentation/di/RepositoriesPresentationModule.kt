package com.pessoto.githublistcompose.feature.repositories.presentation.di

import com.pessoto.githublistcompose.feature.repositories.presentation.composables.RepositoriesScreenImpl
import com.pessoto.githublistcompose.navigation.feature.RepositoriesScreen
import org.koin.dsl.module

internal val repositoriesPresentationModule = module {
    factory<RepositoriesScreen> { RepositoriesScreenImpl() }
}
