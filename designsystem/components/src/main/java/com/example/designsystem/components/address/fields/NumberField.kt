package com.example.designsystem.components.address.fields

import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsFocusedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.designsystem.components.R
import com.example.designsystem.core.components.DsCheckBox
import com.example.designsystem.core.components.DsIcon
import com.example.designsystem.core.components.DsIconButton
import com.example.designsystem.core.components.DsOutlinedTextField
import com.example.designsystem.core.components.DsText

private const val FIELD_SPACING_DP = 4
private const val CHECKBOX_TOP_PADDING_DP = 4
private const val CHECKBOX_SPACING_DP = 8
private const val TRAILING_ICON_SPACING_DP = 4

@Composable
fun NumberField(
    number: String,
    errorMessage: String?,
    hasError: Boolean,
    isWithoutNumber: Boolean,
    onNumberChanged: (String) -> Unit,
    onClearNumber: () -> Unit,
    onToggleWithoutNumber: (Boolean) -> Unit,
    modifier: Modifier = Modifier
) {
    val numberInteractionSource = remember { MutableInteractionSource() }
    val isNumberFocused by numberInteractionSource.collectIsFocusedAsState()
    val showClearButton = number.isNotEmpty() && !isWithoutNumber && isNumberFocused

    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(FIELD_SPACING_DP.dp)
    ) {
        DsOutlinedTextField(
            value = number,
            onValueChange = onNumberChanged,
            label = { DsText(stringResource(R.string.ds_address_numero_label)) },
            enabled = !isWithoutNumber,
            isError = hasError,
            errorMessage = errorMessage,
            singleLine = true,
            interactionSource = numberInteractionSource,
            modifier = Modifier.fillMaxWidth(),
            trailingIcon = {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(TRAILING_ICON_SPACING_DP.dp)
                ) {
                    if (hasError) {
                        DsIcon(
                            imageVector = Icons.Default.Warning,
                            contentDescription = stringResource(R.string.ds_address_error),
                            tint = MaterialTheme.colorScheme.error
                        )
                    }
                    if (showClearButton) {
                        DsIconButton(onClick = onClearNumber) {
                            DsIcon(
                                imageVector = Icons.Default.Close,
                                contentDescription = stringResource(R.string.ds_address_clear_numero)
                            )
                        }
                    }
                }
            }
        )

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = CHECKBOX_TOP_PADDING_DP.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            DsCheckBox(
                checked = isWithoutNumber,
                onCheckedChange = onToggleWithoutNumber
            )
            Spacer(modifier = Modifier.width(CHECKBOX_SPACING_DP.dp))
            DsText(
                text = stringResource(R.string.ds_address_without_number),
                style = MaterialTheme.typography.bodyMedium,
                modifier = Modifier.clickable {
                    onToggleWithoutNumber(!isWithoutNumber)
                }
            )
        }
    }
}
