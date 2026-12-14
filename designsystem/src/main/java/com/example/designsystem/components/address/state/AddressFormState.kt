package com.example.designsystem.components.address.state

import androidx.compose.runtime.Immutable

/**
 * Immutable state contract for the stateless AddressFormComponent.
 * Designed for Design System usage, containing zero business logic or ViewModel references.
 */
@Immutable
data class AddressFormState(
    val title: String,
    val cep: String = "",
    val cepError: String? = null,
    val isLoadingCep: Boolean = false,
    val showWebView: Boolean = false,

    val street: String = "",
    val streetError: String? = null,

    val neighborhood: String = "",
    val neighborhoodError: String? = null,

    val number: String = "",
    val numberError: String? = null,
    val isWithoutNumber: Boolean = false,

    val complement: String = "",

    val isFormValid: Boolean = false,
    val savedSuccessfully: Boolean = false,
    val isEditMode: Boolean = false,

    val isPlaceholder: Boolean = true,
    val addressPreviewText: String = ""
) {
    val hasCepError: Boolean get() = cepError != null
    val hasStreetError: Boolean get() = streetError != null
    val hasNeighborhoodError: Boolean get() = neighborhoodError != null
    val hasNumberError: Boolean get() = numberError != null
    val shouldShowWebView: Boolean get() = showWebView
}
