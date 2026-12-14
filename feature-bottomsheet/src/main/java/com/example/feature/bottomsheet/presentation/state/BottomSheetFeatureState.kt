package com.example.feature.bottomsheet.presentation.state

import androidx.compose.runtime.Immutable

@Immutable
data class BottomSheetFeatureState(
    val isBottomSheetVisible: Boolean = false,
    val title: String = "Atenção do Sistema",
    val description: String = "Este BottomSheet é gerenciado pelo módulo :feature-bottomsheet seguindo arquitetura MVI, com efeito de blur aplicado no fundo da tela quando ativado.",
    val buttonText: String = "Entendido",
) {
    val hasTitle: Boolean get() = title.isNotBlank()
}
