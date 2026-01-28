package com.example.myprojectwithmenu

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController

class Menu: Fragment() {
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {

        return inflater.inflate(R.layout.menu,container,false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val buttonProximity = view.findViewById<Button>(R.id.proximity)
        buttonProximity.setOnClickListener{
            findNavController().navigate(R.id.action_menu_to_proximity)
        }

        val buttonLight = view.findViewById<Button>(R.id.light_sensor)
        buttonLight.setOnClickListener {
            findNavController().navigate(R.id.action_menu_to_light_sensor)
        }

        val buttonAccelerometer  = view.findViewById<Button>(R.id.accelerometer)
        buttonAccelerometer.setOnClickListener {
            findNavController().navigate(R.id.action_menu_to_accelerometer)
        }
    }

}