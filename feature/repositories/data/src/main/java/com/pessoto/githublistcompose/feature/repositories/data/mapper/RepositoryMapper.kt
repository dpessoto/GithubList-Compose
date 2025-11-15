package com.pessoto.githublistcompose.feature.repositories.data.mapper

import com.pessoto.githublistcompose.core.data.mapper.Mapper
import com.pessoto.githublistcompose.feature.repositories.data.model.RepositoriesDTO
import com.pessoto.githublistcompose.feature.repositories.domain.entity.Repository

internal class RepositoryMapper(
    private val ownerMapper: OwnerMapper,
) : Mapper<RepositoriesDTO, List<Repository>> {

    override fun map(source: RepositoriesDTO): List<Repository> {
        return source.items.map { repo ->
            Repository(
                fullName = repo.fullName,
                name = repo.name,
                description = repo.description,
                owner = ownerMapper.map(repo.owner),
                stars = repo.stars,
                forks = repo.forks,
                urlRepository = repo.urlRepository,
            )
        }
    }
}
