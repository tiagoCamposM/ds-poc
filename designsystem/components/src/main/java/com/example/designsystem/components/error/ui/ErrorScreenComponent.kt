package com.example.designsystem.components.error.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.designsystem.components.error.state.ErrorScreenState
import com.example.designsystem.core.components.DsButton
import com.example.designsystem.core.components.DsIcon
import com.example.designsystem.core.components.DsText

private const val ICON_SIZE_DP = 72
private const val SPACING_SMALL_DP = 8
private const val SPACING_LARGE_DP = 24
private const val PADDING_CONTAINER_DP = 24
private const val BUTTON_HEIGHT_DP = 50

@Composable
fun ErrorScreenComponent(
    state: ErrorScreenState,
    onRetryClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(PADDING_CONTAINER_DP.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        DsIcon(
            imageVector = Icons.Default.Warning,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.error,
            modifier = Modifier.size(ICON_SIZE_DP.dp),
        )

        Spacer(modifier = Modifier.height(SPACING_LARGE_DP.dp))

        if (state.hasTitle) {
            DsText(
                text = state.title,
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.onSurface,
                textAlign = TextAlign.Center,
            )
            Spacer(modifier = Modifier.height(SPACING_SMALL_DP.dp))
        }

        if (state.hasMessage) {
            DsText(
                text = state.message,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center,
            )
            Spacer(modifier = Modifier.height(SPACING_LARGE_DP.dp))
        }

        if (state.hasButtonText) {
            DsButton(
                onClick = onRetryClick,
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
