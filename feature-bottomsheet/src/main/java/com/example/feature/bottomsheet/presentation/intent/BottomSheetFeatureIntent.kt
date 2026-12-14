package com.example.feature.bottomsheet.presentation.intent

sealed interface BottomSheetFeatureIntent {
    data object ShowBottomSheet : BottomSheetFeatureIntent
    data object DismissBottomSheet : BottomSheetFeatureIntent
    data object ClickActionButton : BottomSheetFeatureIntent
}
