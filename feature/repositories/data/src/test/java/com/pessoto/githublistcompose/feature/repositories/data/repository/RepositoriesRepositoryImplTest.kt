package com.pessoto.githublistcompose.feature.repositories.data.repository

import com.pessoto.githublistcompose.feature.repositories.data.mapper.RepositoryMapper
import com.pessoto.githublistcompose.feature.repositories.data.model.OwnerDTO
import com.pessoto.githublistcompose.feature.repositories.data.model.RepositoriesDTO
import com.pessoto.githublistcompose.feature.repositories.data.model.RepositoryDTO
import com.pessoto.githublistcompose.feature.repositories.data.source.remote.RepositoriesRemoteDataSource
import com.pessoto.githublistcompose.feature.repositories.domain.entity.Owner
import com.pessoto.githublistcompose.feature.repositories.domain.entity.Repository
import io.mockk.MockKAnnotations
import io.mockk.coEvery
import io.mockk.every
import io.mockk.impl.annotations.RelaxedMockK
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertThrows
import org.junit.Before
import org.junit.Test

internal class RepositoriesRepositoryImplTest {

    @RelaxedMockK
    private lateinit var remoteDataSource: RepositoriesRemoteDataSource

    @RelaxedMockK
    private lateinit var mapper: RepositoryMapper
    private lateinit var repository: RepositoriesRepositoryImpl

    @Before
    fun setUp() {
        MockKAnnotations.init(this)
        repository = RepositoriesRepositoryImpl(remoteDataSource, mapper)
    }

    @Test
    fun `Given language and page When fetchRepositories Then returns mapped list`() = runBlocking {
        val language = "kotlin"
        val page = 1
        val response = RepositoriesDTO(
            listOf(
                RepositoryDTO(
                    id = 1L,
                    full_name = "User/Repo1",
                    name = "Repo1",
                    description = "Test Repo",
                    owner = OwnerDTO(
                        avatar_url = "https://avatar.url",
                        login = "https://owner.url",
                    ),
                    stargazers_count = 100L,
                    forks = 10L,
                    html_url = "https://repo.url",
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
            )
        )
        coEvery { remoteDataSource.fetchRepositories(language, page) } returns response
        every { mapper.map(response) } returns expected

        val result = repository.fetchRepositories(language, page).first()

        assertEquals(expected, result)
    }

    @Test
    fun `Given language and page When fetchRepositories throws exception Then error is propagated`() {
        runBlocking {
            val language = "kotlin"
            val page = 1
            coEvery {
                remoteDataSource.fetchRepositories(language, page)
            } throws RuntimeException("Network error")

            assertThrows(RuntimeException::class.java) {
                runBlocking {
                    repository.fetchRepositories(language, page).first()
                }
            }
        }
    }
}
