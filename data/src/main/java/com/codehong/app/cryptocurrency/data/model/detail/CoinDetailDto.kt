package com.codehong.app.cryptocurrency.data.model.detail


import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class CoinDetailDto(
    @SerialName("description")
    val description: String? = null,
    @SerialName("id")
    val id: String? = null,
    @SerialName("is_active")
    val isActive: Boolean = false,
    @SerialName("name")
    val name: String? = null,
    @SerialName("rank")
    val rank: Int = 0,
    @SerialName("symbol")
    val symbol: String? = null,
    @SerialName("tags")
    val tags: List<TagDto>? = null,
    @SerialName("team")
    val team: List<TeamDto>? = null,
)

@Serializable
data class TeamDto(
    @SerialName("id")
    val id: String? = null,
    @SerialName("name")
    val name: String? = null,
    @SerialName("position")
    val position: String? = null
)

@Serializable
data class TagDto(
    @SerialName("name")
    val name: String? = null
)