package com.example.jetpackcomposenew.mvvm.domain.model


import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class ChampionModel(
    @SerialName("id")
    val id: String? = "",
    @SerialName("image")
    val image: Image? = Image(),
    @SerialName("key")
    val key: String? = "",
    @SerialName("lore")
    val lore: String? = "",
    @SerialName("name")
    val name: String? = "",
    @SerialName("passive")
    val passive: Passive? = Passive(),
    @SerialName("spells")
    val spells: List<Spell> = emptyList(),
    @SerialName("tags")
    val tags: List<String>? = emptyList(),
    @SerialName("title")
    val title: String? = ""
)