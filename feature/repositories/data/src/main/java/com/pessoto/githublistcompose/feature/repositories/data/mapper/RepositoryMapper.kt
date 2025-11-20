package com.pessoto.githublistcompose.feature.repositories.data.mapper

import com.pessoto.githublistcompose.core.data.mapper.Mapper
import com.pessoto.githublistcompose.feature.repositories.data.model.RepositoriesDTO
import com.pessoto.githublistcompose.feature.repositories.domain.entity.Repository

internal class RepositoryMapper(
    private val ownerMapper: OwnerMapper,
) : Mapper<RepositoriesDTO, List<Repository>> {

    override fun map(source: RepositoriesDTO): List<Repository> {
        return source.items.map { repository ->
            Repository(
                id = repository.id,
                fullName = repository.full_name,
                name = repository.name,
                description = repository.description,
                owner = ownerMapper.map(repository.owner),
                stars = repository.stargazers_count,
                forks = repository.forks,
                urlRepository = repository.html_url,
            )
        }
    }
}
