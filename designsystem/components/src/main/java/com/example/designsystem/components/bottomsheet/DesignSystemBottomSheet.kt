package com.example.designsystem.components.bottomsheet

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.designsystem.components.bottomsheet.state.BottomSheetState
import com.example.designsystem.core.components.DsButton
import com.example.designsystem.core.components.DsText

private const val BOTTOM_SHEET_PADDING_DP = 24
private const val SPACING_SMALL_DP = 8
private const val SPACING_MEDIUM_DP = 16
private const val BUTTON_HEIGHT_DP = 50

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DesignSystemBottomSheet(
    state: BottomSheetState,
    onDismiss: () -> Unit,
    onActionClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    if (state.isVisible) {
        ModalBottomSheet(
            onDismissRequest = onDismiss,
            modifier = modifier,
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .navigationBarsPadding()
                    .padding(BOTTOM_SHEET_PADDING_DP.dp),
                verticalArrangement = Arrangement.spacedBy(SPACING_MEDIUM_DP.dp),
                horizontalAlignment = Alignment.Start,
            ) {
                DsText(
                    text = state.title,
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.onSurface,
                )

                DsText(
                    text = state.description,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )

                Spacer(modifier = Modifier.height(SPACING_SMALL_DP.dp))

                DsButton(
                    onClick = onActionClick,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(BUTTON_HEIGHT_DP.dp),
                ) {
                    DsText(
                        text = state.buttonText,
                        style = MaterialTheme.typography.titleMedium,
                    )
                }
            }
        }
    }
}
