package com.example.app.domain.di


import com.example.app.data.repository_impl.ChatRepositoryImp
import com.example.app.domain.ChatRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
abstract class HiltModule {

    @Binds
    abstract fun bindChatRepository(
        chatRepositoryImp: ChatRepositoryImp
    ): ChatRepository
}

