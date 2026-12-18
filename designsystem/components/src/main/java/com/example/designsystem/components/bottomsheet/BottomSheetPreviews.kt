package com.example.designsystem.components.bottomsheet

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.designsystem.components.bottomsheet.state.BottomSheetState
import com.example.designsystem.core.components.DsText

private const val BLUR_RADIUS_DP = 16
private const val PADDING_PREVIEW_DP = 24

@OptIn(ExperimentalMaterial3Api::class)
@Preview(showBackground = true, name = "Informational Bottom Sheet with Background Blur")
@Composable
private fun DesignSystemBottomSheetPreview() {
    MaterialTheme {
        Box(modifier = Modifier.fillMaxSize()) {
            // Background content with blur applied when bottom sheet is visible
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .blur(BLUR_RADIUS_DP.dp)
                    .padding(PADDING_PREVIEW_DP.dp),
                contentAlignment = Alignment.Center,
            ) {
                DsText(
                    text = "Background Screen Content (Blurred)",
                    style = MaterialTheme.typography.titleMedium,
                )
            }

            DesignSystemBottomSheet(
                state = BottomSheetState(
                    isVisible = true,
                    title = "Atenção importante",
                    description = "Este é um informativo do sistema para garantir que todas as regras de envio e preenchimento de endereço estejam corretas antes de prosseguir.",
                    buttonText = "Entendi",
                ),
                onDismiss = {},
                onActionClick = {},
            )
        }
    }
}
