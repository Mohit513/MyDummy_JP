package com.example.baserepo.util

import com.example.baserepo.data.local.entity.UserEntity
import com.example.baserepo.data.remote.model.UserResponse


fun UserResponse.toEntity(): UserEntity {
    return UserEntity(
        id = this.id,
        name = this.name,
        email = this.email
    )
}

fun UserEntity.toResponse(): UserResponse {
    return UserResponse(
        id = this.id,
        name = this.name,
        email = this.email
    )
}
