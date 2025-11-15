package com.pessoto.githublistcompose.feature.repositories.data.source.remote

import com.pessoto.githublistcompose.feature.repositories.data.model.RepositoriesDTO
import com.pessoto.githublistcompose.feature.repositories.data.service.RepositoriesService

internal class RepositoriesRemoteDataSourceImpl(
    private val service: RepositoriesService,
) : RepositoriesRemoteDataSource {

    override suspend fun fetchRepositories(language: String, page: Int): RepositoriesDTO {
        return service.fetchRepositories(language, page)
    }
}
