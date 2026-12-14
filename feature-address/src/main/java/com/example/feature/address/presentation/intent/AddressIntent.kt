package com.example.feature.address.presentation.intent

sealed interface AddressIntent {
    data class UpdateCep(val cep: String) : AddressIntent
    data object ClearCep : AddressIntent
    data object ClickNotKnowCep : AddressIntent
    data object DismissWebView : AddressIntent

    data class UpdateStreet(val street: String) : AddressIntent
    data object ClearStreet : AddressIntent

    data class UpdateNeighborhood(val neighborhood: String) : AddressIntent
    data object ClearNeighborhood : AddressIntent

    data class UpdateNumber(val number: String) : AddressIntent
    data object ClearNumber : AddressIntent
    data class ToggleWithoutNumber(val withoutNumber: Boolean) : AddressIntent

    data class UpdateComplement(val complement: String) : AddressIntent
    data object ClearComplement : AddressIntent

    data object SaveAddress : AddressIntent
}
