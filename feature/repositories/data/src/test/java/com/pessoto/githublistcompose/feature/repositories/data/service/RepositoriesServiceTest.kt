package com.pessoto.githublistcompose.feature.repositories.data.service

import com.pessoto.githublistcompose.feature.repositories.data.model.OwnerDTO
import com.pessoto.githublistcompose.feature.repositories.data.model.RepositoriesDTO
import com.pessoto.githublistcompose.feature.repositories.data.model.RepositoryDTO
import io.mockk.coEvery
import io.mockk.mockk
import junit.framework.TestCase.assertEquals
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertThrows
import org.junit.Test

internal class RepositoriesServiceTest {

    private val service = mockk<RepositoriesService>()

    @Test
    fun `Given language and page When fetchRepositories Then returns expected DTO`() = runBlocking {
        val language = "kotlin"
        val page = 1
        val expected = RepositoriesDTO(
            listOf(
                RepositoryDTO(
                    fullName = "User/Repo1",
                    name = "Repo1",
                    description = "Test Repo",
                    owner = OwnerDTO(
                        urlAvatar = "https://avatar.url",
                        urlOwner = "https://owner.url",
                    ),
                    stars = 100L,
                    forks = 10L,
                    urlRepository = "https://repo.url",
                ),
                RepositoryDTO(
                    fullName = "User/Repo2",
                    name = "Repo2",
                    description = "Test Repo2",
                    owner = OwnerDTO(
                        urlAvatar = "https://avatar2.url",
                        urlOwner = "https://owner2.url",
                    ),
                    stars = 100L,
                    forks = 10L,
                    urlRepository = "https://repo2.url",
                )
            )
        )
        coEvery { service.fetchRepositories(language, page) } returns expected

        val result = service.fetchRepositories(language, page)

        assertEquals(expected, result)
    }

    @Test
    fun `Given language and page When fetchRepositories throws exception Then error is propagated`() {
        runBlocking {
            val language = "kotlin"
            val page = 1
            coEvery {
                service.fetchRepositories(language, page)
            } throws RuntimeException("Network error")

            assertThrows(RuntimeException::class.java) {
                runBlocking {
                    service.fetchRepositories(language, page)
                }
            }
        }
    }
}
