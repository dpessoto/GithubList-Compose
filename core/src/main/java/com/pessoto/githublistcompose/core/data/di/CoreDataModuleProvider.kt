package com.pessoto.githublistcompose.core.data.di

import com.pessoto.githublistcompose.core.di.ModuleProvider

class CoreDataModuleProvider: ModuleProvider() {

    override val modules = listOf(CoreDataModule)
}
