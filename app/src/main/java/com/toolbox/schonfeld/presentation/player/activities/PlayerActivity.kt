package com.toolbox.schonfeld.presentation.player.activities

import android.os.Bundle
import com.google.android.exoplayer2.ExoPlayer
import com.google.android.exoplayer2.MediaItem
import com.google.android.exoplayer2.source.hls.HlsMediaSource
import com.google.android.exoplayer2.upstream.DataSource
import com.google.android.exoplayer2.upstream.DefaultHttpDataSource
import com.toolbox.schonfeld.databinding.ActivityPlayerBinding
import com.toolbox.schonfeld.presentation.common.BaseActivity

class PlayerActivity : BaseActivity() {

    private lateinit var v: ActivityPlayerBinding
    private val hardcodedUrl = "https://storage.gra.cloud.ovh.net/v1/AUTH_8549ac1840b448048f7e9d07080dc0e5/gr1/25023/hls/stream.m3u8"
    private var player: ExoPlayer? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        v = ActivityPlayerBinding.inflate(layoutInflater)
        setContentView(v.root)

        player = ExoPlayer.Builder(this).build()
        val dataSourceFactory: DataSource.Factory = DefaultHttpDataSource.Factory()
        val hlsMediaSource: HlsMediaSource = HlsMediaSource.Factory(dataSourceFactory)
            .createMediaSource(MediaItem.fromUri(hardcodedUrl))

        v.apply {
            videoPreview.player = player
            videoPreview.controllerShowTimeoutMs = 5000

            player?.let {
                it.setMediaSource(hlsMediaSource)
                it.playWhenReady = true
                it.prepare()
            }
        }
    }

    override fun onPause() {
        super.onPause()
        player?.release()
    }
}