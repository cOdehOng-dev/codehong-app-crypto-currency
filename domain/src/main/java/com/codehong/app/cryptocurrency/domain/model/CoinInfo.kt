package com.codehong.app.cryptocurrency.domain.model


data class CoinInfo(
    val id: String? = null,
    val isActive: Boolean = false,
    val name: String? = null,
    val rank: Int = 0,
    val symbol: String? = null
)
