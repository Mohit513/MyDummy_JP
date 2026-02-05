package com.example.baserepo.data.local.database

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.example.baserepo.data.local.dao.UserDao
import com.example.baserepo.data.local.entity.UserEntity

@Database(
    entities = [
        UserEntity::class,
    ],
    version = AppDatabase.DB_VERSION,
    exportSchema = true
)
@TypeConverters(Converters::class)
abstract class AppDatabase : RoomDatabase() {

    abstract fun userDao(): UserDao
    companion object {
        const val DB_VERSION = 1
    }
}
