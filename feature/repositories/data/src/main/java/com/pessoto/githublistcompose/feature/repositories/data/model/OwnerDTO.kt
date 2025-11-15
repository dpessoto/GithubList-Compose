package com.pessoto.githublistcompose.feature.repositories.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable

data class OwnerDTO (
    @SerialName("avatar_url") val urlAvatar: String,
    @SerialName("html_url") val urlOwner: String,
)
