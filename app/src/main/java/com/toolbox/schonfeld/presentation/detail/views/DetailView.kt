package com.toolbox.schonfeld.presentation.detail.views

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.toolbox.schonfeld.presentation.common.ViewState
import androidx.compose.material3.Button
import androidx.compose.ui.Alignment
import com.toolbox.schonfeld.presentation.common.AppTheme
import com.toolbox.schonfeld.presentation.detail.activities.DetailViewState
import com.toolbox.schonfeld.ui.image.CustomImage
import com.toolbox.schonfeld.ui.loaders.Dots

@Composable
fun DetailScreen(
    state: ViewState? = null,
    onPlayClick: () -> Unit
) {
    AppTheme(
        verticalContentPadding = 0.dp,
        horizontalContentPadding = 0.dp,
        content = {
            if (state is ViewState.IsLoading) {
                Dots()
            } else if (state is DetailViewState.Success) {
                CustomImage(
                    image = state.data.imageUrl ?: "",
                    modifier = Modifier
                        .fillMaxWidth()
                        .aspectRatio(16f / 9f)
                )
                Spacer(Modifier.height(20.dp))
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp)
                ) {
                    Text(text = state.data.title ?: "", fontSize = 20.sp)
                    Spacer(Modifier.height(10.dp))
                    Text(text = state.data.description ?: "", fontSize = 16.sp)
                    Spacer(Modifier.height(10.dp))
                    Button(
                        onClick = onPlayClick,
                        modifier = Modifier.align(Alignment.CenterHorizontally)
                    ) {
                        Text("PLAY")
                    }
                }
            }
        }
    )
}