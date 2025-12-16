package com.toolbox.schonfeld.presentation.home.activities

import android.content.Intent
import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.runtime.livedata.observeAsState
import com.toolbox.schonfeld.presentation.common.BaseActivity
import com.toolbox.schonfeld.presentation.detail.activities.DetailActivity
import com.toolbox.schonfeld.presentation.home.viewmodels.HomeViewModel
import com.toolbox.schonfeld.presentation.home.views.HomeScreen
import kotlin.getValue

class HomeActivity : BaseActivity() {

    private val viewModel: HomeViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        viewModel.getFilms()
        setContent {
            val state = viewModel.state.observeAsState()
            HomeScreen(state = state.value, onItemClick = { item ->
                startActivity(
                    Intent(this@HomeActivity, DetailActivity::class.java).putExtra(
                        DetailActivity.EXTRA_ITEM_ID, item.id
                    )
                )
            })
        }
    }
}