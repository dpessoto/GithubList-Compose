package com.pessoto.githublistcompose.feature.repositories.domain.entity

data class Repository (
    val id: Long,
    val fullName: String,
    val name: String,
    val description: String?,
    val owner: Owner,
    val stars: Long,
    val forks: Long,
    val urlRepository: String,
)
