package com.example.fileuploader.factory

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.feature.address.domain.model.AddressData
import com.example.feature.address.presentation.viewmodel.AddressStringProvider
import com.example.feature.address.presentation.viewmodel.AddressViewModel

class AddressDemoViewModelFactory(
    private val appContext: Context,
    private val initialAddress: AddressData? = null
) : ViewModelProvider.Factory, AddressStringProvider {

    override fun getCepRequiredError(): String = appContext.getString(com.example.feature.address.R.string.address_error_cep_required)
    override fun getCepInvalidError(): String = appContext.getString(com.example.feature.address.R.string.address_error_cep_invalid)
    override fun getCepNotFoundError(): String = appContext.getString(com.example.feature.address.R.string.address_error_cep_not_found)
    override fun getStreetRequiredError(): String = appContext.getString(com.example.feature.address.R.string.address_error_rua_required)
    override fun getNeighborhoodRequiredError(): String = appContext.getString(com.example.feature.address.R.string.address_error_bairro_required)
    override fun getNumberRequiredError(): String = appContext.getString(com.example.feature.address.R.string.address_error_numero_required)

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (!modelClass.isAssignableFrom(AddressViewModel::class.java)) {
            error("Unknown ViewModel class: ${modelClass.name}")
        }
        @Suppress("UNCHECKED_CAST")
        return AddressViewModel(
            stringProvider = this,
            initialAddress = initialAddress
        ) as T
    }
}
