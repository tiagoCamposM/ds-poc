package com.example.feature.error.presentation.state

import androidx.compose.runtime.Immutable

@Immutable
data class ErrorFeatureState(
    val title: String = "Erro de Conexão",
    val message: String = "Não foi possível estabelecer conexão com o servidor. Verifique sua rede e tente novamente.",
    val buttonText: String = "Tentar Novamente",
    val isNetworkError: Boolean = true,
)
