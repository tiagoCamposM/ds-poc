package com.example.designsystem.components.creditcard.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.SheetState
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import com.example.designsystem.components.R
import com.example.designsystem.components.creditcard.intent.CreditCardIntent
import com.example.designsystem.components.creditcard.state.CreditCardFormState
import com.example.designsystem.components.creditcard.util.CreditCardNumberVisualTransformation
import com.example.designsystem.core.components.DsButton
import com.example.designsystem.core.components.DsOutlinedTextField
import com.example.designsystem.core.components.DsText

/**
 * Bottom Sheet stateless component for registering a new credit card.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CreditCardBottomSheet(
    formState: CreditCardFormState,
    onIntent: (CreditCardIntent) -> Unit,
    onDismiss: () -> Unit,
    modifier: Modifier = Modifier,
    sheetState: SheetState = rememberModalBottomSheetState()
) {
    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState,
        modifier = modifier
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(24.dp)
        ) {
            DsText(
                text = stringResource(R.string.ds_credit_card_add_title),
                style = MaterialTheme.typography.titleLarge
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Número do Cartão
            DsOutlinedTextField(
                value = formState.rawNumber,
                onValueChange = { onIntent(CreditCardIntent.UpdateCardNumber(it)) },
                label = { DsText(stringResource(R.string.ds_credit_card_number_label, formState.brand.displayName)) },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                visualTransformation = CreditCardNumberVisualTransformation(),
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(12.dp))

            // Nome do Titular
            DsOutlinedTextField(
                value = formState.cardholderName,
                onValueChange = { onIntent(CreditCardIntent.UpdateCardholderName(it)) },
                label = { DsText(stringResource(R.string.ds_credit_card_name_label)) },
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(12.dp))

            // Validade e CVV na mesma linha
            Row(
                modifier = Modifier.fillMaxWidth()
            ) {
                DsOutlinedTextField(
                    value = formState.expiryDate,
                    onValueChange = { onIntent(CreditCardIntent.UpdateExpiryDate(it)) },
                    label = { DsText(stringResource(R.string.ds_credit_card_expiry_label)) },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    singleLine = true,
                    modifier = Modifier.weight(1f)
                )

                Spacer(modifier = Modifier.width(12.dp))

                DsOutlinedTextField(
                    value = formState.cvv,
                    onValueChange = { onIntent(CreditCardIntent.UpdateCvv(it)) },
                    label = { DsText(stringResource(R.string.ds_credit_card_cvv_label)) },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    visualTransformation = PasswordVisualTransformation(),
                    singleLine = true,
                    modifier = Modifier.weight(1f)
                )
            }

            Spacer(modifier = Modifier.height(24.dp))

            DsButton(
                onClick = { onIntent(CreditCardIntent.SubmitCard) },
                enabled = formState.isSubmitEnabled,
                modifier = Modifier.fillMaxWidth()
            ) {
                DsText(text = stringResource(R.string.ds_credit_card_save))
            }

            Spacer(modifier = Modifier.height(32.dp))
        }
    }
}
