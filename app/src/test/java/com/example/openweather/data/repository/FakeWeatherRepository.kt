package com.example.openweather.data.repository

import com.example.openweather.domain.repository.IWeatherRepository
import com.example.openweather.domain.util.Resource
import com.example.openweather.domain.weather.WeatherInfo

class FakeWeatherRepository : IWeatherRepository {

    private val weatherInfo = WeatherInfo(
        "Mountain View",
        77,
        77,
        77,
        77,
        "Sunny",
        "Very Sunny",
        ""
    )

    override suspend fun getWeather(query: String): Resource<WeatherInfo> {
        return Resource.Success(weatherInfo)
    }

    override suspend fun getWeather(
        lat: Double,
        lon: Double
    ): Resource<WeatherInfo> {
        return Resource.Success(weatherInfo)
    }
}