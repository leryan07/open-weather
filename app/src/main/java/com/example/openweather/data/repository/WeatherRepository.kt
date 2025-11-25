package com.example.openweather.data.repository

import com.example.openweather.data.mappers.toWeatherInfoMap
import com.example.openweather.data.remote.OpenWeatherApi
import com.example.openweather.domain.repository.IWeatherRepository
import com.example.openweather.domain.util.Resource
import com.example.openweather.domain.weather.WeatherInfo
import javax.inject.Inject

class WeatherRepository @Inject constructor(
    private val api: OpenWeatherApi
) : IWeatherRepository {

    override suspend fun getWeather(query: String): Resource<WeatherInfo> {
        return try {
            Resource.Success(api.getWeatherByQuery(query).toWeatherInfoMap())
        } catch (e: Exception) {
            e.printStackTrace()
            Resource.Error(e.message ?: "An unknown error occurred.")
        }
    }

    override suspend fun getWeather(lat: Double, lon: Double): Resource<WeatherInfo> {
        return try {
            Resource.Success(api.getWeatherByCurrentLocation(lat, lon).toWeatherInfoMap())
        } catch (e: Exception) {
            e.printStackTrace()
            Resource.Error(e.message ?: "An unknown error occurred.")
        }
    }
}