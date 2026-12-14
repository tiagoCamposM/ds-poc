package com.example.feature.bottomsheet.presentation.sideeffect

sealed interface BottomSheetFeatureSideEffect {
    data object NavigateBack : BottomSheetFeatureSideEffect
    data class ShowToast(val message: String) : BottomSheetFeatureSideEffect
}
