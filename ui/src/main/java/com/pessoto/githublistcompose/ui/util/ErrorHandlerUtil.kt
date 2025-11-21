package com.pessoto.githublistcompose.ui.util

import com.pessoto.githublistcompose.ui.R
import com.pessoto.githublistcompose.ui.molecule.ErrorHandler
import com.pessoto.githublistcompose.ui.molecule.ErrorTypes
import java.io.IOException

fun getHandleError(throwable: Throwable, onClick: () -> Unit): ErrorHandler {
    val description = when (throwable) {
        is IOException -> R.string.network_error_message
        else -> R.string.generic_message_error
    }

    return ErrorHandler(
        error = ErrorTypes.Simple(
            iconRes = R.drawable.ic_warning_generic_error,
            title = TextContentType.TextResource(R.string.generic_title_error),
            description = TextContentType.TextResource(description),
            buttonText = TextContentType.TextResource(R.string.generic_button_error),
        ), onClick = {
            onClick()
        }
    )
}
