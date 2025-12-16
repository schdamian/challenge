package com.toolbox.schonfeld.presentation.splash.activities

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.compose.runtime.LaunchedEffect
import com.toolbox.schonfeld.presentation.common.BaseActivity
import com.toolbox.schonfeld.presentation.home.activities.HomeActivity
import com.toolbox.schonfeld.presentation.splash.views.SplashView
import kotlinx.coroutines.delay

@SuppressLint("CustomSplashScreen")
class SplashActivity : BaseActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            SplashView()
            LaunchedEffect(Unit) {
                delay(3000)
                startActivity(Intent(this@SplashActivity, HomeActivity::class.java))
                finish()
            }
        }
    }
}