package com.pessoto.githublistcompose.feature.repositories.domain.repository

import androidx.paging.PagingData
import com.pessoto.githublistcompose.feature.repositories.domain.entity.Repository
import kotlinx.coroutines.flow.Flow

interface RepositoriesRepository {

    fun fetchRepositories(language: String): Flow<PagingData<Repository>>
}
