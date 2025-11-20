package com.pessoto.githublistcompose.ui.extension

import com.pessoto.githublistcompose.ui.R
import com.pessoto.githublistcompose.ui.util.TextContentType
import kotlinx.collections.immutable.persistentListOf

fun Long.toAbbreviatedString(): TextContentType {
    return when {
        this >= 1_000_000_000_000L -> TextContentType.TextResource(
            R.string.suffix_trillion,
            persistentListOf(TextContentType.Text("%.1f".format(this / 1_000_000_000_000f)))
        )
        this >= 1_000_000_000L -> TextContentType.TextResource(
            R.string.suffix_billion,
            persistentListOf(TextContentType.Text("%.1f".format(this / 1_000_000_000f)))
        )
        this >= 1_000_000L -> TextContentType.TextResource(
            R.string.suffix_million,
            persistentListOf(TextContentType.Text("%.1f".format(this / 1_000_000f)))
        )
        this >= 1_000L -> TextContentType.TextResource(
            R.string.suffix_thousand,
            persistentListOf(TextContentType.Text("%.1f".format(this / 1_000f)))
        )
        else -> TextContentType.Text(this.toString())
    }
}
