package ru.ivanov.techjob.domain.repository


import kotlinx.coroutines.flow.Flow
import ru.ivanov.techjob.data.model.Resource
import ru.ivanov.techjob.domain.model.Person

interface PeopleRepository {
    fun getAllPeople(): Flow<Resource<List<Person>>>
    suspend fun getPerson(id: String): Resource<Person>
}