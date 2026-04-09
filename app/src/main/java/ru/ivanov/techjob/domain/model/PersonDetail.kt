package ru.ivanov.techjob.domain.model

data class PersonDetail(
    val person: Person,
    val films: List<Film> = emptyList()
)