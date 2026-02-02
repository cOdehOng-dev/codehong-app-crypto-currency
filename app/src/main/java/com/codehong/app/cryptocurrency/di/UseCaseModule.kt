package com.codehong.app.cryptocurrency.di

import com.codehong.app.cryptocurrency.domain.repository.CoinRepository
import com.codehong.app.cryptocurrency.domain.usecase.CoinUseCase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object UseCaseModule {

    @Provides
    @Singleton
    fun provideCoinUseCase(
        repository: CoinRepository
    ) = CoinUseCase(repository)
}