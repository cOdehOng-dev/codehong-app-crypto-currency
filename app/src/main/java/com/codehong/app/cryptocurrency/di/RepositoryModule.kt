package com.codehong.app.cryptocurrency.di

import com.codehong.app.cryptocurrency.data.datasource.CoinRemoteDataSource
import com.codehong.app.cryptocurrency.data.repository.CoinRepositoryImpl
import com.codehong.app.cryptocurrency.domain.repository.CoinRepository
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
    fun provideCoinRepository(
        remote: CoinRemoteDataSource
    ): CoinRepository = CoinRepositoryImpl(remote)
}