package com.pessoto.githublistcompose.feature.repositories.data.mapper

import com.pessoto.githublistcompose.feature.repositories.data.model.OwnerDTO
import com.pessoto.githublistcompose.feature.repositories.data.model.RepositoriesDTO
import com.pessoto.githublistcompose.feature.repositories.data.model.RepositoryDTO
import com.pessoto.githublistcompose.feature.repositories.domain.entity.Owner
import com.pessoto.githublistcompose.feature.repositories.domain.entity.Repository
import org.junit.Assert.assertEquals
import org.junit.Test

internal class RepositoryMapperTest {
    private val ownerMapper = OwnerMapper()
    private val mapper = RepositoryMapper(ownerMapper)

    @Test
    fun `map should convert RepositoriesDTO to List of Repository correctly`() {
        val dto = RepositoriesDTO(
            items = listOf(
                RepositoryDTO(
                    id = 1L,
                    full_name = "User/Repo1",
                    name = "Repo1",
                    description = "Test Repo",
                    owner = OwnerDTO(
                        avatar_url = "https://avatar.url",
                        login = "https://owner.url"
                    ),
                    stargazers_count = 100L,
                    forks = 10L,
                    html_url = "https://repo.url"
                ),
                RepositoryDTO(
                    id = 2L,
                    full_name = "User/Repo2",
                    name = "Repo2",
                    description = "Test Repo2",
                    owner = OwnerDTO(
                        avatar_url = "https://avatar2.url",
                        login = "https://owner2.url"
                    ),
                    stargazers_count = 200L,
                    forks = 20L,
                    html_url = "https://repo2.url"
                )
            )
        )
        val expected = listOf(
            Repository(
                id = 1L,
                fullName = "User/Repo1",
                name = "Repo1",
                description = "Test Repo",
                owner = Owner(
                    urlAvatar = "https://avatar.url",
                    name = "https://owner.url"
                ),
                stars = 100L,
                forks = 10L,
                urlRepository = "https://repo.url"
            ),
            Repository(
                id = 2L,
                fullName = "User/Repo2",
                name = "Repo2",
                description = "Test Repo2",
                owner = Owner(
                    urlAvatar = "https://avatar2.url",
                    name = "https://owner2.url"
                ),
                stars = 200L,
                forks = 20L,
                urlRepository = "https://repo2.url"
            )
        )

        val result = mapper.map(dto)

        assertEquals(expected, result)
    }
}
