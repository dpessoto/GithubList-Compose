package com.pessoto.githublistcompose.feature.repositories.data.source

import androidx.paging.PagingConfig
import androidx.paging.PagingSource
import androidx.paging.PagingState
import com.pessoto.githublistcompose.feature.repositories.data.mapper.RepositoryMapper
import com.pessoto.githublistcompose.feature.repositories.data.model.OwnerDTO
import com.pessoto.githublistcompose.feature.repositories.data.model.RepositoriesDTO
import com.pessoto.githublistcompose.feature.repositories.data.model.RepositoryDTO
import com.pessoto.githublistcompose.feature.repositories.data.source.remote.RepositoriesRemoteDataSource
import com.pessoto.githublistcompose.feature.repositories.domain.entity.Owner
import com.pessoto.githublistcompose.feature.repositories.domain.entity.Repository
import io.mockk.MockKAnnotations
import io.mockk.coEvery
import io.mockk.impl.annotations.MockK
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test

class RepositoriesPagingSourceTest {

    @MockK
    private lateinit var repositoriesDataSource: RepositoriesRemoteDataSource

    @MockK
    private lateinit var mapper: RepositoryMapper

    private lateinit var pagingSource: RepositoriesPagingSource

    @Before
    fun setUp() {
        MockKAnnotations.init(this)
        pagingSource = RepositoriesPagingSource("kotlin", repositoriesDataSource, mapper)
    }

    @Test
    fun `load returns page when successful`() = runBlocking {
        val repositoriesResponse = RepositoriesDTO(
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

        coEvery {
            repositoriesDataSource.fetchRepositories(any(), any())
        } returns repositoriesResponse
        coEvery { mapper.map(repositoriesResponse) } returns expected

        val loadParams = PagingSource.LoadParams.Refresh<Int>(
            key = null,
            loadSize = 15,
            placeholdersEnabled = false
        )
        val result = pagingSource.load(loadParams)

        val expectedPage = PagingSource.LoadResult.Page(
            data = expected,
            prevKey = null,
            nextKey = 2
        )
        assertEquals(expectedPage, result)
    }

    @Test
    fun `load returns error when exception thrown`() = runBlocking {
        val exception = RuntimeException("Error fetching repositories")
        coEvery {
            repositoriesDataSource.fetchRepositories(any(), any())
        } throws exception

        val loadParams = PagingSource.LoadParams.Refresh<Int>(
            key = null,
            loadSize = 15,
            placeholdersEnabled = false
        )
        val result = pagingSource.load(loadParams)

        val expected = PagingSource.LoadResult.Error<Int, Repository>(exception)
        assertEquals(expected, result)
    }

    @Test
    fun `getRefreshKey returns anchor position`() {
        val state = PagingState<Int, Repository>(
            pages = listOf(),
            anchorPosition = 1,
            config = PagingConfig(pageSize = 30),
            leadingPlaceholderCount = 0
        )

        val refreshKey = pagingSource.getRefreshKey(state)

        assertEquals(1, refreshKey)
    }
}
