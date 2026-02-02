package com.codehong.app.cryptocurrency.data.mapper

import com.codehong.app.cryptocurrency.data.model.info.CoinInfoItemDto
import com.codehong.app.cryptocurrency.domain.model.CoinInfo
import com.codehong.library.util.DtoMapper

object CoinMapper : DtoMapper<CoinInfoItemDto?, CoinInfo> {
    override fun asDomain(dto: CoinInfoItemDto?): CoinInfo {
        if (dto == null) return CoinInfo()

        return CoinInfo(
            id = dto.id,
            isActive = dto.isActive,
            name = dto.name,
            rank = dto.rank,
            symbol =  dto.symbol
        )
    }
}
fun CoinInfoItemDto?.asDomain() = CoinMapper.asDomain(this)