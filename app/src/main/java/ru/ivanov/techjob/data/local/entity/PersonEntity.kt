package ru.ivanov.techjob.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.TypeConverters
import ru.ivanov.techjob.data.local.Converters

@Entity(tableName = "people")
@TypeConverters(Converters::class)  // ✅ Для List<String>
data class PersonEntity(
    @PrimaryKey val id: String,  // ✅ Обязательно @PrimaryKey
    val name: String,
    val height: String,
    val mass: String,
    val hair_color: String,
    val eye_color: String,
    val birth_year: String,
    val gender: String,
    val homeworld: String,
    val films: List<String>,  // ✅ TypeConverters обработает
    val cachedAt: Long = System.currentTimeMillis()
)