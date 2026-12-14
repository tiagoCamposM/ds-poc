package com.example.designsystem.components.address.fields

import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsFocusedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.res.stringResource
import com.example.designsystem.R

private const val FIELD_SPACING_DP = 4
private const val ERROR_START_PADDING_DP = 16
private const val LINK_START_PADDING_DP = 4
private const val LINK_TOP_PADDING_DP = 2
private const val LINK_CLICKABLE_PADDING_DP = 4
private const val TRAILING_ICON_SPACING_DP = 4

@Composable
fun CepField(
    cep: String,
    errorMessage: String?,
    hasError: Boolean,
    onCepChanged: (String) -> Unit,
    onClearCep: () -> Unit,
    onClickNotKnowCep: () -> Unit,
    modifier: Modifier = Modifier
) {
    val cepInteractionSource = remember { MutableInteractionSource() }
    val isCepFocused by cepInteractionSource.collectIsFocusedAsState()
    val showClearButton = cep.isNotEmpty() && isCepFocused

    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(FIELD_SPACING_DP.dp)
    ) {
        OutlinedTextField(
            value = cep,
            onValueChange = onCepChanged,
            label = { Text(stringResource(R.string.ds_address_cep_label)) },
            isError = hasError,
            singleLine = true,
            interactionSource = cepInteractionSource,
            modifier = Modifier.fillMaxWidth(),
            trailingIcon = {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(TRAILING_ICON_SPACING_DP.dp)
                ) {
                    if (hasError) {
                        Icon(
                            imageVector = Icons.Default.Warning,
                            contentDescription = stringResource(R.string.ds_address_error),
                            tint = MaterialTheme.colorScheme.error
                        )
                    }
                    if (showClearButton) {
                        IconButton(onClick = onClearCep) {
                            Icon(
                                imageVector = Icons.Default.Close,
                                contentDescription = stringResource(R.string.ds_address_clear_cep)
                            )
                        }
                    }
                }
            },
            colors = OutlinedTextFieldDefaults.colors(
                errorBorderColor = MaterialTheme.colorScheme.error,
                errorLabelColor = MaterialTheme.colorScheme.error,
                errorLeadingIconColor = MaterialTheme.colorScheme.error,
                errorTrailingIconColor = MaterialTheme.colorScheme.error
            )
        )

        if (hasError) {
            Text(
                text = errorMessage.orEmpty(),
                color = MaterialTheme.colorScheme.error,
                style = MaterialTheme.typography.bodySmall,
                modifier = Modifier.padding(start = ERROR_START_PADDING_DP.dp)
            )
        }

        Text(
            text = stringResource(R.string.ds_address_not_know_cep),
            color = MaterialTheme.colorScheme.primary,
            style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.SemiBold),
            modifier = Modifier
                .padding(start = LINK_START_PADDING_DP.dp, top = LINK_TOP_PADDING_DP.dp)
                .clickable(onClick = onClickNotKnowCep)
                .padding(LINK_CLICKABLE_PADDING_DP.dp)
        )
    }
}
