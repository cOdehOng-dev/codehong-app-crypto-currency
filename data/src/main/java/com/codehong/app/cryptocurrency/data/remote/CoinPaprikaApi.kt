package com.codehong.app.cryptocurrency.data.remote

import com.codehong.app.cryptocurrency.data.model.detail.CoinDetailDto
import com.codehong.app.cryptocurrency.data.model.info.CoinInfoItemDto
import retrofit2.http.GET
import retrofit2.http.Path

/**
 * Created by c0de_h0ng on 2022/01/16.
 */
interface CoinPaprikaApi {

    @GET("/v1/coins")
    suspend fun getCoinInfoList(): List<CoinInfoItemDto>

    @GET("/v1/coins/{coinId}")
    suspend fun getCoinById(@Path("coinId") coinId: String): CoinDetailDto
}