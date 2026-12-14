package com.example.feature.error.presentation.sideeffect

sealed interface ErrorFeatureSideEffect {
    data class ShowToast(val message: String) : ErrorFeatureSideEffect
}
