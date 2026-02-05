package com.example.baserepo.data.repository

import com.example.baserepo.data.local.dao.UserDao
import com.example.baserepo.data.remote.api.ApiService
import com.example.baserepo.data.remote.model.UserResponse
import com.example.baserepo.util.ApiResult
import com.example.baserepo.util.NetworkUtils
import com.example.baserepo.util.toEntity
import com.example.baserepo.util.toResponse
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.flow.map
import okhttp3.ResponseBody
import org.json.JSONObject
import retrofit2.Response
import java.io.IOException
import javax.inject.Inject

class MainRepository @Inject constructor(
    private val apiService: ApiService,
    private val userDao: UserDao,
    private val networkUtils: NetworkUtils
) {

    fun observeUsers(): Flow<List<UserResponse>> {
        return userDao.observeAllUsers()
            .map { entities -> entities.map { it.toResponse() } }
            .flowOn(Dispatchers.IO)
    }

    fun refreshUsers(): Flow<ApiResult<Unit>> = flow {
        emit(ApiResult.Loading)

        if (!networkUtils.isNetworkAvailable()) {
            emit(ApiResult.NoInternet)
            return@flow
        }

        val response = apiService.getUsers()

        if (response.isSuccessful && response.body() != null) {
            val users = response.body()!!.users
            userDao.insertUsers(users.map { it.toEntity() })
            emit(ApiResult.Success(Unit))
        } else {
            emit(ApiResult.HttpError(response.code(), extractErrorMessage(response.code(), response.errorBody())))
        }
    }.catch { e ->
        when (e) {
            is IOException -> emit(ApiResult.NoInternet)
            else -> emit(ApiResult.Failure(e))
        }
    }.flowOn(Dispatchers.IO)

    private fun extractErrorMessage(code: Int, errorBody: ResponseBody?): String {
        val raw = try { errorBody?.string() } catch (_: Exception) { null }
        return try {
            val json = JSONObject(raw ?: "")
            json.optString("message", "HTTP $code Error")
        } catch (_: Exception) {
            "HTTP $code Error"
        }
    }
}
