package com.example.designsystem.components.creditcard.state

import androidx.compose.runtime.Immutable
import com.example.designsystem.components.creditcard.models.CreditCard

@Immutable
data class CreditCardScreenState(
    val cards: List<CreditCard> = emptyList(),
    val isAddBottomSheetOpen: Boolean = false,
    val formState: CreditCardFormState = CreditCardFormState()
) {
    val hasCards: Boolean get() = cards.isNotEmpty()
}
