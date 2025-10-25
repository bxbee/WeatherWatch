package com.example.weather.ui

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.api.Constant
import com.example.api.RetrofitInstance
import kotlinx.coroutines.launch
import retrofit2.Retrofit

class WeatherViewModels : ViewModel() {
    private val weatherApi = RetrofitInstance.weatherApi
    fun getData(city:String) {
        viewModelScope.launch {

           val reponse = weatherApi.getCurrentWeather(Constant.apikey, city)
            if(reponse.isSuccessful){
                Log.i("response", reponse.body().toString())

            }else{
                Log.i("Error", reponse.message())
            }


        }

    }
}