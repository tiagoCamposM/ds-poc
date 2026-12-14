package com.example.designsystem.components.address.fields

import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsFocusedAsState
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.example.designsystem.R

@Composable
fun ComplementField(
    complement: String,
    onComplementChanged: (String) -> Unit,
    onClearComplement: () -> Unit,
    modifier: Modifier = Modifier
) {
    val complementInteractionSource = remember { MutableInteractionSource() }
    val isComplementFocused by complementInteractionSource.collectIsFocusedAsState()
    val showClearButton = complement.isNotEmpty() && isComplementFocused

    OutlinedTextField(
        value = complement,
        onValueChange = onComplementChanged,
        label = { Text(stringResource(R.string.ds_address_complemento_label)) },
        singleLine = true,
        interactionSource = complementInteractionSource,
        modifier = modifier.fillMaxWidth(),
        trailingIcon = {
            if (showClearButton) {
                IconButton(onClick = onClearComplement) {
                    Icon(
                        imageVector = Icons.Default.Close,
                        contentDescription = stringResource(R.string.ds_address_clear_complemento)
                    )
                }
            }
        }
    )
}
