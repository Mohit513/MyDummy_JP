package com.example.baserepo.data.remote.model

import com.google.gson.annotations.SerializedName

data class SendResponse(
    @SerializedName("id")
    val id: Int,

    @SerializedName("userId")
    val userId: Int,

    @SerializedName("title")
    val title: String,

    @SerializedName("body")
    val body: String
)
