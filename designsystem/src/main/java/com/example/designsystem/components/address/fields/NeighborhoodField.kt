package com.example.designsystem.components.address.fields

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
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.designsystem.R

private const val FIELD_SPACING_DP = 4
private const val ERROR_START_PADDING_DP = 16
private const val TRAILING_ICON_SPACING_DP = 4

@Composable
fun NeighborhoodField(
    neighborhood: String,
    errorMessage: String?,
    hasError: Boolean,
    onNeighborhoodChanged: (String) -> Unit,
    onClearNeighborhood: () -> Unit,
    modifier: Modifier = Modifier
) {
    val neighborhoodInteractionSource = remember { MutableInteractionSource() }
    val isNeighborhoodFocused by neighborhoodInteractionSource.collectIsFocusedAsState()
    val showClearButton = neighborhood.isNotEmpty() && isNeighborhoodFocused

    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(FIELD_SPACING_DP.dp)
    ) {
        OutlinedTextField(
            value = neighborhood,
            onValueChange = onNeighborhoodChanged,
            label = { Text(stringResource(R.string.ds_address_bairro_label)) },
            isError = hasError,
            singleLine = true,
            interactionSource = neighborhoodInteractionSource,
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
                        IconButton(onClick = onClearNeighborhood) {
                            Icon(
                                imageVector = Icons.Default.Close,
                                contentDescription = stringResource(R.string.ds_address_clear_bairro)
                            )
                        }
                    }
                }
            }
        )
        if (hasError) {
            Text(
                text = errorMessage.orEmpty(),
                color = MaterialTheme.colorScheme.error,
                style = MaterialTheme.typography.bodySmall,
                modifier = Modifier.padding(start = ERROR_START_PADDING_DP.dp)
            )
        }
    }
}
