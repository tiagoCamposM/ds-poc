package com.example.designsystem.components.address.intent

/** UI intents emitted by the address component. */
sealed interface AddressFormIntent {
    data class UpdateCep(val cep: String) : AddressFormIntent
    data object ClearCep : AddressFormIntent
    data object ClickNotKnowCep : AddressFormIntent
    data object DismissWebView : AddressFormIntent

    data class UpdateStreet(val street: String) : AddressFormIntent
    data object ClearStreet : AddressFormIntent

    data class UpdateNeighborhood(val neighborhood: String) : AddressFormIntent
    data object ClearNeighborhood : AddressFormIntent

    data class UpdateNumber(val number: String) : AddressFormIntent
    data object ClearNumber : AddressFormIntent
    data class ToggleWithoutNumber(val withoutNumber: Boolean) : AddressFormIntent

    data class UpdateComplement(val complement: String) : AddressFormIntent
    data object ClearComplement : AddressFormIntent
}
