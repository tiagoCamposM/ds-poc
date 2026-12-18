package com.example.feature.address.presentation.mapper

import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import com.example.designsystem.components.address.intent.AddressFormIntent
import com.example.designsystem.components.address.state.AddressFormState
import com.example.designsystem.components.R as DesignSystemR
import com.example.feature.address.R
import com.example.feature.address.presentation.intent.AddressIntent
import com.example.feature.address.presentation.state.AddressUiState

@Composable
fun AddressUiState.toAddressFormState(): AddressFormState {
    val titleAdd = stringResource(R.string.address_title_add)
    val titleEdit = stringResource(R.string.address_title_edit)
    val placeholderEmpty = stringResource(DesignSystemR.string.ds_address_preview_empty)

    val dynamicTitle = if (isEditMode) titleEdit else titleAdd

    val isPlaceholder = cep.isBlank() && street.isBlank() && neighborhood.isBlank() && number.isBlank()
    val addressPreviewText = if (isPlaceholder) {
        placeholderEmpty
    } else {
        val numStr = if (isWithoutNumber) "S/N" else (number.ifBlank { "N/D" })
        val compStr = if (complement.isNotBlank()) ", $complement" else ""
        "$street, $numStr$compStr - $neighborhood - CEP: $cep"
    }

    return AddressFormState(
        title = dynamicTitle,
        cep = cep,
        cepError = cepError,
        isLoadingCep = isLoadingCep,
        showWebView = showWebView,
        street = street,
        streetError = streetError,
        neighborhood = neighborhood,
        neighborhoodError = neighborhoodError,
        number = number,
        numberError = numberError,
        isWithoutNumber = isWithoutNumber,
        complement = complement,
        isFormValid = isFormValid,
        savedSuccessfully = savedSuccessfully,
        isEditMode = isEditMode,
        isPlaceholder = isPlaceholder,
        addressPreviewText = addressPreviewText
    )
}

fun AddressFormIntent.toAddressIntent(): AddressIntent = when (this) {
    is AddressFormIntent.UpdateCep -> AddressIntent.UpdateCep(cep)
    AddressFormIntent.ClearCep -> AddressIntent.ClearCep
    AddressFormIntent.ClickNotKnowCep -> AddressIntent.ClickNotKnowCep
    AddressFormIntent.DismissWebView -> AddressIntent.DismissWebView
    is AddressFormIntent.UpdateStreet -> AddressIntent.UpdateStreet(street)
    AddressFormIntent.ClearStreet -> AddressIntent.ClearStreet
    is AddressFormIntent.UpdateNeighborhood -> AddressIntent.UpdateNeighborhood(neighborhood)
    AddressFormIntent.ClearNeighborhood -> AddressIntent.ClearNeighborhood
    is AddressFormIntent.UpdateNumber -> AddressIntent.UpdateNumber(number)
    AddressFormIntent.ClearNumber -> AddressIntent.ClearNumber
    is AddressFormIntent.ToggleWithoutNumber -> AddressIntent.ToggleWithoutNumber(withoutNumber)
    is AddressFormIntent.UpdateComplement -> AddressIntent.UpdateComplement(complement)
    AddressFormIntent.ClearComplement -> AddressIntent.ClearComplement
}
