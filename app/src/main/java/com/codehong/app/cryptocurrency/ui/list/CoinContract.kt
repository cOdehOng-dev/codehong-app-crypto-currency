package com.codehong.app.cryptocurrency.ui.list

import com.codehong.app.cryptocurrency.domain.model.CoinInfo
import com.codehong.library.architecture.mvi.ViewEvent
import com.codehong.library.architecture.mvi.ViewSideEffect
import com.codehong.library.architecture.mvi.ViewState

data class CoinListState(
    val coinList: List<CoinInfo> = emptyList(),
    val isLoading: Boolean = false,
    val isError: Boolean = false
) : ViewState

sealed class CoinListEvent : ViewEvent {

}

sealed class CoinListEffect : ViewSideEffect {
    data class NavigateToDetail(val coinId: String) : CoinListEffect()
    data object ShowDatePicker : CoinListEffect()
}
