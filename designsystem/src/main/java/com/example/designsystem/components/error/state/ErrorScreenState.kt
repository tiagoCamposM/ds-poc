package com.example.designsystem.components.error.state

import androidx.compose.runtime.Immutable

@Immutable
data class ErrorScreenState(
    val title: String,
    val message: String,
    val buttonText: String,
    val isNetworkError: Boolean = false,
) {
    val hasTitle: Boolean get() = title.isNotBlank()
    val hasMessage: Boolean get() = message.isNotBlank()
    val hasButtonText: Boolean get() = buttonText.isNotBlank()
}
