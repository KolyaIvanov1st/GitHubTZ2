package ru.ivanov.techjob.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class PersonResponse(
    val name: String,
    val height: String,
    val mass: String,
    @SerialName("hair_color") val hair_color: String,
    @SerialName("skin_color") val skin_color: String,
    @SerialName("eye_color") val eye_color: String,
    @SerialName("birth_year") val birth_year: String,
    val gender: String,
    val homeworld: String,
    val films: List<String>,
    val species: List<String>,
    val vehicles: List<String>,
    val starships: List<String>,
    val created: String,
    val edited: String,
    val url: String
) {
    val id: String get() = url.extractId()
}

fun String.extractId(): String =
    split("/").filter { it.isNotEmpty() }.lastOrNull() ?: ""