package com.example.designsystem.components.bottomsheet.state

import androidx.compose.runtime.Immutable

@Immutable
data class BottomSheetState(
    val isVisible: Boolean = false,
    val title: String = "",
    val description: String = "",
    val buttonText: String = "",
) {
    val hasTitle: Boolean get() = title.isNotBlank()
    val hasDescription: Boolean get() = description.isNotBlank()
}
