package ru.ivanov.techjob.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class FilmResponse(
    val title: String,
    @SerialName("episode_id") val episode_id: Int,
    @SerialName("opening_crawl") val opening_crawl: String,
    val director: String,
    val url: String
) {
    val id: String get() = url.extractId()
}