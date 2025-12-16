package com.toolbox.schonfeld.domain.home

import com.toolbox.schonfeld.domain.common.base.BaseResult
import com.toolbox.schonfeld.domain.home.entity.CarouselItem

interface HomeRepository {
    suspend fun films(): BaseResult<List<CarouselItem>, String>
    suspend fun film(id: String): BaseResult<CarouselItem, String>
}