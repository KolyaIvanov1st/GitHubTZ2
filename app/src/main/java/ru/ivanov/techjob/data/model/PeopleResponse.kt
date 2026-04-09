package ru.ivanov.techjob.data.model

import kotlinx.serialization.Serializable
import kotlinx.serialization.SerialName

@Serializable
data class PeopleResponse(
    val count: Int,
    val next: String?,
    val previous: String?,
    val results: List<PersonResponse>
)