package com.example.openweather.data.remote

import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class OpenWeatherDto(
    val weather: List<WeatherDataDto>,
    val main: WeatherMainDto,
    val name: String
)
