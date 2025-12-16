package com.pessoto.githublistcompose.feature.repositories.data.source

import androidx.paging.PagingSource
import androidx.paging.PagingState
import com.pessoto.githublistcompose.feature.repositories.data.mapper.RepositoryMapper
import com.pessoto.githublistcompose.feature.repositories.data.source.remote.RepositoriesRemoteDataSource
import com.pessoto.githublistcompose.feature.repositories.domain.entity.Repository

internal class RepositoriesPagingSource(
    private val language: String,
    private val remoteDataSource: RepositoriesRemoteDataSource,
    private val mapper: RepositoryMapper,
) : PagingSource<Int, Repository>() {

    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, Repository> {
        return try {
            val currentPage = params.key ?: 1
            val repositories = remoteDataSource.fetchRepositories(language, currentPage)
            val repositoriesMap = mapper.map(repositories)

            return LoadResult.Page(
                data = repositoriesMap,
                prevKey = if (currentPage == 1) null else currentPage - 1,
                nextKey = currentPage + 1
            )
        } catch (e: Exception) {
            return LoadResult.Error(e)
        }
    }

    override fun getRefreshKey(state: PagingState<Int, Repository>): Int? {
        return state.anchorPosition
    }
}
