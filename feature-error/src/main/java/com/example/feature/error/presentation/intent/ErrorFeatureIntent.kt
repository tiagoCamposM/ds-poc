package com.example.feature.error.presentation.intent

sealed interface ErrorFeatureIntent {
    data object RetryClicked : ErrorFeatureIntent
}
