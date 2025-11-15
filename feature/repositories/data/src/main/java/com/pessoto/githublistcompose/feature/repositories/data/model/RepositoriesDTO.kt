package com.pessoto.githublistcompose.feature.repositories.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class RepositoriesDTO(
    @SerialName("items") val items: List<RepositoryDTO>
)
