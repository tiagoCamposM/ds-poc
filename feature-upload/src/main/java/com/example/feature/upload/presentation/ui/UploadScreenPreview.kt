package com.example.feature.upload.presentation.ui

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.example.feature.upload.presentation.viewmodel.UploadFileStatus
import com.example.feature.upload.presentation.state.UploadFileUiState
import com.example.feature.upload.presentation.state.UploadUiState
import com.example.feature.upload.presentation.mapper.toFileUploaderState
import kotlinx.collections.immutable.persistentListOf

@Preview(showBackground = true)
@Composable
private fun UploadScreenPreview() {
    MaterialTheme {
        val uiState = UploadUiState(
            files = persistentListOf(
                UploadFileUiState(
                    id = "1",
                    name = "documento_identidade.pdf",
                    sizeBytes = 1_500_000L,
                    status = UploadFileStatus.Uploaded,
                ),
                UploadFileUiState(
                    id = "2",
                    name = "comprovante_residencia.png",
                    sizeBytes = 2_100_000L,
                    status = UploadFileStatus.Uploaded,
                ),
            ),
        )
        val componentState = uiState.toFileUploaderState(title = "Upload de Arquivos")

        UploadContent(
            componentState = componentState,
            isSubmitEnabled = uiState.isSubmitEnabled,
            onIntent = {},
            onComponentIntent = {},
            onBack = {},
        )
    }
}
