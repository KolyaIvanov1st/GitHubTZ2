package ru.ivanov.techjob.domain.usecase

import ru.ivanov.techjob.data.model.Resource
import ru.ivanov.techjob.domain.model.PersonDetail
import ru.ivanov.techjob.domain.repository.PeopleRepository
import javax.inject.Inject

class GetPersonDetailUseCase @Inject constructor(
    private val repository: PeopleRepository
) {
    suspend operator fun invoke(personId: String): Resource<PersonDetail> {
        return when (val personResource = repository.getPerson(personId)) {
            is Resource.Success -> {
                // Films loading can be added here if needed
                Resource.Success(PersonDetail(personResource.data))
            }
            is Resource.Error -> Resource.Error(personResource.message)
            is Resource.Loading -> Resource.Loading
        }
    }
}