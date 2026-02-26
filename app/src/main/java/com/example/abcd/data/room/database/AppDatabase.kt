package com.example.abcd.data.room.database

import androidx.room.Database
import androidx.room.RoomDatabase


@Database(
    entities = [AnimeEntity::class],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase: RoomDatabase(){
    abstract fun animeDao(): AnimeDao
}
