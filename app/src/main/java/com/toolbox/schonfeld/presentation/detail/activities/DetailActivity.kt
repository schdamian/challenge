package com.toolbox.schonfeld.presentation.detail.activities

import android.content.Intent
import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.runtime.livedata.observeAsState
import com.toolbox.schonfeld.presentation.common.BaseActivity
import com.toolbox.schonfeld.presentation.detail.viewmodels.DetailViewModel
import com.toolbox.schonfeld.presentation.detail.views.DetailScreen
import com.toolbox.schonfeld.presentation.player.activities.PlayerActivity
import kotlin.getValue

class DetailActivity : BaseActivity() {

    companion object {
        const val EXTRA_ITEM_ID = "extra_item_id"
    }

    private val viewModel: DetailViewModel by viewModels()
    private var filmId: String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        intent.getStringExtra(EXTRA_ITEM_ID)?.let { id ->
            filmId = id
            viewModel.getFilm(id)
        }

        setContent {
            val state = viewModel.state.observeAsState()
            DetailScreen(state = state.value, onPlayClick = {
                startActivity(
                    Intent(this@DetailActivity, PlayerActivity::class.java).putExtra(
                        EXTRA_ITEM_ID, filmId
                    )
                )
            })
        }
    }
}