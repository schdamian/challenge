package com.toolbox.schonfeld.domain.home.usecase

import com.toolbox.schonfeld.domain.common.base.BaseResult
import com.toolbox.schonfeld.domain.home.HomeRepository
import com.toolbox.schonfeld.domain.home.entity.CarouselItem
import javax.inject.Inject

class HomeUseCase @Inject constructor(private val homeRepository: HomeRepository) {

    suspend fun getFilms(): BaseResult<List<CarouselItem>, String> {
        return try {
            homeRepository.films()
        } catch (e: Exception) {
            throw e
        }
    }

    suspend fun getFilm(id: String): BaseResult<CarouselItem, String> {
        return try {
            homeRepository.film(id)
        } catch (e: Exception) {
            throw e
        }
    }
}