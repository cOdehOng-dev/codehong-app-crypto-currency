package com.codehong.app.cryptocurrency.data.mapper

import com.codehong.app.cryptocurrency.data.model.detail.CoinDetailDto
import com.codehong.app.cryptocurrency.domain.model.detail.CoinDetail
import com.codehong.app.cryptocurrency.domain.model.detail.TeamMember
import com.codehong.library.util.DtoMapper

object CoinDetailMapper : DtoMapper<CoinDetailDto?, CoinDetail> {
    override fun asDomain(dto: CoinDetailDto?): CoinDetail {
        if (dto == null) return CoinDetail()

        return CoinDetail(
            coinId = dto.id,
            name = dto.name,
            description = dto.description,
            symbol = dto.symbol,
            rank = dto.rank,
            isActive = dto.isActive,
            tags = dto.tags?.map { it.name ?: "" },
            team = dto.team?.map {
                TeamMember(
                    id = it.id,
                    name = it.name,
                    position = it.position
                )
            }
        )
    }
}

fun CoinDetailDto?.asDomain() = CoinDetailMapper.asDomain(this)