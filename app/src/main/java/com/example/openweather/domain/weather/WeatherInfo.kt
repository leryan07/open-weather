package com.example.openweather.domain.weather

data class WeatherInfo(
    val cityName: String,
    val temperature: Int,
    val feelsLike: Int,
    val temperatureMin: Int,
    val temperatureMax: Int,
    val mainDescription: String,
    val description: String,
    val icon: String
) {
    val iconImageUrl = "https://openweathermap.org/img/wn/${icon}@2x.png"
}