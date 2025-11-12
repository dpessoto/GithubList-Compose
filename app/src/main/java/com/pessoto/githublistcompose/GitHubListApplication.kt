package com.pessoto.githublistcompose

import android.app.Application
import com.pessoto.githublistcompose.core.di.ModuleInitializer
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin

class GitHubListApplication : Application() {

    override fun onCreate() {
        super.onCreate()

        startKoin {
            androidContext(this@GitHubListApplication)
            modules(ModuleInitializer.modules.toList())
        }
    }
}
