package com.pessoto.githublistcompose.ui.di

import com.pessoto.githublistcompose.core.di.ModuleProvider
import org.koin.core.module.Module

internal class UiModuleProvider: ModuleProvider() {

    override val modules: List<Module>
        get() = listOf(uiModule)
}
