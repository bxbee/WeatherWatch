package com.example.weather

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.ViewModelProvider
import com.example.weather.ui.WeatherPage
import com.example.weather.ui.WeatherViewModels

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)



        val weatherViewModel = ViewModelProvider(this)[WeatherViewModels::class.java]



        setContent {
            WeatherPage(WeatherViewModel)
        }
    }
}