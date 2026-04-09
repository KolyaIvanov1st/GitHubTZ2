package ru.ivanov.techjob.data.repository

import ru.ivanov.techjob.data.local.dao.PeopleDao
import ru.ivanov.techjob.data.local.entity.PersonEntity
import ru.ivanov.techjob.data.mapper.toDomain
import ru.ivanov.techjob.data.mapper.toEntity
import ru.ivanov.techjob.data.model.Resource
import ru.ivanov.techjob.domain.model.Person
import ru.ivanov.techjob.domain.repository.PeopleRepository
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.withContext
import ru.ivanov.techjob.data.SwapiApi
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class PeopleRepositoryImpl @Inject constructor(
    private val api: SwapiApi,
    private val dao: PeopleDao,
    @IoDispatcher private val ioDispatcher: CoroutineDispatcher
) : PeopleRepository {

    override fun getAllPeople(): Flow<Resource<List<Person>>> = flow {
        emit(Resource.Loading)

        try {
            // 1. Сначала показываем кеш
            val cached = dao.getAllPeople().first()
            if (cached.isNotEmpty()) {
                emit(Resource.Success(cached.map { it.toDomain() }))
            }

            // 2. Обновляем из сети
            withContext(ioDispatcher) {
                val response = api.getPeople(1)
                val entities = response.results.map { it.toEntity() }
                dao.insertPeople(entities)
                emit(Resource.Success(entities.map { it.toDomain() }))
            }
        } catch (e: Exception) {
            // 3. При ошибке показываем кеш или ошибку
            val cached = dao.getAllPeople().first()
            if (cached.isNotEmpty()) {
                emit(Resource.Success(cached.map { it.toDomain() }))
            } else {
                emit(Resource.Error(e.message ?: "Network error"))
            }
        }
    }.flowOn(ioDispatcher)

    override suspend fun getPerson(id: String): Resource<Person> {
        return try {
            val cached = dao.getPerson(id)
            if (cached != null && cached.isFresh()) {
                return Resource.Success(cached.toDomain())
            }

            val response = api.getPerson(id)
            val entity = response.toEntity()
            dao.insertPerson(entity)

            Resource.Success(entity.toDomain())
        } catch (e: Exception) {
            val cached = dao.getPerson(id)
            if (cached != null) {
                Resource.Success(cached.toDomain())
            } else {
                Resource.Error(e.message ?: "Error loading person")
            }
        }
    }
}

private fun PersonEntity.isFresh(): Boolean =
    System.currentTimeMillis() - cachedAt < 24 * 60 * 60 * 1000