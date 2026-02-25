package com.example.baserepo.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.baserepo.data.local.db.DbConstants
import com.example.baserepo.data.local.entity.UserEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface UserDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertUsers(users: List<UserEntity>)

    @Query(DbConstants.Users.Sql.SELECT_ALL_USERS)
    fun observeAllUsers(): Flow<List<UserEntity>>

    @Query(DbConstants.Users.Sql.SELECT_ALL_USERS)
    suspend fun getAllUsers(): List<UserEntity>

    @Query(DbConstants.Users.Sql.DELETE_ALL_USERS)
    suspend fun deleteAllUsers()
}

