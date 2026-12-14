package com.example.designsystem.components.address

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.designsystem.components.address.state.AddressFormState

@Preview(showBackground = true, name = "Empty State")
@Composable
private fun AddressEmptyPreview() {
    MaterialTheme {
        AddressFormComponent(
            state = AddressFormState(
                title = "Cadastrar Endereço",
                addressPreviewText = "Preencha os campos acima para ver o resumo do endereço."
            ),
            onIntent = {},
            modifier = Modifier.padding(16.dp)
        )
    }
}

@Preview(showBackground = true, name = "Populated State")
@Composable
private fun AddressPopulatedPreview() {
    MaterialTheme {
        AddressFormComponent(
            state = AddressFormState(
                title = "Editar Endereço",
                cep = "01001-000",
                street = "Praça da Sé",
                neighborhood = "Sé",
                number = "100",
                complement = "Lado Ímpar",
                isFormValid = true,
                addressPreviewText = "Praça da Sé, 100, Lado Ímpar - Sé - CEP: 01001-000"
            ),
            onIntent = {},
            modifier = Modifier.padding(16.dp)
        )
    }
}

@Preview(showBackground = true, name = "Loading CEP State")
@Composable
private fun AddressLoadingPreview() {
    MaterialTheme {
        AddressFormComponent(
            state = AddressFormState(
                title = "Cadastrar Endereço",
                cep = "01001-000",
                isLoadingCep = true,
                addressPreviewText = ""
            ),
            onIntent = {},
            modifier = Modifier.padding(16.dp)
        )
    }
}

@Preview(showBackground = true, name = "Error State")
@Composable
private fun AddressErrorPreview() {
    MaterialTheme {
        AddressFormComponent(
            state = AddressFormState(
                title = "Cadastrar Endereço",
                cep = "00000-000",
                cepError = "CEP inválido ou não encontrado",
                addressPreviewText = ""
            ),
            onIntent = {},
            modifier = Modifier.padding(16.dp)
        )
    }
}
