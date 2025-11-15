package com.pessoto.githublistcompose.feature.repositories.data.mapper

import com.pessoto.githublistcompose.feature.repositories.data.model.OwnerDTO
import com.pessoto.githublistcompose.feature.repositories.domain.entity.Owner
import org.junit.Assert.assertEquals
import org.junit.Test

internal class OwnerMapperTest {
    private val mapper = OwnerMapper()

    @Test
    fun `map should convert OwnerDTO to Owner correctly`() {
        val dto = OwnerDTO(
            urlAvatar = "https://avatar.url",
            urlOwner = "https://owner.url"
        )
        val expected = Owner(
            urlAvatar = "https://avatar.url",
            urlOwner = "https://owner.url"
        )

        val result = mapper.map(dto)

        assertEquals(expected, result)
    }
}
