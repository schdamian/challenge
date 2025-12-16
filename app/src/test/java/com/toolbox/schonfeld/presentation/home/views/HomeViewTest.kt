package com.toolbox.schonfeld.presentation.home.views

import android.os.Build
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onAllNodesWithTag
import androidx.compose.ui.test.onFirst
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import com.toolbox.schonfeld.domain.home.entity.CarouselItem
import com.toolbox.schonfeld.presentation.common.ViewState
import com.toolbox.schonfeld.presentation.home.activities.HomeViewState
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(
    manifest = Config.NONE,
    sdk = [Build.VERSION_CODES.P],
    instrumentedPackages = [
        "androidx.loader.content"
    ]
)
class HomeViewTest {
    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun showsLoader_whenLoading() {
        composeTestRule.setContent {
            HomeScreen(state = ViewState.IsLoading, onItemClick = {})
        }
        composeTestRule.onNodeWithTag("loader").assertIsDisplayed()
    }

    @Test
    fun showsMessage_whenError() {
        composeTestRule.setContent {
            HomeScreen(state = HomeViewState.Error("Error"), onItemClick = {})
        }
        composeTestRule.onNodeWithText("Error").assertIsDisplayed()
    }

    @Test
    fun clickCard_invokeOnItemClick() {
        val item = CarouselItem(
            id = "1",
            title = "title",
            description = "description",
            imageUrl = "http://test.png"
        )
        var clicked: CarouselItem? = null

        composeTestRule.setContent {
            HomeScreen(state = HomeViewState.Success(listOf(item))) { clicked = it }
        }

        composeTestRule.onAllNodesWithTag("carousel_card_1")
            .onFirst()
            .performClick()
        assert(clicked?.id == "1")
    }
}