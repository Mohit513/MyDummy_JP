package com.example.baserepo.data.remote.api

import com.example.baserepo.data.remote.model.UsersWrapperResponse
import retrofit2.Response
import retrofit2.http.GET

interface ApiService {
    @GET(ApiNames.GET_USERS)
    suspend fun getUsers(): Response<UsersWrapperResponse>
}
