package com.example.feature.address.business

import com.example.feature.address.data.FakeAddressRepository
import com.example.feature.address.domain.model.AddressData

sealed interface AddressValidationResult {
    data object Valid : AddressValidationResult
    data class Invalid(
        val cepError: CepErrorType?,
        val streetError: Boolean,
        val neighborhoodError: Boolean,
        val numberError: Boolean
    ) : AddressValidationResult
}

enum class CepErrorType {
    REQUIRED,
    INVALID,
    NOT_FOUND
}

/**
 * Business logic layer for Address feature, containing validation rules,
 * CEP fetching rules, and address persistence logic.
 */
class AddressBusinessLogic(
    private val repository: FakeAddressRepository = FakeAddressRepository()
) {

    suspend fun fetchAddress(cep: String): AddressData? {
        return repository.getAddressByCep(cep)
    }

    suspend fun saveAddress(address: AddressData): Boolean {
        return repository.saveAddress(address)
    }

    fun isCepValid(cep: String): Boolean {
        val cleanCep = cep.replace(Regex("[^0-9]"), "")
        return cleanCep.length == 8
    }

    fun isFormValid(
        cep: String,
        street: String,
        neighborhood: String,
        number: String,
        isWithoutNumber: Boolean
    ): Boolean {
        val isCepValid = isCepValid(cep)
        val isStreetValid = street.isNotBlank()
        val isNeighborhoodValid = neighborhood.isNotBlank()
        val isNumberValid = isWithoutNumber || number.isNotBlank()

        return isCepValid && isStreetValid && isNeighborhoodValid && isNumberValid
    }

    fun validateSubmission(
        cep: String,
        street: String,
        neighborhood: String,
        number: String,
        isWithoutNumber: Boolean
    ): AddressValidationResult {
        val cleanCep = cep.replace(Regex("[^0-9]"), "")
        val cepError = when {
            cleanCep.isEmpty() -> CepErrorType.REQUIRED
            cleanCep.length != 8 -> CepErrorType.INVALID
            else -> null
        }

        val streetError = street.isBlank()
        val neighborhoodError = neighborhood.isBlank()
        val numberError = !isWithoutNumber && number.isBlank()

        if (cepError == null && !streetError && !neighborhoodError && !numberError) {
            return AddressValidationResult.Valid
        }

        return AddressValidationResult.Invalid(
            cepError = cepError,
            streetError = streetError,
            neighborhoodError = neighborhoodError,
            numberError = numberError
        )
    }
}
