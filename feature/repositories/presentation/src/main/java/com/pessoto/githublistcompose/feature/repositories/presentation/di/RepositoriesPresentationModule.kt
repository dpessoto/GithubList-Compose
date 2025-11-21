package com.pessoto.githublistcompose.feature.repositories.presentation.di

import com.pessoto.githublistcompose.feature.repositories.presentation.composables.ListRepositoriesImpl
import com.pessoto.githublistcompose.feature.repositories.presentation.viewmodel.LanguagesViewModel
import com.pessoto.githublistcompose.feature.repositories.presentation.viewmodel.RepositoriesViewModel
import com.pessoto.githublistcompose.navigation.feature.ListRepositoriesScreen
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

internal val repositoriesPresentationModule = module {
    factory<ListRepositoriesScreen> { ListRepositoriesImpl() }
    viewModel { parameters ->
        RepositoriesViewModel(
            language = parameters.get(),
            repository = get(),
        )
    }
    viewModel {
        LanguagesViewModel(
            repository = get(),
        )
    }
}
