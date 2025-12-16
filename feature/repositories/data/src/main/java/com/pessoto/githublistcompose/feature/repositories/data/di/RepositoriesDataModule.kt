package com.pessoto.githublistcompose.feature.repositories.data.di

import com.pessoto.githublistcompose.feature.repositories.data.mapper.OwnerMapper
import com.pessoto.githublistcompose.feature.repositories.data.mapper.RepositoryMapper
import com.pessoto.githublistcompose.feature.repositories.data.repository.LanguagesRepositoryImpl
import com.pessoto.githublistcompose.feature.repositories.data.repository.RepositoriesRepositoryImpl
import com.pessoto.githublistcompose.feature.repositories.data.service.RepositoriesService
import com.pessoto.githublistcompose.feature.repositories.data.source.remote.RepositoriesRemoteDataSource
import com.pessoto.githublistcompose.feature.repositories.data.source.remote.RepositoriesRemoteDataSourceImpl
import com.pessoto.githublistcompose.feature.repositories.domain.repository.LanguagesRepository
import com.pessoto.githublistcompose.feature.repositories.domain.repository.RepositoriesRepository
import org.koin.dsl.module
import retrofit2.Retrofit

internal val repositoriesDataModule = module {
    single { get<Retrofit>().create(RepositoriesService::class.java) }
    single<RepositoriesRemoteDataSource> { RepositoriesRemoteDataSourceImpl(service = get()) }

    factory { OwnerMapper() }
    factory { RepositoryMapper(get()) }

    factory<RepositoriesRepository> { RepositoriesRepositoryImpl(get(), get()) }
    single<LanguagesRepository> { LanguagesRepositoryImpl() }
}
