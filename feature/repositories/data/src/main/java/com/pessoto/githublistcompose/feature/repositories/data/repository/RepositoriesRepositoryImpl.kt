package com.pessoto.githublistcompose.feature.repositories.data.repository

import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import com.pessoto.githublistcompose.feature.repositories.data.mapper.RepositoryMapper
import com.pessoto.githublistcompose.feature.repositories.data.source.RepositoriesPagingSource
import com.pessoto.githublistcompose.feature.repositories.data.source.remote.RepositoriesRemoteDataSource
import com.pessoto.githublistcompose.feature.repositories.domain.entity.Repository
import com.pessoto.githublistcompose.feature.repositories.domain.repository.RepositoriesRepository
import kotlinx.coroutines.flow.Flow

internal class RepositoriesRepositoryImpl(
    private val remoteDataSource: RepositoriesRemoteDataSource,
    private val mapper: RepositoryMapper,
) : RepositoriesRepository {

    override fun fetchRepositories(
        language: String,
    ): Flow<PagingData<Repository>> {
        return Pager(
            config = PagingConfig(pageSize = 30, prefetchDistance = 2),
            pagingSourceFactory = { RepositoriesPagingSource(language, remoteDataSource, mapper) }
        ).flow
    }
}
