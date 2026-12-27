package com.example.designsystem.components.creditcard.models

import androidx.compose.ui.graphics.Color

/**
 * Representa a bandeira de um cartão de crédito.
 */
enum class CreditCardBrand(
    val displayName: String,
    val primaryColor: Color,
    val secondaryColor: Color
) {
    VISA(
        displayName = "Visa",
        primaryColor = Color(0xFF1A1F71),
        secondaryColor = Color(0xFF2E3192)
    ),
    MASTERCARD(
        displayName = "Mastercard",
        primaryColor = Color(0xFFEB001B),
        secondaryColor = Color(0xFFF79E1B)
    ),
    AMEX(
        displayName = "American Express",
        primaryColor = Color(0xFF006FCF),
        secondaryColor = Color(0xFF00A4E4)
    ),
    ELO(
        displayName = "Elo",
        primaryColor = Color(0xFFED1C24),
        secondaryColor = Color(0xFFFFCC00)
    ),
    UNKNOWN(
        displayName = "Cartão",
        primaryColor = Color(0xFF424242),
        secondaryColor = Color(0xFF616161)
    )
}

/**
 * Modelo de dados que representa um cartão de crédito cadastrado.
 */
data class CreditCard(
    val id: String,
    val last4: String,
    val cardholderName: String,
    val expiryDate: String, // Formato MM/YY
    val brand: CreditCardBrand,
    val isDefault: Boolean = false
)
