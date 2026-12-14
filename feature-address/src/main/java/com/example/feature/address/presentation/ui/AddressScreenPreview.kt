package com.example.feature.address.presentation.ui

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.example.designsystem.components.address.state.AddressFormState

@Preview(showBackground = true)
@Composable
private fun AddressScreenPreview() {
    MaterialTheme {
        AddressContent(
            formState = AddressFormState(
                title = "Cadastrar Endereço",
                cep = "01001-000",
                street = "Praça da Sé",
                neighborhood = "Sé",
                number = "100",
                isFormValid = true
            ),
            onIntent = {}
        )
    }
}
