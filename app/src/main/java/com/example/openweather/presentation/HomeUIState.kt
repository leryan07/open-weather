package com.example.openweather.presentation

import com.example.openweather.domain.weather.WeatherInfo
import com.example.openweather.utils.UiText

data class HomeUIState(
    var city: String = "",
    var stateCode: String = "",
    var countryCode: String = "",
    var formError: UiText? = null,
    var isLoading: Boolean = false,
    var weatherInfo: WeatherInfo? = null,
    var error: UiText? = null
)