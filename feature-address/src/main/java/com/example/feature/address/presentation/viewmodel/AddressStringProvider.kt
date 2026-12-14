package com.example.feature.address.presentation.viewmodel

interface AddressStringProvider {
    fun getCepRequiredError(): String
    fun getCepInvalidError(): String
    fun getCepNotFoundError(): String
    fun getStreetRequiredError(): String
    fun getNeighborhoodRequiredError(): String
    fun getNumberRequiredError(): String
}
