package com.pessoto.githublistcompose.feature.repositories.presentation.di

import com.pessoto.githublistcompose.core.di.ModuleProvider
import org.koin.core.module.Module

class RepositoriesPresentationModuleProvider : ModuleProvider() {

    override val modules: List<Module>
        get() = listOf(repositoriesPresentationModule)
}
