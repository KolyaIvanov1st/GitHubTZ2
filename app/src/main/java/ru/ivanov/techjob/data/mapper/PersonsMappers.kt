package ru.ivanov.techjob.data.mapper

import ru.ivanov.techjob.data.local.entity.PersonEntity
import ru.ivanov.techjob.data.model.PersonResponse
import ru.ivanov.techjob.domain.model.Person

fun PersonResponse.toEntity() = PersonEntity(
    id = id,
    name = name,
    height = height,
    mass = mass,
    hair_color = hair_color,
    skin_color = skin_color,
    eye_color = eye_color,
    birth_year = birth_year,
    gender = gender,
    homeworld = homeworld,
    films = films,
    species = species,
    vehicles = vehicles,
    starships = starships,
    created = created,
    edited = edited
)

fun PersonEntity.toDomain() = Person(
    id = id,
    name = name,
    height = height,
    mass = mass,
    hair_color = hair_color,
    skin_color = skin_color,
    eye_color = eye_color,
    birth_year = birth_year,
    gender = gender,
    homeworld = homeworld,
    films = films,
    species = species,
    vehicles = vehicles,
    starships = starships
)

fun PersonResponse.toDomain() = Person(
    id = id,
    name = name,
    height = height,
    mass = mass,
    hair_color = hair_color,
    skin_color = skin_color,
    eye_color = eye_color,
    birth_year = birth_year,
    gender = gender,
    homeworld = homeworld,
    films = films,
    species = species,
    vehicles = vehicles,
    starships = starships
)