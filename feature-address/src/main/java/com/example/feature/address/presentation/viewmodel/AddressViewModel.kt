package com.example.feature.address.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.core.extensions.updateState
import com.example.feature.address.business.AddressBusinessLogic
import com.example.feature.address.business.AddressValidationResult
import com.example.feature.address.business.CepErrorType
import com.example.feature.address.domain.model.AddressData
import com.example.feature.address.presentation.intent.AddressIntent
import com.example.feature.address.presentation.sideeffect.AddressSideEffect
import com.example.feature.address.presentation.state.AddressUiState
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch

class AddressViewModel(
    private val stringProvider: AddressStringProvider,
    private val businessLogic: AddressBusinessLogic = AddressBusinessLogic(),
    initialAddress: AddressData? = null
) : ViewModel() {

    private val _uiState = MutableStateFlow(
        if (initialAddress != null) {
            AddressUiState(
                cep = initialAddress.cep,
                street = initialAddress.street,
                neighborhood = initialAddress.neighborhood,
                number = initialAddress.number,
                complement = initialAddress.complement,
                isEditMode = true,
                isFormValid = true
            )
        } else {
            AddressUiState()
        }
    )
    val uiState: StateFlow<AddressUiState> = _uiState.asStateFlow()

    private val _sideEffect = Channel<AddressSideEffect>(Channel.BUFFERED)
    val sideEffect: Flow<AddressSideEffect> = _sideEffect.receiveAsFlow()

    fun onIntent(intent: AddressIntent) {
        when (intent) {
            is AddressIntent.UpdateCep -> handleUpdateCep(intent.cep)
            AddressIntent.ClearCep -> handleClearCep()
            AddressIntent.ClickNotKnowCep -> handleToggleWebView(true)
            AddressIntent.DismissWebView -> handleToggleWebView(false)
            is AddressIntent.UpdateStreet -> handleUpdateStreet(intent.street)
            AddressIntent.ClearStreet -> handleClearStreet()
            is AddressIntent.UpdateNeighborhood -> handleUpdateNeighborhood(intent.neighborhood)
            AddressIntent.ClearNeighborhood -> handleClearNeighborhood()
            is AddressIntent.UpdateNumber -> handleUpdateNumber(intent.number)
            AddressIntent.ClearNumber -> handleClearNumber()
            is AddressIntent.ToggleWithoutNumber -> handleToggleWithoutNumber(intent.withoutNumber)
            is AddressIntent.UpdateComplement -> handleUpdateComplement(intent.complement)
            AddressIntent.ClearComplement -> handleClearComplement()
            AddressIntent.SaveAddress -> handleSaveAddress()
        }
    }

    private fun handleUpdateCep(cepInput: String) {
        val cep = cepInput.take(9)
        _uiState.updateState { it.copy(cep = cep, cepError = null) }
        if (businessLogic.isCepValid(cep)) {
            fetchAddressByCep(cep)
        }
        validateForm()
    }

    private fun handleClearCep() {
        _uiState.updateState {
            it.copy(
                cep = "",
                cepError = stringProvider.getCepRequiredError(),
                street = "",
                neighborhood = ""
            )
        }
        validateForm()
    }

    private fun handleToggleWebView(show: Boolean) {
        _uiState.updateState { it.copy(showWebView = show) }
    }

    private fun handleUpdateStreet(street: String) {
        _uiState.updateState { it.copy(street = street, streetError = null) }
        validateForm()
    }

    private fun handleClearStreet() {
        _uiState.updateState {
            it.copy(
                street = "",
                streetError = stringProvider.getStreetRequiredError()
            )
        }
        validateForm()
    }

    private fun handleUpdateNeighborhood(neighborhood: String) {
        _uiState.updateState { it.copy(neighborhood = neighborhood, neighborhoodError = null) }
        validateForm()
    }

    private fun handleClearNeighborhood() {
        _uiState.updateState {
            it.copy(
                neighborhood = "",
                neighborhoodError = stringProvider.getNeighborhoodRequiredError()
            )
        }
        validateForm()
    }

    private fun handleUpdateNumber(number: String) {
        _uiState.updateState { it.copy(number = number, numberError = null) }
        validateForm()
    }

    private fun handleClearNumber() {
        _uiState.updateState {
            it.copy(
                number = "",
                numberError = stringProvider.getNumberRequiredError()
            )
        }
        validateForm()
    }

    private fun handleToggleWithoutNumber(withoutNumber: Boolean) {
        _uiState.updateState {
            it.copy(
                isWithoutNumber = withoutNumber,
                number = if (withoutNumber) "" else it.number,
                numberError = null
            )
        }
        validateForm()
    }

    private fun handleUpdateComplement(complement: String) {
        _uiState.updateState { it.copy(complement = complement) }
    }

    private fun handleClearComplement() {
        _uiState.updateState { it.copy(complement = "") }
    }

    private fun handleSaveAddress() {
        if (validateAndShowErrors()) {
            viewModelScope.launch {
                val currentState = _uiState.value
                businessLogic.saveAddress(
                    AddressData(
                        cep = currentState.cep,
                        street = currentState.street,
                        neighborhood = currentState.neighborhood,
                        number = if (currentState.isWithoutNumber) "S/N" else currentState.number,
                        complement = currentState.complement
                    )
                )
                _uiState.updateState { it.copy(savedSuccessfully = true) }
                _sideEffect.send(AddressSideEffect.NavigateBack)
            }
        }
    }

    private fun fetchAddressByCep(cep: String) {
        viewModelScope.launch {
            _uiState.updateState { it.copy(isLoadingCep = true, cepError = null) }
            val address = businessLogic.fetchAddress(cep)
            _uiState.updateState {
                if (address != null) {
                    it.copy(
                        isLoadingCep = false,
                        street = address.street,
                        neighborhood = address.neighborhood,
                        streetError = null,
                        neighborhoodError = null
                    )
                } else {
                    it.copy(
                        isLoadingCep = false,
                        cepError = stringProvider.getCepNotFoundError()
                    )
                }
            }
            validateForm()
        }
    }

    private fun validateForm() {
        val currentState = _uiState.value
        val isValid = businessLogic.isFormValid(
            cep = currentState.cep,
            street = currentState.street,
            neighborhood = currentState.neighborhood,
            number = currentState.number,
            isWithoutNumber = currentState.isWithoutNumber
        )
        _uiState.updateState { it.copy(isFormValid = isValid) }
    }

    private fun validateAndShowErrors(): Boolean {
        val currentState = _uiState.value
        val validationResult = businessLogic.validateSubmission(
            cep = currentState.cep,
            street = currentState.street,
            neighborhood = currentState.neighborhood,
            number = currentState.number,
            isWithoutNumber = currentState.isWithoutNumber
        )

        return when (validationResult) {
            is AddressValidationResult.Valid -> {
                _uiState.updateState {
                    it.copy(
                        cepError = null,
                        streetError = null,
                        neighborhoodError = null,
                        numberError = null
                    )
                }
                true
            }
            is AddressValidationResult.Invalid -> {
                val cepErr = when (validationResult.cepError) {
                    CepErrorType.REQUIRED -> stringProvider.getCepRequiredError()
                    CepErrorType.INVALID -> stringProvider.getCepInvalidError()
                    CepErrorType.NOT_FOUND -> stringProvider.getCepNotFoundError()
                    null -> null
                }
                val streetErr = if (validationResult.streetError) stringProvider.getStreetRequiredError() else null
                val neighborhoodErr = if (validationResult.neighborhoodError) stringProvider.getNeighborhoodRequiredError() else null
                val numErr = if (validationResult.numberError) stringProvider.getNumberRequiredError() else null

                _uiState.updateState {
                    it.copy(
                        cepError = cepErr,
                        streetError = streetErr,
                        neighborhoodError = neighborhoodErr,
                        numberError = numErr
                    )
                }
                false
            }
        }
    }
}
