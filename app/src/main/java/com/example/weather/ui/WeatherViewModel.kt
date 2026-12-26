package com.example.weather.ui

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.api.Constant
import com.example.api.RetrofitInstance
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.launch

class WeatherViewModel : ViewModel() {
    var result by mutableStateOf("")
        private set
    var loading by mutableStateOf(false)
        private set

    fun getData(city: String) {
        if (loading || city.isBlank()) return
        if (Constant.apikey.isBlank()) {
            result = "Add WEATHER_API_KEY to local.properties and rebuild the app."
            return
        }

        loading = true
        result = "Loading..."
        viewModelScope.launch {
            try {
                val response = RetrofitInstance.weatherApi.getCurrentWeather(Constant.apikey, city.trim())
                val weather = response.body()
                result = when {
                    response.code() == 401 -> "Check your WeatherAPI key."
                    response.code() == 400 -> "City not found. Check the spelling."
                    !response.isSuccessful || weather == null -> "Weather unavailable. Try again later."
                    else -> "${weather.location.name}: ${weather.current.temp_c} °C, ${weather.current.condition.text}"
                }
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                result = "Could not load weather. Check your connection and try again."
            } finally {
                loading = false
            }
        }
    }
}
