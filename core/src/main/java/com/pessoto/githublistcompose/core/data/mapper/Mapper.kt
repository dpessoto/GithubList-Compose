package com.pessoto.githublistcompose.core.data.mapper

interface Mapper<S, T> {
    fun map(source: S): T
}
