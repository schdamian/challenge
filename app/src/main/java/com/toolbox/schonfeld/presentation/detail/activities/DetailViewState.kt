package com.toolbox.schonfeld.presentation.detail.activities

import com.toolbox.schonfeld.domain.home.entity.CarouselItem
import com.toolbox.schonfeld.presentation.common.ViewState

sealed class DetailViewState : ViewState() {
    data class Success(val data: CarouselItem) : DetailViewState()
    data object Error : DetailViewState()
}