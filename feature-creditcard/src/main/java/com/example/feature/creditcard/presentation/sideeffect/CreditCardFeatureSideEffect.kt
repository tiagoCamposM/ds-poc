package com.example.feature.creditcard.presentation.sideeffect

sealed interface CreditCardFeatureSideEffect {
    data class ShowToast(val message: String) : CreditCardFeatureSideEffect
    data object NavigateBack : CreditCardFeatureSideEffect
}
