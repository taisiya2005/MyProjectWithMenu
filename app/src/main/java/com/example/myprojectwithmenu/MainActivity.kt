package com.example.myprojectwithmenu

import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.navigation.fragment.NavHostFragment


class MainActivity : AppCompatActivity() {

    private lateinit var musicManager: MusicManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        musicManager = MusicManager(this)
        musicManager.playMusic()

        val navHostFragment = supportFragmentManager
            .findFragmentById(R.id.nav_host_fragment) as NavHostFragment
        val navController = navHostFragment.navController



    }

    override fun onPause() {
        super.onPause()
        musicManager.pauseMusic()



    }

    override fun onResume() {
        super.onResume()

        musicManager.resumeMusic()
        musicManager.resumeMusic()// Возобновление при возврате
    }

    override fun onDestroy() {
        super.onDestroy()
        musicManager.stopMusic()  // Освобождаем ресурсы
    }

}