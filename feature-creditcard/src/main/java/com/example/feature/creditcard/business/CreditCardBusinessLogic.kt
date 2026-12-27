package com.example.feature.creditcard.business

import com.example.designsystem.components.creditcard.models.CreditCard
import com.example.designsystem.components.creditcard.models.CreditCardBrand
import com.example.designsystem.components.creditcard.state.CreditCardFormState
import java.util.Calendar
import java.util.UUID

/**
 * Business logic layer for Credit Card feature, containing validation rules (Luhn, expiry, CVV),
 * form validation, and card management logic (add, delete, set default).
 */
class CreditCardBusinessLogic {

    fun validateForm(form: CreditCardFormState): Boolean {
        val isNumberValid = isValidLuhn(form.rawNumber)
        val isExpiryValid = isValidExpiryDate(form.expiryDate)
        val isCvvValid = isValidCvv(form.cvv, form.brand)
        val isNameValid = form.cardholderName.isNotBlank()
        return isNumberValid && isExpiryValid && isCvvValid && isNameValid
    }

    fun isValidLuhn(cardNumber: String): Boolean {
        val digits = cardNumber.filter { it.isDigit() }
        if (digits.length < 13 || digits.length > 19) return false

        var sum = 0
        var alternate = false
        for (i in digits.length - 1 downTo 0) {
            var n = digits[i].toString().toInt()
            if (alternate) {
                n *= 2
                if (n > 9) {
                    n = (n % 10) + 1
                }
            }
            sum += n
            alternate = !alternate
        }
        return (sum % 10 == 0)
    }

    fun isValidExpiryDate(expiryDate: String): Boolean {
        if (expiryDate.length != 5 || !expiryDate.contains("/")) return false
        val parts = expiryDate.split("/")
        if (parts.size != 2) return false

        val month = parts[0].toIntOrNull() ?: return false
        val year = parts[1].toIntOrNull() ?: return false

        if (month !in 1..12) return false

        val fullYear = 2000 + year
        val calendar = Calendar.getInstance()
        val currentYear = calendar.get(Calendar.YEAR)
        val currentMonth = calendar.get(Calendar.MONTH) + 1

        if (fullYear < currentYear) return false
        if (fullYear == currentYear && month < currentMonth) return false

        return true
    }

    fun isValidCvv(cvv: String, brand: CreditCardBrand): Boolean {
        val digits = cvv.filter { it.isDigit() }
        val requiredLength = if (brand == CreditCardBrand.AMEX) 4 else 3
        return digits.length == requiredLength
    }

    fun createCard(form: CreditCardFormState, currentCards: List<CreditCard>): CreditCard {
        return CreditCard(
            id = UUID.randomUUID().toString(),
            last4 = form.rawNumber.takeLast(4),
            cardholderName = form.cardholderName,
            expiryDate = form.expiryDate,
            brand = form.brand,
            isDefault = currentCards.isEmpty()
        )
    }

    fun deleteCard(cards: List<CreditCard>, cardId: String): List<CreditCard> {
        val mutableCards = cards.toMutableList()
        val index = mutableCards.indexOfFirst { it.id == cardId }
        if (index != -1) {
            val removed = mutableCards.removeAt(index)
            if (removed.isDefault && mutableCards.isNotEmpty()) {
                mutableCards[0] = mutableCards[0].copy(isDefault = true)
            }
        }
        return mutableCards
    }

    fun setDefaultCard(cards: List<CreditCard>, cardId: String): List<CreditCard> {
        return cards.map { card ->
            card.copy(isDefault = card.id == cardId)
        }
    }
}
