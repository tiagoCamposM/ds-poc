package com.example.feature.bottomsheet.presentation.mapper

import androidx.compose.runtime.Composable
import com.example.designsystem.components.bottomsheet.state.BottomSheetState
import com.example.feature.bottomsheet.presentation.state.BottomSheetFeatureState

@Composable
fun BottomSheetFeatureState.toBottomSheetState(): BottomSheetState {
    return BottomSheetState(
        isVisible = isBottomSheetVisible,
        title = title,
        description = description,
        buttonText = buttonText,
    )
}
