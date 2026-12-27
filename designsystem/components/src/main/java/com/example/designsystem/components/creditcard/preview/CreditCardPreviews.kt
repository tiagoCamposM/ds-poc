package com.example.designsystem.components.creditcard.preview

import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.example.designsystem.components.creditcard.models.CreditCard
import com.example.designsystem.components.creditcard.models.CreditCardBrand
import com.example.designsystem.components.creditcard.state.CreditCardFormState
import com.example.designsystem.components.creditcard.state.CreditCardScreenState
import com.example.designsystem.components.creditcard.ui.CreditCardBottomSheet
import com.example.designsystem.components.creditcard.ui.CreditCardCardView
import com.example.designsystem.components.creditcard.ui.CreditCardScreen

@Preview(name = "Credit Card - Visa", showBackground = true)
@Composable
fun CreditCardVisaPreview() {
    val sampleCard = CreditCard(
        id = "1",
        last4 = "4242",
        cardholderName = "JOAO DA SILVA",
        expiryDate = "12/28",
        brand = CreditCardBrand.VISA,
        isDefault = true
    )
    CreditCardCardView(card = sampleCard)
}

@Preview(name = "Credit Card - Mastercard", showBackground = true)
@Composable
fun CreditCardMastercardPreview() {
    val sampleCard = CreditCard(
        id = "2",
        last4 = "8888",
        cardholderName = "MARIA OLIVEIRA",
        expiryDate = "09/27",
        brand = CreditCardBrand.MASTERCARD,
        isDefault = false
    )
    CreditCardCardView(card = sampleCard)
}

@OptIn(ExperimentalMaterial3Api::class)
@Preview(name = "Credit Card Bottom Sheet", showBackground = true)
@Composable
fun CreditCardBottomSheetPreview() {
    val formState = CreditCardFormState(
        rawNumber = "4242424242424242",
        cardholderName = "JOAO DA SILVA",
        expiryDate = "12/28",
        cvv = "123"
    )
    CreditCardBottomSheet(
        formState = formState,
        onIntent = {},
        onDismiss = {}
    )
}

@Preview(name = "Credit Card Screen - With Cards", showBackground = true)
@Composable
fun CreditCardScreenPreview() {
    val cards = listOf(
        CreditCard(
            id = "1",
            last4 = "4242",
            cardholderName = "JOAO DA SILVA",
            expiryDate = "12/28",
            brand = CreditCardBrand.VISA,
            isDefault = true
        ),
        CreditCard(
            id = "2",
            last4 = "8888",
            cardholderName = "JOAO DA SILVA",
            expiryDate = "09/27",
            brand = CreditCardBrand.MASTERCARD,
            isDefault = false
        )
    )
    val state = CreditCardScreenState(
        cards = cards,
        isAddBottomSheetOpen = false
    )
    CreditCardScreen(
        state = state,
        onIntent = {},
        onBack = {}
    )
}

@Preview(name = "Credit Card Screen - Empty", showBackground = true)
@Composable
fun CreditCardScreenEmptyPreview() {
    val state = CreditCardScreenState(
        cards = emptyList(),
        isAddBottomSheetOpen = false
    )
    CreditCardScreen(
        state = state,
        onIntent = {},
        onBack = {}
    )
}
