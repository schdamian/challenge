package com.toolbox.schonfeld.presentation.common

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

val LightColorScheme = lightColorScheme(
    onPrimary = Color.White,
    onSecondary = Color.Black,
    background = Color.White,
    surface = Color.White,
    onSurface = Color.Black
)

val DarkColorScheme = darkColorScheme(
    onPrimary = Color.Black,
    onSecondary = Color.Black,
    background = Color(0xFF121212),
    surface = Color(0xFF121212),
    onSurface = Color.White
)

@Composable
fun AppTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit,
    horizontalContentPadding: Dp = 16.dp,
    verticalContentPadding: Dp = 32.dp
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme
    val scrollState = rememberScrollState()

    MaterialTheme(
        colorScheme = colorScheme,
        content = {
            Scaffold(
                content = { innerPadding ->
                    Column(
                        modifier = Modifier
                            .padding(innerPadding)
                            .padding(
                                horizontal = horizontalContentPadding,
                                vertical = verticalContentPadding
                            )
                            .fillMaxSize()
                            .verticalScroll(scrollState)
                    ) {
                        content()
                    }
                }
            )
        }
    )
}