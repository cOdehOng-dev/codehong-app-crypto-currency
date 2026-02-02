package com.codehong.app.cryptocurrency.di

import com.codehong.app.cryptocurrency.data.remote.CoinPaprikaApi
import com.codehong.library.network.ConvertType
import com.codehong.library.network.NetworkManager
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import kotlinx.serialization.json.Json
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object ApiModule {

    private val jsonConfig = Json {
        ignoreUnknownKeys = true
        coerceInputValues = true
        encodeDefaults = false
    }
    @Singleton
    @Provides
    fun provideCoinPaprikaApi(): CoinPaprikaApi {
        return NetworkManager.getApiService(
            baseUrl = "https://api.coinpaprika.com",
            convertType = ConvertType.KOTLIN_SERIALIZATION_JSON,
            json = jsonConfig
        )
    }

}