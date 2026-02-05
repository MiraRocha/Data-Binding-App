package com.example.databindingapp

import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.databinding.DataBindingUtil
import com.example.databindingapp.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    lateinit var binding : ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        //setContentView(R.layout.activity_main)

        // Use DataBindingUtil to set the content
        // view with data binding
        binding = DataBindingUtil.setContentView(this, R.layout.activity_main)
        //Accessing Binding Views
        var v1 = Vehicle()
        v1.name = "Toyota"
        v1.modelYear = "2023"
        //binding.textView1.text = v1.name
        binding.myVehicle = v1

        binding.clickHandler = VehicleClickHandlers(this)


        // Handling the Click Events on the Button
        //binding.button.setOnClickListener {


        //}

    }


}