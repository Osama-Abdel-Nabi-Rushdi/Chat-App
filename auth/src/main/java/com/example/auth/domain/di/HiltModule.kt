package com.example.auth.domain.di

import com.example.auth.data.repo.AuthRepoImpl
import com.example.auth.data.repo.data_source.RemoteDataSource
import com.example.auth.data.repo.data_source.RemoteDataSourceImpl
import com.example.auth.domain.AuthRepo
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
abstract class HiltModule {

    @Binds
    abstract fun bindRemoteDataSource(
        remoteDataSourceImpl: RemoteDataSourceImpl
    ): RemoteDataSource

    @Binds
    abstract fun bindAuthRepository(
        authRepoImpl: AuthRepoImpl
    ): AuthRepo
}

