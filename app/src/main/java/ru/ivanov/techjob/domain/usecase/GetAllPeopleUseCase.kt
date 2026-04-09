package ru.ivanov.techjob.domain.usecase

import kotlinx.coroutines.flow.Flow
import ru.ivanov.techjob.data.model.Resource
import ru.ivanov.techjob.domain.model.Person
import ru.ivanov.techjob.domain.repository.PeopleRepository
import javax.inject.Inject

class GetAllPeopleUseCase @Inject constructor(
    private val repository: PeopleRepository
) {
    operator fun invoke(): Flow<Resource<List<Person>>> = repository.getAllPeople()
}