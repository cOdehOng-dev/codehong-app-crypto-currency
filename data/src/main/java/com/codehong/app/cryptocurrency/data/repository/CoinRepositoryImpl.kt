package com.codehong.app.cryptocurrency.data.repository

import com.codehong.app.cryptocurrency.data.datasource.CoinRemoteDataSource
import com.codehong.app.cryptocurrency.data.mapper.asDomain
import com.codehong.app.cryptocurrency.domain.model.CoinInfo
import com.codehong.app.cryptocurrency.domain.repository.CoinRepository
import com.codehong.library.network.CallStatus
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.onStart
import javax.inject.Inject

class CoinRepositoryImpl @Inject constructor(
    private val remote: CoinRemoteDataSource
) : CoinRepository {

    override fun getCoinList(): Flow<CallStatus<List<CoinInfo>?>> = flow {
        remote.getCoinInfoList()
            .onStart {
                emit(CallStatus.Loading)
            }.catch { e ->
                emit(CallStatus.Error(e))
            }.collect {
                val result = it.map { dto -> dto.asDomain() }.take(100)
                emit(CallStatus.Success(result))
            }
    }.catch { e ->
        emit(CallStatus.Error(e))
    }
}