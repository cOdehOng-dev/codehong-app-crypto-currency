package com.codehong.app.cryptocurrency.data.model.info


import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class CoinInfoItemDto(
    @SerialName("id")
    val id: String? = null,
    @SerialName("is_active")
    val isActive: Boolean = false,
    @SerialName("is_new")
    val isNew: Boolean = false,
    @SerialName("name")
    val name: String? = null,
    @SerialName("rank")
    val rank: Int = 0,
    @SerialName("symbol")
    val symbol: String? = null,
    @SerialName("type")
    val type: String? = null
)