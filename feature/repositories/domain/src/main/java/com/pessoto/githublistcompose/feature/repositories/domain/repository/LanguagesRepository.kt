package com.pessoto.githublistcompose.feature.repositories.domain.repository

import kotlinx.coroutines.flow.Flow

interface LanguagesRepository {
    fun fetchLanguages(): Flow<List<String>>
}
