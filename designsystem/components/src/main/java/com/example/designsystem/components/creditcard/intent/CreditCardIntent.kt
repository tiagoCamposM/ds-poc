package com.example.designsystem.components.creditcard.intent

sealed interface CreditCardIntent {
    data class UpdateCardNumber(val number: String) : CreditCardIntent
    data object ClearCardNumber : CreditCardIntent
    data class UpdateCardholderName(val name: String) : CreditCardIntent
    data class UpdateExpiryDate(val expiry: String) : CreditCardIntent
    data class UpdateCvv(val cvv: String) : CreditCardIntent
    data object SubmitCard : CreditCardIntent
    data object OpenAddBottomSheet : CreditCardIntent
    data object CloseAddBottomSheet : CreditCardIntent
    data class DeleteCard(val cardId: String) : CreditCardIntent
    data class SetDefaultCard(val cardId: String) : CreditCardIntent
}
