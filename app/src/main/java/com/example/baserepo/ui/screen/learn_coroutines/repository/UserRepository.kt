package com.example.baserepo.ui.screen.learn_coroutines.repository

import kotlinx.coroutines.delay

class UserRepository {
    suspend fun fetchUser(): List<String>{
        delay(2000)
        return listOf("mohit","goutam","tejaswini")
    }
}