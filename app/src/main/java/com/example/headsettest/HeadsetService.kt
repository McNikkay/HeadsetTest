package com.example.headsettest



import android.util.Log
import androidx.media3.common.MediaItem
import androidx.media3.common.Player
import androidx.media3.exoplayer.ExoPlayer
import androidx.media3.session.MediaSession
import androidx.media3.session.MediaSessionService
import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import androidx.core.app.NotificationCompat

class HeadsetService : MediaSessionService() {

    private var mediaSession: MediaSession? = null
    private lateinit var player: ExoPlayer

    override fun onCreate() {
        super.onCreate()

        Log.d("HEADSET", "SERVICE CREATED")
        createNotificationChannel()

        val notification: Notification =
            NotificationCompat.Builder(this, "headset_channel")
                .setContentTitle("HeadsetTest")
                .setContentText("Media service running")
                .setSmallIcon(android.R.drawable.ic_media_play)
                .setOngoing(true)
                .build()

        startForeground(1, notification)
        player = ExoPlayer.Builder(this).build()

        player.setMediaItem(
            androidx.media3.common.MediaItem.fromUri(
                "https://storage.googleapis.com/exoplayer-test-media-0/play.mp3"
            )
        )

        player.prepare()
        player.play()

        player.addListener(object : Player.Listener {

            override fun onEvents(
                player: Player,
                events: Player.Events
            ) {

                Log.d(
                    "HEADSET",
                    "isPlaying = ${player.isPlaying}"
                )
            }
        })

        mediaSession = MediaSession.Builder(this, player)
            .build()

        player.playWhenReady = true
        player.prepare()

        Log.d("HEADSET", "PLAYER STARTED")
    }

    override fun onGetSession(
        controllerInfo: MediaSession.ControllerInfo
    ): MediaSession? = mediaSession

    override fun onDestroy() {
        mediaSession?.release()
        player.release()
        super.onDestroy()
    }
    private fun createNotificationChannel() {

        val channel = NotificationChannel(
            "headset_channel",
            "Headset Playback",
            NotificationManager.IMPORTANCE_LOW
        )

        val manager =
            getSystemService(NotificationManager::class.java)

        manager.createNotificationChannel(channel)
    }
}