package com.codehong.app.cryptocurrency.domain.repository

import com.codehong.app.cryptocurrency.domain.model.CoinInfo
import com.codehong.library.network.CallStatus
import kotlinx.coroutines.flow.Flow

interface CoinRepository {

    fun getCoinList(): Flow<CallStatus<List<CoinInfo>?>>
}