package com.toolbox.schonfeld.ui.image

import androidx.compose.foundation.Image
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import coil.compose.rememberAsyncImagePainter
import coil.request.ImageRequest

@Composable
fun CustomImage(
    modifier: Modifier = Modifier,
    contentScale: ContentScale = ContentScale.Fit,
    image: String,
) {
    if (image.contains("https://") || image.contains("http://")) {
        val painter = rememberAsyncImagePainter(
            model =
                ImageRequest.Builder(LocalContext.current)
                    .data(image)
                    .allowHardware(false)
                    .build()
        )
        Image(
            modifier = modifier,
            contentScale = contentScale,
            painter = painter,
            contentDescription = null
        )
    } else if (image.isNotEmpty()) {
        val drawableId = LocalContext.current.resources.getIdentifier(
            image,
            "drawable",
            LocalContext.current.packageName
        )
        Image(
            modifier = modifier,
            contentScale = contentScale,
            painter = painterResource(id = drawableId),
            contentDescription = null
        )
    }
}