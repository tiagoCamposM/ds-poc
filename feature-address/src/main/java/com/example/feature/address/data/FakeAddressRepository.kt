package com.example.feature.address.data

import com.example.feature.address.domain.model.AddressData
import com.example.feature.address.domain.model.AddressStubs
import kotlinx.coroutines.delay
import kotlin.time.Duration.Companion.milliseconds

private const val CEP_LENGTH = 8
private const val CEP_FETCH_DELAY_MS = 1200L
private const val SAVE_ADDRESS_DELAY_MS = 800L
private const val CEP_PREFIX_SE = "01"
private const val CEP_PREFIX_PAULISTA = "04"

class FakeAddressRepository {

    suspend fun getAddressByCep(cep: String): AddressData? {
        delay(CEP_FETCH_DELAY_MS.milliseconds)
        val cleanCep = cep.replace(Regex("[^0-9]"), "")
        if (cleanCep.length < CEP_LENGTH) return null

        return when {
            cleanCep.startsWith(CEP_PREFIX_SE) -> AddressStubs.DefaultEditSample.copy(cep = cep, number = "", complement = "")
            cleanCep.startsWith(CEP_PREFIX_PAULISTA) -> AddressStubs.SaoPauloAvenidaPaulista.copy(cep = cep)
            else -> AddressStubs.DefaultFallback.copy(cep = cep)
        }
    }

    suspend fun saveAddress(address: AddressData): Boolean {
        delay(SAVE_ADDRESS_DELAY_MS.milliseconds)
        return true
    }
}
