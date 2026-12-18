package com.example.designsystem.components.address.fields

import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsFocusedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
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
import com.example.designsystem.core.components.DsIcon
import com.example.designsystem.core.components.DsIconButton
import com.example.designsystem.core.components.DsOutlinedTextField
import com.example.designsystem.core.components.DsText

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

    DsOutlinedTextField(
        value = neighborhood,
        onValueChange = onNeighborhoodChanged,
        label = { DsText(stringResource(R.string.ds_address_bairro_label)) },
        isError = hasError,
        errorMessage = errorMessage,
        singleLine = true,
        interactionSource = neighborhoodInteractionSource,
        modifier = modifier.fillMaxWidth(),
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
                    DsIconButton(onClick = onClearNeighborhood) {
                        DsIcon(
                            imageVector = Icons.Default.Close,
                            contentDescription = stringResource(R.string.ds_address_clear_bairro)
                        )
                    }
                }
            }
        }
    )
}
