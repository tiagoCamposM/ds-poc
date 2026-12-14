package com.example.designsystem.components.fileuploader

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import kotlinx.collections.immutable.persistentListOf

@Preview(showBackground = true, name = "Empty State")
@Composable
private fun FileUploaderEmptyPreview() {
    MaterialTheme {
        FileUploader(
            state = FileUploaderState(
                title = "Documentos Pessoais",
                subtitle = "Formatos aceitos: PDF, PNG até 10MB",
                usedSizeText = "0 KB",
                maxSizeText = "4.0 MB",
                files = persistentListOf(),
            ),
            onIntent = {},
            modifier = Modifier.padding(16.dp),
        )
    }
}

@Preview(showBackground = true, name = "Populated State (Mixed)")
@Composable
private fun FileUploaderPopulatedPreview() {
    MaterialTheme {
        FileUploader(
            state = FileUploaderState(
                title = "Comprovantes de Renda",
                usedSizeText = "5.6 MB",
                maxSizeText = "10.0 MB",
                files = persistentListOf(
                    FileUploaderItemState(
                        id = "1",
                        fileName = "holerite_marco_2025.pdf",
                        status = FileUploaderItemStatus.Uploaded,
                    ),
                    FileUploaderItemState(
                        id = "2",
                        fileName = "extrato_bancario.pdf",
                        status = FileUploaderItemStatus.Uploading,
                        progress = 0.65f,
                    ),
                    FileUploaderItemState(
                        id = "3",
                        fileName = "declaracao_ir.pdf",
                        status = FileUploaderItemStatus.Failed,
                    ),
                    FileUploaderItemState(
                        id = "4",
                        fileName = "comprovante_residencia.png",
                        status = FileUploaderItemStatus.Pending,
                    ),
                ),
            ),
            onIntent = {},
            modifier = Modifier.padding(16.dp),
        )
    }
}

@Preview(showBackground = true, name = "Uploading State (Active Spinner)")
@Composable
private fun FileUploaderUploadingPreview() {
    MaterialTheme {
        FileUploader(
            state = FileUploaderState(
                title = "Envio de Documentos",
                usedSizeText = "3.2 MB",
                maxSizeText = "10.0 MB",
                files = persistentListOf(
                    FileUploaderItemState(
                        id = "1",
                        fileName = "contrato_social.pdf",
                        status = FileUploaderItemStatus.Uploading,
                        showSpinner = true,
                    ),
                ),
            ),
            onIntent = {},
            modifier = Modifier.padding(16.dp),
        )
    }
}

@Preview(showBackground = true, name = "Error State (Failed Upload)")
@Composable
private fun FileUploaderErrorPreview() {
    MaterialTheme {
        FileUploader(
            state = FileUploaderState(
                title = "Documentação",
                usedSizeText = "1.2 MB",
                maxSizeText = "5.0 MB",
                files = persistentListOf(
                    FileUploaderItemState(
                        id = "1",
                        fileName = "rg_frente.jpg",
                        status = FileUploaderItemStatus.Failed,
                        errorMessage = "Conexão instável",
                        showRetryButton = true,
                    ),
                ),
            ),
            onIntent = {},
            modifier = Modifier.padding(16.dp),
        )
    }
}

@Preview(showBackground = true, name = "Success State (All Uploaded)")
@Composable
private fun FileUploaderSuccessPreview() {
    MaterialTheme {
        FileUploader(
            state = FileUploaderState(
                title = "Arquivos Comprovados",
                usedSizeText = "4.5 MB",
                maxSizeText = "10.0 MB",
                files = persistentListOf(
                    FileUploaderItemState(
                        id = "1",
                        fileName = "comprovante_1.pdf",
                        status = FileUploaderItemStatus.Uploaded,
                    ),
                    FileUploaderItemState(
                        id = "2",
                        fileName = "comprovante_2.pdf",
                        status = FileUploaderItemStatus.Uploaded,
                    ),
                ),
            ),
            onIntent = {},
            modifier = Modifier.padding(16.dp),
        )
    }
}
