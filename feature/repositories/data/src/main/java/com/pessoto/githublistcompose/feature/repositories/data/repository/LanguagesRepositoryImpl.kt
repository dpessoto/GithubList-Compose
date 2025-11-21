package com.pessoto.githublistcompose.feature.repositories.data.repository

import com.pessoto.githublistcompose.feature.repositories.domain.repository.LanguagesRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf

internal class LanguagesRepositoryImpl : LanguagesRepository {

    override fun fetchLanguages(): Flow<List<String>> {

        return flowOf(listOf("kotlin", "java", "swift", "c", "c++"))
    }
}
