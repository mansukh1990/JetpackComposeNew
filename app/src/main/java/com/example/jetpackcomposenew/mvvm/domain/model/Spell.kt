package com.example.jetpackcomposenew.mvvm.domain.model


import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class Spell(
    @SerialName("description")
    val description: String? = "",
    @SerialName("id")
    val id: String? = "",
    @SerialName("image")
    val image: Image? = Image(),
    @SerialName("name")
    val name: String? = ""
)