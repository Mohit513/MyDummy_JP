package com.example.baserepo.data.repository

import com.example.baserepo.data.local.dao.UserDao
import com.example.baserepo.data.remote.api.ApiService
import com.example.baserepo.data.remote.model.UserResponse
import com.example.baserepo.util.Resource
import com.example.baserepo.util.toEntity
import com.example.baserepo.util.toResponse
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import javax.inject.Inject

class MainRepository @Inject constructor(
    private val apiService: ApiService,
    private val userDao: UserDao
) {


    fun getUsers(): Flow<Resource<List<UserResponse>>> = flow {
        emit(Resource.Loading())
        try {
            val response = apiService.getUsers()
            if (response.isSuccessful && response.body() != null) {
                val users = response.body()!!.users  // Extract users array from wrapper
                emit(Resource.Success(users))

                /**savin to db*/
                val entities = users.map { it.toEntity() }
                userDao.insertUsers(entities)
            } else {
                emit(Resource.Error(response.message() ?: "Unknown error occurred"))
            }
        } catch (e: Exception) {
            emit(Resource.Error(e.localizedMessage ?: "Network error occurred"))
        }
    }.flowOn(Dispatchers.IO)

    /**Access user from local DB**/
    /**add in diff with sucess + crash +fail response**/
    fun getUsersFromDb(): Flow<List<UserResponse>> = flow {
        val entities = userDao.getAllUsers()
        val responses = entities.map { it.toResponse() }
        emit(responses)
    }.flowOn(Dispatchers.IO)

    /**Delete**/
    suspend fun clearUsers() {
        userDao.deleteAllUsers()
    }
}
