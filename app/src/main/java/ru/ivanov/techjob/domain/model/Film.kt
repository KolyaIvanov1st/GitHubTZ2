package ru.ivanov.techjob.domain.model

data class Film(
    val id: String,
    val title: String,
    val episodeId: Int,
    val openingCrawl: String,
    val director: String
)