package com.example.designsystem.components.address

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.designsystem.components.address.dialog.AddressWebViewDialog
import com.example.designsystem.components.address.fields.CepField
import com.example.designsystem.components.address.fields.ComplementField
import com.example.designsystem.components.address.fields.NeighborhoodField
import com.example.designsystem.components.address.fields.NumberField
import com.example.designsystem.components.address.fields.StreetField
import com.example.designsystem.components.address.intent.AddressFormIntent
import com.example.designsystem.components.address.preview.AddressPreviewCard
import com.example.designsystem.components.address.shimmer.AddressShimmerPlaceholder
import com.example.designsystem.components.address.state.AddressFormState
import com.example.designsystem.core.components.DsText

private const val FORM_SPACING_DP = 16

/**
 * Stateless Design System component for creating and editing an Address (form fields & preview only).
 * Back button and Save button are rendered by the consumer screen.
 */
@Composable
fun AddressFormComponent(
    state: AddressFormState,
    onIntent: (AddressFormIntent) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(FORM_SPACING_DP.dp)
    ) {
        DsText(
            text = state.title,
            style = MaterialTheme.typography.titleMedium,
        )

        // CEP Field & Not Know CEP link
        CepField(
            cep = state.cep,
            errorMessage = state.cepError,
            hasError = state.hasCepError,
            onCepChanged = { onIntent(AddressFormIntent.UpdateCep(it)) },
            onClearCep = { onIntent(AddressFormIntent.ClearCep) },
            onClickNotKnowCep = { onIntent(AddressFormIntent.ClickNotKnowCep) }
        )

        // Loading / Shimmer or Form Fields
        if (state.isLoadingCep) {
            AddressShimmerPlaceholder()
        } else {
            StreetField(
                street = state.street,
                errorMessage = state.streetError,
                hasError = state.hasStreetError,
                onStreetChanged = { onIntent(AddressFormIntent.UpdateStreet(it)) },
                onClearStreet = { onIntent(AddressFormIntent.ClearStreet) }
            )

            NeighborhoodField(
                neighborhood = state.neighborhood,
                errorMessage = state.neighborhoodError,
                hasError = state.hasNeighborhoodError,
                onNeighborhoodChanged = { onIntent(AddressFormIntent.UpdateNeighborhood(it)) },
                onClearNeighborhood = { onIntent(AddressFormIntent.ClearNeighborhood) }
            )

            NumberField(
                number = state.number,
                errorMessage = state.numberError,
                hasError = state.hasNumberError,
                isWithoutNumber = state.isWithoutNumber,
                onNumberChanged = { onIntent(AddressFormIntent.UpdateNumber(it)) },
                onClearNumber = { onIntent(AddressFormIntent.ClearNumber) },
                onToggleWithoutNumber = { onIntent(AddressFormIntent.ToggleWithoutNumber(it)) }
            )

            ComplementField(
                complement = state.complement,
                onComplementChanged = { onIntent(AddressFormIntent.UpdateComplement(it)) },
                onClearComplement = { onIntent(AddressFormIntent.ClearComplement) }
            )

            AddressPreviewCard(
                addressPreviewText = state.addressPreviewText
            )
        }
    }

    // WebView Dialog for "Não sei meu CEP"
    if (state.shouldShowWebView) {
        AddressWebViewDialog(
            onDismiss = { onIntent(AddressFormIntent.DismissWebView) }
        )
    }
}
