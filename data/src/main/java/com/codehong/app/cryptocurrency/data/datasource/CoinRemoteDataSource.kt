package com.codehong.app.cryptocurrency.data.datasource

import com.codehong.app.cryptocurrency.data.model.info.CoinInfoItemDto
import com.codehong.app.cryptocurrency.data.remote.CoinPaprikaApi
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import javax.inject.Inject

class CoinRemoteDataSource @Inject constructor(
    private val api: CoinPaprikaApi
) {

    fun getCoinInfoList(): Flow<List<CoinInfoItemDto>> = flow {
        emit(api.getCoinInfoList())
    }.flowOn(Dispatchers.IO)
}