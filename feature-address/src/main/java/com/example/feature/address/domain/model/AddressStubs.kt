package com.example.feature.address.domain.model

object AddressStubs {
    val Empty = AddressData(
        cep = "",
        street = "",
        neighborhood = "",
        number = "",
        complement = ""
    )

    val DefaultEditSample = AddressData(
        cep = "01001-000",
        street = "Praça da Sé",
        neighborhood = "Sé",
        number = "100",
        complement = "Bloco A"
    )

    val SaoPauloAvenidaPaulista = AddressData(
        cep = "04101-300",
        street = "Avenida Paulista",
        neighborhood = "Bela Vista",
        number = "1000",
        complement = "Conjunto 10"
    )

    val DefaultFallback = AddressData(
        cep = "00000-000",
        street = "Rua Principal do Bairro",
        neighborhood = "Centro",
        number = "10",
        complement = ""
    )
}
