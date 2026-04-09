package ru.ivanov.techjob.data

import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface SwapiApi {
    @GET("people/")
    suspend fun getPeople(@Query("page") page: Int): PeopleResponse

    @GET("people/{id}/")
    suspend fun getPerson(@Path("id") id: String): PersonResponse

    @GET("films/{id}/")
    suspend fun getFilm(@Path("id") id: String): FilmResponse
}