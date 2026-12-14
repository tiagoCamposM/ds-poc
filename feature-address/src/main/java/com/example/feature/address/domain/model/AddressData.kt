package com.example.feature.address.domain.model

data class AddressData(
    val cep: String,
    val street: String,
    val neighborhood: String,
    val number: String = "",
    val complement: String = ""
)
