package com.pessoto.githublistcompose.feature.repositories.data.source.remote

import com.pessoto.githublistcompose.feature.repositories.data.model.RepositoriesDTO

internal interface RepositoriesRemoteDataSource {

    suspend fun fetchRepositories(
        language: String,
        page: Int
    ): RepositoriesDTO
}
