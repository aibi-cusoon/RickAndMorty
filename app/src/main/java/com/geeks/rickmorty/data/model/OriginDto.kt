package com.geeks.rickmorty.data.model


import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class OriginDto(
    @SerialName("name")
    val name: String?,
    @SerialName("url")
    val url: String?
)