package com.pessoto.githublistcompose.feature.repositories.presentation.di

import org.koin.core.module.dsl.viewModel
import com.pessoto.githublistcompose.feature.repositories.presentation.composables.RepositoriesScreenImpl
import com.pessoto.githublistcompose.feature.repositories.presentation.viewmodel.RepositoriesViewModel
import com.pessoto.githublistcompose.navigation.feature.RepositoriesScreen
import org.koin.dsl.module

internal val repositoriesPresentationModule = module {
    factory<RepositoriesScreen> { RepositoriesScreenImpl() }
    viewModel { parameters ->
        RepositoriesViewModel(
            language = parameters.get(),
            repository = get(),
        )
    }
}
