package com.example.designsystem.components.creditcard.state

import androidx.compose.runtime.Immutable
import com.example.designsystem.components.creditcard.models.CreditCardBrand
import com.example.designsystem.components.creditcard.util.CreditCardValidation

@Immutable
data class CreditCardFormState(
    val rawNumber: String = "",
    val cardholderName: String = "",
    val expiryDate: String = "",
    val cvv: String = "",
    val numberError: String? = null,
    val nameError: String? = null,
    val expiryError: String? = null,
    val cvvError: String? = null,
    val isSubmitEnabled: Boolean = false,
    val isLoading: Boolean = false
) {
    val brand: CreditCardBrand get() = CreditCardValidation.detectBrand(rawNumber)
}
