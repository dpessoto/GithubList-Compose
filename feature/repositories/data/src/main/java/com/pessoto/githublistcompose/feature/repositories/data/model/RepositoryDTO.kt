package com.pessoto.githublistcompose.feature.repositories.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class RepositoryDTO (
    @SerialName("id") val id: Long,
    @SerialName("full_name") val full_name: String,
    @SerialName("name") val name: String,
    @SerialName("description") val description: String? = null,
    @SerialName("owner") val owner: OwnerDTO,
    @SerialName("stargazers_count") val stargazers_count: Long,
    @SerialName("forks") val forks: Long,
    @SerialName("html_url") val html_url: String,
)
