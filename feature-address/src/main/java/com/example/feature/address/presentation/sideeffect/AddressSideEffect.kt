package com.example.feature.address.presentation.sideeffect

sealed interface AddressSideEffect {
    data class ShowMessage(val message: String) : AddressSideEffect
    data object NavigateBack : AddressSideEffect
}
