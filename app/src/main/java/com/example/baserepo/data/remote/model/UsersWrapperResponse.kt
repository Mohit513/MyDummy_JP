package com.example.baserepo.data.remote.model

import com.google.gson.annotations.SerializedName

data class UsersWrapperResponse(
    @SerializedName("users")
    val users: List<UserResponse>
)
