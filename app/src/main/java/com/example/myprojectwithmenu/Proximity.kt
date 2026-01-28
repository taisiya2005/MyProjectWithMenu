package com.example.myprojectwithmenu

import android.annotation.SuppressLint
import android.content.Context
import android.content.res.ColorStateList
import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorManager
import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.ProgressBar
import android.widget.TextView
import android.widget.Toast
import androidx.compose.ui.graphics.Color
import androidx.fragment.app.Fragment

class Proximity: Fragment() {
    lateinit var sensorStatusTV: TextView
    private lateinit var imageView: ImageView
    lateinit var sensorManager: SensorManager
    private lateinit var proximitySensor: Sensor



    companion object {
        const val TAG = "ProximitySensor"
    }

    @SuppressLint("MissingInflatedId")
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?

    ): View?
    {
        val view = inflater.inflate(
            R.layout.proximity,container,false)

        sensorStatusTV = view.findViewById(R.id.idTVSensorStatus)
        imageView = view.findViewById(R.id.imageView8)
        sensorManager = requireActivity().getSystemService(Context.SENSOR_SERVICE) as SensorManager
        proximitySensor = sensorManager.getDefaultSensor(Sensor.TYPE_PROXIMITY)!!


        // Проверка наличия датчика
        if (proximitySensor == null) {
            Log.d(TAG, "Датчик приближения НЕ найден на этом устройстве")
            Toast.makeText(requireContext(), "Proximity sensor not available!", Toast.LENGTH_LONG).show()
            sensorStatusTV.text = "Sensor not available"
        }
        else{
            Log.d(TAG, "Датчик приближения найден ")
            sensorStatusTV.text = "Sensor available"
        }

        return view
    }

    override fun onResume() {
        super.onResume()
        // Регистрируем слушатель, если датчик есть
        proximitySensor?.let { sensor ->
            sensorManager.registerListener(
                sensorListener,
                sensor,
                SensorManager.SENSOR_DELAY_NORMAL
            )




            Log.d(TAG, "Слушатель зарегистрирован")
            sensorStatusTV.text = "Sensor active. Move your hand..."
        }
    }

    override fun onPause() {
        super.onPause()
        // Отменяем регистрацию слушателя для экономии батареи
        sensorManager.unregisterListener(sensorListener)
        Log.d(TAG, "Слушатель отменен")
    }
    private val sensorListener = object : android.hardware.SensorEventListener {
        override fun onAccuracyChanged(sensor: Sensor, accuracy: Int) {
            // method to check accuracy changed in sensor.
        }

        override fun onSensorChanged(event: SensorEvent) {
            // Проверяем тип сенсора
            if (event.sensor.type == Sensor.TYPE_PROXIMITY) {
                requireActivity().runOnUiThread {
                    var value = event.values[0]

                    /*when(value ){
                        0f -> {loadingPB.progress = 100}
                        0.1f -> {loadingPB.progress = 90}


                    }
                    */if (event.values[0] == 0f) {
                    imageView.scaleX = 3.0f // увеличение на 50%
                    imageView.scaleY = 3.0f




                        Log.d(TAG, "не используем ${value} ")


                    } else {
                        // Объект далеко от сенсора
                    imageView.scaleX = 1.0f // увеличение на 50%
                    imageView.scaleY = 1.0f


                        Log.d(TAG, "используем ${value} ")



                    }
                }
            }
        }
    }


}