package com.example.myprojectwithmenu

import android.content.Context
import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorManager
import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.fragment.app.Fragment
import kotlin.math.abs
import kotlin.math.sqrt


class Accelerometer: Fragment() {

    lateinit var ball: ImageView


    lateinit var sensorManager: SensorManager
    private lateinit var accelerometerSensor: Sensor

    private var previousTime: Long = 0
    private var velocityX: Float = 0f
    private var velocityY: Float = 0f
    private var previousG: Float = 9.8f

    // Константы
    private companion object {
        const val SENSITIVITY = 0.1f
        const val FRICTION = 0.98f // Трение для замедления шара
        const val MAX_VELOCITY = 50f // Максимальная скорость
        const val BOUNCE_FACTOR = 0.8f // Коэффициент отскока от стен
    }



    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(
            R.layout.accelerometer, container, false
        )

        ball = view.findViewById<ImageView>(R.id.Ball)
        val time_drop: Long = 1000;
        var previous_time: Long = 0;
        var previousG:Float = 9.7f;


        sensorManager = requireActivity().getSystemService(Context.SENSOR_SERVICE) as SensorManager
        accelerometerSensor = sensorManager.getDefaultSensor(Sensor.TYPE_ACCELEROMETER)!!

        return view
    }

    override fun onResume() {
        super.onResume()
        // Регистрируем слушатель, если датчик есть
        accelerometerSensor?.let { sensor ->
            sensorManager.registerListener(
                sensorListener,
                sensor,
                SensorManager.SENSOR_DELAY_GAME
            )


            //Log.d(Proximity.Companion.TAG, "Слушатель зарегистрирован")

        }
    }

    override fun onPause() {
        super.onPause()

        sensorManager.unregisterListener(sensorListener)
        //Log.d(Proximity.Companion.TAG, "Слушатель отменен")
    }

    private val sensorListener = object : android.hardware.SensorEventListener {
        override fun onAccuracyChanged(sensor: Sensor, accuracy: Int) {
            // Не требуется
        }

        override fun onSensorChanged(event: SensorEvent) {
            if (event.sensor.type == Sensor.TYPE_ACCELEROMETER) {
                val currentTime = System.currentTimeMillis()
                val timeDiff = (currentTime - previousTime).toFloat() / 1000f // В секундах

                if (timeDiff <= 0) return

                val x = event.values[0]
                val y = event.values[1]
                val z = event.values[2]

                // Вычисляем ускорение (убираем гравитацию)
                val accelerationX = -x * SENSITIVITY
                val accelerationY = y * SENSITIVITY

                // Обновляем скорость с учетом ускорения
                velocityX += accelerationX * timeDiff
                velocityY += accelerationY * timeDiff

                // Применяем трение
                velocityX *= FRICTION
                velocityY *= FRICTION

                // Ограничиваем максимальную скорость
                velocityX = velocityX.coerceIn(-MAX_VELOCITY, MAX_VELOCITY)
                velocityY = velocityY.coerceIn(-MAX_VELOCITY, MAX_VELOCITY)

                // Перемещаем шар
                moveBall(timeDiff * 1000f) // Передаем время в миллисекундах

                previousTime = currentTime
            }
        }
    }

    private fun moveBall(timeDiff: Float) {
        val parent = ball.parent as? ViewGroup ?: return

        val containerWidth = parent.width.toFloat()
        val containerHeight = parent.height.toFloat()
        val ballWidth = ball.width.toFloat()
        val ballHeight = ball.height.toFloat()

        // Вычисляем новые координаты
        var newX = ball.translationX + velocityX * timeDiff
        var newY = ball.translationY + velocityY * timeDiff

        // Границы с учетом размеров шара
        val maxX = (containerWidth - ballWidth) / 2
        val minX = -maxX
        val maxY = (containerHeight - ballHeight) / 2
        val minY = -maxY

        // Проверяем столкновение с границами
        var collision = false

        if (newX > maxX) {
            newX = maxX
            velocityX = -velocityX * BOUNCE_FACTOR
            collision = true
        } else if (newX < minX) {
            newX = minX
            velocityX = -velocityX * BOUNCE_FACTOR
            collision = true
        }

        if (newY > maxY) {
            newY = maxY
            velocityY = -velocityY * BOUNCE_FACTOR
            collision = true
        } else if (newY < minY) {
            newY = minY
            velocityY = -velocityY * BOUNCE_FACTOR
            collision = true
        }

        // Применяем новые координаты
        ball.translationX = newX
        ball.translationY = newY
    }
}



