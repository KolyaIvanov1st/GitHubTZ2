package ru.ivanov.techjob.di

import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import ru.ivanov.techjob.data.repository.PeopleRepositoryImpl
import ru.ivanov.techjob.domain.repository.PeopleRepository
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    @Singleton
    abstract fun bindPeopleRepository(
        impl: PeopleRepositoryImpl
    ): PeopleRepository
}