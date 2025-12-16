package com.toolbox.schonfeld.data.home.repository

import com.toolbox.schonfeld.data.home.remote.api.HomeApi
import com.toolbox.schonfeld.domain.common.base.BaseResult
import com.toolbox.schonfeld.domain.home.HomeRepository
import com.toolbox.schonfeld.domain.home.entity.CarouselItem
import javax.inject.Inject

class HomeRepositoryImpl @Inject constructor(private val api: HomeApi) : HomeRepository {

    override suspend fun films(): BaseResult<List<CarouselItem>, String> {
        val response = api.films()
        if (response.isSuccessful) {
            val r = response.body()
            val entity = arrayListOf<CarouselItem>()
            r?.forEach {
                entity.add(
                    CarouselItem(
                        id = it.id,
                        title = it.title,
                        description = it.description,
                        imageUrl = it.movieBanner
                    )
                )
            }
            return BaseResult.Success(entity)
        } else {
            return BaseResult.Error("error")
        }
    }

    override suspend fun film(id: String): BaseResult<CarouselItem, String> {
        val response = api.film(id)
        if (response.isSuccessful) {
            val r = response.body()
            val entity = CarouselItem(
                id = r?.id,
                title = r?.title,
                description = r?.description,
                imageUrl = r?.movieBanner
            )
            return BaseResult.Success(entity)
        } else {
            return BaseResult.Error("error")
        }
    }
}