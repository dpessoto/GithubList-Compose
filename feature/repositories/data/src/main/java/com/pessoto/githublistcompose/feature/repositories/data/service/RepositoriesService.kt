package com.pessoto.githublistcompose.feature.repositories.data.service

import com.pessoto.githublistcompose.feature.repositories.data.model.RepositoriesDTO
import retrofit2.http.GET
import retrofit2.http.Query

internal interface RepositoriesService {

    @GET("/search/repositories")
    suspend fun fetchRepositories(
        @Query("q") language: String,
        @Query("page") page: Int
    ): RepositoriesDTO
}
