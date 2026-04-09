package ru.ivanov.techjob.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import ru.ivanov.techjob.data.local.dao.PeopleDao
import ru.ivanov.techjob.data.local.entity.PersonEntity

@Database(entities = [PersonEntity::class], version = 1, exportSchema = false)
@TypeConverters(Converters::class)
abstract class AppDatabase : RoomDatabase() {
    abstract fun peopleDao(): PeopleDao
}