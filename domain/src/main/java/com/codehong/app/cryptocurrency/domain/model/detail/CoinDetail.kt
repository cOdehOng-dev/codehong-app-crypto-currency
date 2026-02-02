package com.codehong.app.cryptocurrency.domain.model.detail

/**
 * Created by c0de_h0ng on 2022/01/16.
 */
data class CoinDetail(
    val coinId: String? = null,
    val name: String? = null,
    val description: String? = null,
    val symbol: String? = null,
    val rank: Int = 0,
    val isActive: Boolean = false,
    val tags: List<String>? = null,
    val team: List<TeamMember>? = null
)