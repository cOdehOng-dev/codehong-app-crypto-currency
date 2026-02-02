package com.codehong.app.cryptocurrency.domain.usecase

import com.codehong.app.cryptocurrency.domain.model.CoinInfo
import com.codehong.app.cryptocurrency.domain.repository.CoinRepository
import com.codehong.library.network.CallStatus
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

sealed class CoinListResult {
    data object Loading : CoinListResult()
    data class Success(val coins: List<CoinInfo>) : CoinListResult()
    data class Error(val message: String?) : CoinListResult()
}

class CoinUseCase @Inject constructor(
    private val repository: CoinRepository
) {
    fun getCoinList(): Flow<List<CoinInfo>?> = flow {
        repository.getCoinList().collect { status ->
            when (status) {
                is CallStatus.Loading -> {}
                is CallStatus.Success -> emit(status.responseData)
                else -> emit(null)
            }
        }
    }
}