package com.codehong.app.cryptocurrency.di

import com.codehong.app.cryptocurrency.data.datasource.CoinRemoteDataSource
import com.codehong.app.cryptocurrency.data.remote.CoinPaprikaApi
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DataSourceModule {

    @Provides
    @Singleton
    fun provideCoinRemoteDataSource(
        api: CoinPaprikaApi
    ) = CoinRemoteDataSource(api)
}