package com.codehong.app.cryptocurrency.ui.list

import android.app.Application
import androidx.lifecycle.viewModelScope
import com.codehong.app.cryptocurrency.domain.usecase.CoinUseCase
import com.codehong.library.architecture.mvi.BaseViewModel
import com.codehong.library.network.debug.TimberUtil
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class CoinListViewModel @Inject constructor(
    application: Application,
    private val useCase: CoinUseCase
) : BaseViewModel<CoinListEvent, CoinListState, CoinListEffect>(application) {

    override fun createInitialState(): CoinListState = CoinListState()

    override fun handleEvents(event: CoinListEvent) {

    }

    fun callCoinListApi() {
        viewModelScope.launch {
            useCase.getCoinList().collect { result ->
                if (result.isNullOrEmpty()) {
                    setState {
                        copy(
                            isLoading = false,
                            isError = true
                        )
                    }
                    return@collect
                }
                setState {
                    copy(
                        coinList = result.also { TimberUtil.e("test here result = $it") },
                        isLoading = false,
                        isError = false
                    )
                }
            }
        }
    }
}