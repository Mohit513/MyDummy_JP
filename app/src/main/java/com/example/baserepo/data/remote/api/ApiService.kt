package com.example.baserepo.data.remote.api

import com.example.baserepo.data.remote.model.UserResponse
import com.example.baserepo.data.remote.model.UsersWrapperResponse
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface ApiService {

    @GET(ApiNames.GET_USERS)
    suspend fun getUsers(): Response<UsersWrapperResponse>

}
