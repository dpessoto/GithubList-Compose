package com.pessoto.githublistcompose.feature.repositories.data.repository

import com.pessoto.githublistcompose.feature.repositories.data.mapper.RepositoryMapper
import com.pessoto.githublistcompose.feature.repositories.data.source.remote.RepositoriesRemoteDataSource
import com.pessoto.githublistcompose.feature.repositories.domain.entity.Repository
import com.pessoto.githublistcompose.feature.repositories.domain.repository.RepositoriesRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

internal class RepositoriesRepositoryImpl(
    private val remoteDataSource: RepositoriesRemoteDataSource,
    private val mapper: RepositoryMapper,
) : RepositoriesRepository {

    override fun fetchRepositories(
        language: String,
        page: Int
    ): Flow<List<Repository>> {

        return flow {
            val repositoriesResponse = remoteDataSource.fetchRepositories(language, page)
            emit(mapper.map(repositoriesResponse))
        }
    }
}
