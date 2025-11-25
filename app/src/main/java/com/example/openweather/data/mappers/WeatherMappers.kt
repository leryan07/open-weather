package com.example.openweather.data.mappers

import com.example.openweather.data.remote.OpenWeatherDto
import com.example.openweather.domain.weather.WeatherInfo

fun OpenWeatherDto.toWeatherInfoMap(): WeatherInfo {
    val weather = this.weather.get(0)

    return WeatherInfo(
        cityName = this.name,
        temperature = this.main.temp.toInt(),
        feelsLike = this.main.feelsLike.toInt(),
        temperatureMin = this.main.tempMin.toInt(),
        temperatureMax = this.main.tempMax.toInt(),
        mainDescription = weather.main,
        description = weather.description,
        icon = weather.icon
    )
}