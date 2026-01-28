package com.example.myprojectwithmenu

import android.content.Context.SENSOR_SERVICE
import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorManager
import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ProgressBar
import androidx.core.content.ContextCompat.getSystemService
import androidx.fragment.app.Fragment


class LightSensor: Fragment() {
    lateinit var sensorManager: SensorManager
    private lateinit var LightSensor: Sensor
    private var brightness: Sensor? = null
    private lateinit var loadingPB: ProgressBar

    private companion object {
        const val TAG = "LightSensor"
    }
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?

    ): View?
    {
        val view = inflater.inflate(
            R.layout.light_sensor,container,false
        )
        sensorManager = requireActivity().getSystemService(SENSOR_SERVICE) as SensorManager

        LightSensor = sensorManager.getDefaultSensor(Sensor.TYPE_LIGHT)!!
        loadingPB = view.findViewById(R.id.progressBar)


        return view

    }

    override fun onResume() {
        super.onResume()
        // Регистрируем слушатель, если датчик есть
        LightSensor?.let { sensor ->
            sensorManager.registerListener(
                sensorListener,
                sensor,
                SensorManager.SENSOR_DELAY_NORMAL
            )


            Log.d(Proximity.Companion.TAG, "Слушатель зарегистрирован")

        }
    }

    override fun onPause() {
        super.onPause()

        sensorManager.unregisterListener(sensorListener)
        Log.d(Proximity.Companion.TAG, "Слушатель отменен")
    }

    private val sensorListener = object : android.hardware.SensorEventListener {
        override fun onAccuracyChanged(sensor: Sensor, accuracy: Int) {
            // method to check accuracy changed in sensor.
        }

        override fun onSensorChanged(event: SensorEvent) {

            if (event.sensor.type == Sensor.TYPE_LIGHT) {
                requireActivity().runOnUiThread {
                    var value = event.values[0]


                    if (value  > 30000) {
                    loadingPB.progress = 100
                    Log.d(TAG, "не используем ${value} ")
                    }
                    else if (value  > 28500 && value < 30000) {loadingPB.progress = 95}
                    else if (value  > 27000 && value < 28500) {loadingPB.progress = 90}
                    else if (value  > 25500 && value < 27000) {loadingPB.progress = 85}
                    else if (value  > 24000 && value < 25500) {loadingPB.progress = 80}
                    else if (value  > 22500 && value < 24000) {loadingPB.progress = 75}
                    else if (value  > 21000 && value < 22500) {loadingPB.progress = 70}
                    else if (value  > 19500 && value < 21000) {loadingPB.progress = 65}
                    else if (value  > 18000 && value < 19500) {loadingPB.progress = 60}
                    else if (value  > 16500 && value < 18000) {loadingPB.progress = 55}
                    else if (value  > 15000 && value < 16500) {loadingPB.progress = 50}
                    else if (value  > 13500 && value < 15000) {loadingPB.progress = 45}
                    else if (value  > 12000 && value < 13500) {loadingPB.progress = 40}
                    else if (value  > 10500 && value < 12000) {loadingPB.progress = 35}
                    else if (value  > 9000 && value < 10500) {loadingPB.progress = 30}
                    else if (value  > 7500 && value < 9000) {loadingPB.progress = 25}
                    else if (value  > 6000 && value < 7500) {loadingPB.progress = 20}
                    else if (value  > 4500 && value < 6000){loadingPB.progress = 15}
                    else if (value  > 3000 && value < 4500){loadingPB.progress = 10}
                    else if (value  > 1500 && value < 3000){loadingPB.progress = 5}
                    else {loadingPB.progress = 0
                    // Объект далеко от сенсора


                    Log.d(TAG, "используем ${value} ")



                }
                }
            }
        }
    }

}