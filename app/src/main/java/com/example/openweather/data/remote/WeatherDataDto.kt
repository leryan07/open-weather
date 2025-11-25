package com.example.openweather.data.remote

import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class WeatherDataDto(
    val id: Int,
    val main: String,
    val description: String,
    val icon: String
)
