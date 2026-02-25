package com.example.baserepo.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.baserepo.data.local.db.DbConstants

@Entity(tableName = DbConstants.Tables.USERS)
data class UserEntity(
    @PrimaryKey val id: Int,
    val name: String,
    val email: String
)

@Entity(tableName = "booking_req")
data class BookingReq(
    val id: Int = 0,
    val patientName: String,
    val purpose : String,
    val preferredDate : String,
    val isUrgent: Boolean,
    val createdAt: Long = System.currentTimeMillis()
)
