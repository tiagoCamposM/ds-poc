package com.example.designsystem.components.creditcard.util

import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.input.OffsetMapping
import androidx.compose.ui.text.input.TransformedText
import androidx.compose.ui.text.input.VisualTransformation
import com.example.designsystem.components.creditcard.models.CreditCardBrand

/**
 * Utilitários puramente visuais e de formatação para cartões de crédito no Design System.
 */
object CreditCardValidation {

    /**
     * Detecta a bandeira do cartão com base nos primeiros dígitos (BIN) para fins visuais.
     */
    fun detectBrand(cardNumber: String): CreditCardBrand {
        val digits = cardNumber.filter { it.isDigit() }
        if (digits.isEmpty()) return CreditCardBrand.UNKNOWN

        // American Express: começa com 34 ou 37
        if (digits.startsWith("34") || digits.startsWith("37")) {
            return CreditCardBrand.AMEX
        }

        // Visa: começa com 4
        if (digits.startsWith("4")) {
            return CreditCardBrand.VISA
        }

        // Mastercard: começa com 51-55 ou 2221-2720
        if (digits.length >= 2) {
            val prefix2 = digits.take(2).toIntOrNull() ?: 0
            if (prefix2 in 51..55) return CreditCardBrand.MASTERCARD
        }
        if (digits.length >= 4) {
            val prefix4 = digits.take(4).toIntOrNull() ?: 0
            if (prefix4 in 2221..2720) return CreditCardBrand.MASTERCARD
        }

        // Elo: prefixes comuns
        val eloPrefixes = listOf(
            "401178", "401179", "438935", "451416", "457393", "457631", "457632",
            "504175", "506699", "506700", "506778", "509000", "509020", "509040",
            "509050", "509068", "509074", "509090", "509094", "509095", "509096",
            "509097", "627780", "636297", "636368", "650031", "650032", "650033",
            "650485", "650541", "650598", "650700", "650720", "650901", "651652",
            "651653", "655000", "655021"
        )
        if (eloPrefixes.any { digits.startsWith(it) }) {
            return CreditCardBrand.ELO
        }
        if (digits.length >= 3) {
            val p3 = digits.take(3).toIntOrNull() ?: 0
            if (p3 in 650..652) return CreditCardBrand.ELO
        }

        return CreditCardBrand.UNKNOWN
    }

    /**
     * Formata o número do cartão em blocos de 4 dígitos.
     */
    fun formatCardNumber(input: String): String {
        val digits = input.filter { it.isDigit() }.take(19)
        return digits.chunked(4).joinToString(" ")
    }

    /**
     * Formata a data de validade como MM/YY.
     */
    fun formatExpiryDate(input: String): String {
        val digits = input.filter { it.isDigit() }.take(4)
        return if (digits.length > 2) {
            "${digits.take(2)}/${digits.drop(2)}"
        } else {
            digits
        }
    }
}

/**
 * VisualTransformation para formatação automática do número do cartão de crédito com espaços a cada 4 dígitos.
 */
class CreditCardNumberVisualTransformation : VisualTransformation {
    override fun filter(text: AnnotatedString): TransformedText {
        val trimmed = text.text.take(19)
        val annotatedString = buildAnnotatedString {
            for (i in trimmed.indices) {
                append(trimmed[i])
                if (i > 0 && (i + 1) % 4 == 0 && i + 1 < trimmed.length) {
                    append(" ")
                }
            }
        }

        val creditCardOffsetTranslator = object : OffsetMapping {
            override fun originalToTransformed(offset: Int): Int {
                if (offset <= 0) return 0
                val vulnerableOffset = offset.coerceAtMost(trimmed.length)
                val spaces = (vulnerableOffset - 1) / 4
                return (vulnerableOffset + spaces).coerceAtMost(annotatedString.length)
            }

            override fun transformedToOriginal(offset: Int): Int {
                if (offset <= 0) return 0
                var spaces = 0
                for (i in 0 until offset.coerceAtMost(annotatedString.length)) {
                    if (annotatedString[i] == ' ') spaces++
                }
                return (offset - spaces).coerceAtMost(trimmed.length)
            }
        }

        return TransformedText(annotatedString, creditCardOffsetTranslator)
    }
}
