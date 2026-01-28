package com.example.myprojectwithmenu

import android.content.Context
import android.media.MediaPlayer

class MusicManager(private val context: Context) {


    private var musicPlayer: MediaPlayer? = null
    private var isPlaying = false

    // Запустить фоновую музыку
    fun playMusic() {
        if (musicPlayer == null) {
            musicPlayer = MediaPlayer.create(context, R.raw.sound_start)
            musicPlayer?.isLooping = true
            musicPlayer?.setVolume(0.3f, 0.3f)
        }
        if (!isPlaying) {
            musicPlayer?.start()
            isPlaying = true
        }
    }

    // Приостановить музыку
    fun pauseMusic() {
        if (isPlaying && musicPlayer?.isPlaying == true) {
            musicPlayer?.pause()
            isPlaying = false
        }
    }

    // Продолжить воспроизведение
    fun resumeMusic() {
        if (!isPlaying && musicPlayer != null) {
            musicPlayer?.start()
            isPlaying = true
        }
    }

    // Остановить и освободить ресурсы
    fun stopMusic() {
        musicPlayer?.stop()
        musicPlayer?.release()
        musicPlayer = null
        isPlaying = false
    }

}
