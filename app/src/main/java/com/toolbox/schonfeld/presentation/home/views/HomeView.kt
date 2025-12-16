package com.toolbox.schonfeld.presentation.home.views

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.snapping.rememberSnapFlingBehavior
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.toolbox.schonfeld.domain.home.entity.CarouselItem
import com.toolbox.schonfeld.presentation.common.ViewState
import com.toolbox.schonfeld.presentation.home.activities.HomeViewState
import androidx.compose.foundation.lazy.items
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import com.toolbox.schonfeld.R
import com.toolbox.schonfeld.presentation.common.AppTheme
import com.toolbox.schonfeld.ui.image.CustomImage
import com.toolbox.schonfeld.ui.loaders.Dots

@Composable
fun HomeScreen(
    state: ViewState? = null,
    onItemClick: (CarouselItem) -> Unit
) {
    val context = LocalContext.current

    AppTheme(
        verticalContentPadding = 0.dp,
        horizontalContentPadding = 0.dp,
        content = {
            if (state is ViewState.IsLoading) {
                Dots(modifier = Modifier.testTag("loader"))
            } else if (state is HomeViewState.Error) {
                Text(text = state.message)
            } else if (state is HomeViewState.Success) {
                CarouselSectionRow(context.getString(R.string.title_films), state.data) { item ->
                    onItemClick.invoke(item)
                }

                Spacer(Modifier.height(20.dp))

                CarouselSectionRow(
                    context.getString(R.string.title_films_reversed),
                    state.data.reversed()
                ) { item ->
                    onItemClick.invoke(item)
                }

                Spacer(Modifier.height(20.dp))

                CarouselSectionRow(
                    context.getString(R.string.title_films_shuffled),
                    state.data.shuffled()
                ) { item ->
                    onItemClick.invoke(item)
                }
            }
        }
    )
}

@OptIn(ExperimentalFoundationApi::class)
@Composable
private fun CarouselSectionRow(
    title: String,
    list: List<CarouselItem>,
    onItemClick: (CarouselItem) -> Unit
) {
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text(
            text = title,
            style = MaterialTheme.typography.titleLarge,
            modifier = Modifier.padding(horizontal = 16.dp)
        )

        val rowState = rememberLazyListState()
        val flingBehavior = rememberSnapFlingBehavior(rowState)

        LazyRow(
            state = rowState,
            flingBehavior = flingBehavior,
            contentPadding = PaddingValues(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(items = list, key = { it.id ?: "carousel_${it.hashCode()}" }) { item ->
                CarouselCard(item = item, onClick = { onItemClick(item) })
            }
        }
    }
}

@Composable
fun CarouselCard(item: CarouselItem, onClick: (CarouselItem) -> Unit) {
    Column(
        modifier = Modifier
            .testTag("carousel_card_${item.id}")
            .width(200.dp)
            .clickable(enabled = true, onClick = {
                onClick.invoke(item)
            }),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        CustomImage(
            image = item.imageUrl ?: "", modifier = Modifier
                .width(200.dp)
                .height(120.dp)
        )
        Text(
            text = item.title ?: "",
            style = MaterialTheme.typography.titleMedium,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
        Text(
            text = item.description ?: "",
            maxLines = 5,
            overflow = TextOverflow.Ellipsis,
            style = MaterialTheme.typography.bodyMedium
        )
    }
}