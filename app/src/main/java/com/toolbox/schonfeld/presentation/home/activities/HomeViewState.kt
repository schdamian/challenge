package com.toolbox.schonfeld.presentation.home.activities

import com.toolbox.schonfeld.domain.home.entity.CarouselItem
import com.toolbox.schonfeld.presentation.common.ViewState

sealed class HomeViewState : ViewState() {
    data class Success(val data: List<CarouselItem>) : HomeViewState()
    data class Error(val message: String) : HomeViewState()
}