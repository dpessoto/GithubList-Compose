package com.pessoto.githublistcompose.feature.repositories.data.mapper

import com.pessoto.githublistcompose.core.data.mapper.Mapper
import com.pessoto.githublistcompose.feature.repositories.data.model.OwnerDTO
import com.pessoto.githublistcompose.feature.repositories.domain.entity.Owner

internal class OwnerMapper() : Mapper<OwnerDTO, Owner> {

    override fun map(source: OwnerDTO): Owner {
        return Owner(
            urlAvatar = source.urlAvatar,
            urlOwner = source.urlOwner,
        )
    }
}
