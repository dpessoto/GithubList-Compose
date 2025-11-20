package com.pessoto.githublistcompose.feature.repositories.data.source.remote

import com.pessoto.githublistcompose.feature.repositories.data.model.OwnerDTO
import com.pessoto.githublistcompose.feature.repositories.data.model.RepositoriesDTO
import com.pessoto.githublistcompose.feature.repositories.data.model.RepositoryDTO
import com.pessoto.githublistcompose.feature.repositories.data.service.RepositoriesService
import io.mockk.MockKAnnotations
import io.mockk.coEvery
import io.mockk.impl.annotations.RelaxedMockK
import junit.framework.TestCase.assertEquals
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertThrows
import org.junit.Before
import org.junit.Test

internal class RepositoriesRemoteDataSourceImplTest {

    @RelaxedMockK
    private lateinit var service:RepositoriesService
    private lateinit var dataSource: RepositoriesRemoteDataSourceImpl

    @Before
    fun setUp() {
        MockKAnnotations.init(this)
        dataSource = RepositoriesRemoteDataSourceImpl(service)
    }

    @Test
    fun `Given language and page When fetchRepositories Then returns expected DTO`() = runBlocking {
        val language = "kotlin"
        val page = 1
        val expected = RepositoriesDTO(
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
        coEvery { service.fetchRepositories(language, page) } returns expected

        val result = dataSource.fetchRepositories(language, page)

        assertEquals(expected, result)
    }

    @Test
    fun `Given language and page When fetchRepositories throws exception Then error is propagated`() {
        runBlocking {
            val language = "kotlin"
            val page = 1
            coEvery { service.fetchRepositories(language, page) } throws RuntimeException("Network error")

            assertThrows(RuntimeException::class.java) {
                runBlocking {
                    dataSource.fetchRepositories(language, page)
                }
            }
        }
    }
}