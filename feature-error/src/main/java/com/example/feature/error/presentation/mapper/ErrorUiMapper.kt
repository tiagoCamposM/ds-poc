package com.example.feature.error.presentation.mapper

import androidx.compose.runtime.Composable
import com.example.designsystem.components.error.state.ErrorScreenState
import com.example.feature.error.presentation.state.ErrorFeatureState

@Composable
fun ErrorFeatureState.toErrorScreenState(): ErrorScreenState {
    return ErrorScreenState(
        title = title,
        message = message,
        buttonText = buttonText,
        isNetworkError = isNetworkError,
    )
}
