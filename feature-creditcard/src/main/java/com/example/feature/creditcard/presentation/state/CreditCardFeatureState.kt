package com.example.feature.creditcard.presentation.state

import androidx.compose.runtime.Immutable
import com.example.designsystem.components.creditcard.state.CreditCardScreenState

@Immutable
data class CreditCardFeatureState(
    val screenState: CreditCardScreenState = CreditCardScreenState()
)
