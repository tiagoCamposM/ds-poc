package com.example.designsystem.components.error.previews

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.example.designsystem.components.error.state.ErrorScreenState
import com.example.designsystem.components.error.ui.ErrorScreenComponent

@Preview(showBackground = true, name = "Generic Error State")
@Composable
private fun ErrorScreenGenericPreview() {
    MaterialTheme {
        ErrorScreenComponent(
            state = ErrorScreenState(
                title = "Ops! Algo deu errado",
                message = "Não foi possível carregar os dados no momento. Por favor, tente novamente.",
                buttonText = "Tentar novamente",
            ),
            onRetryClick = {},
        )
    }
}

@Preview(showBackground = true, name = "Network Error State")
@Composable
private fun ErrorScreenNetworkPreview() {
    MaterialTheme {
        ErrorScreenComponent(
            state = ErrorScreenState(
                title = "Sem conexão com a internet",
                message = "Verifique sua rede Wi-Fi ou dados móveis e tente novamente.",
                buttonText = "Reconectar",
                isNetworkError = true,
            ),
            onRetryClick = {},
        )
    }
}
