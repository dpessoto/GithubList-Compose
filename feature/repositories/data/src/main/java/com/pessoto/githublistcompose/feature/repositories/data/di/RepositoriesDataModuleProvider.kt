package com.pessoto.githublistcompose.feature.repositories.data.di

import com.pessoto.githublistcompose.core.di.ModuleProvider
import org.koin.core.module.Module

internal class RepositoriesDataModuleProvider : ModuleProvider() {

    override val modules: List<Module>
        get() = listOf(repositoriesDataModule)
}
