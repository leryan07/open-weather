package com.example.openweather.domain.repository

import com.example.openweather.domain.util.Resource
import com.example.openweather.domain.weather.WeatherInfo

interface IWeatherRepository {
    suspend fun getWeather(query: String): Resource<WeatherInfo>
    suspend fun getWeather(lat: Double, lon: Double): Resource<WeatherInfo>
}