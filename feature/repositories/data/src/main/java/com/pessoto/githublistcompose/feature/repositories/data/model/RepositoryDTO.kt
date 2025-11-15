package com.pessoto.githublistcompose.feature.repositories.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class RepositoryDTO (
    @SerialName("full_name") val fullName: String,
    @SerialName("name") val name: String,
    @SerialName("description") val description: String,
    @SerialName("owner") val owner: OwnerDTO,
    @SerialName("stargazers_count") val stars: Long,
    @SerialName("forks") val forks: Long,
    @SerialName("html_url") val urlRepository: String,
)
