package com.toolbox.schonfeld.domain.home.entity

import kotlinx.serialization.Serializable

@Serializable
data class CarouselItem(
    var id: String? = null,
    var title: String? = null,
    var description: String? = null,
    var imageUrl: String? = null
)