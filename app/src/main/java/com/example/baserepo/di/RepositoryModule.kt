package com.example.baserepo.di

import com.example.baserepo.data.local.dao.UserDao
import com.example.baserepo.data.remote.api.ApiService
import com.example.baserepo.data.repository.MainRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object RepositoryModule {

    @Provides
    @Singleton
    fun provideMainRepository(
        apiService: ApiService,
        userDao: UserDao
    ): MainRepository {
        return MainRepository(apiService, userDao)
    }
}
