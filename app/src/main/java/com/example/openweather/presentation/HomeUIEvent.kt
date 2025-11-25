package com.example.openweather.presentation

sealed class HomeUIEvent {
    data class OnCityChange(val city: String) : HomeUIEvent()
    data class OnStateCodeChange(val stateCode: String) : HomeUIEvent()
    data class OnCountryCodeChange(val countryCode: String) : HomeUIEvent()
    object OnSearchClick : HomeUIEvent()
    object OnLocationSearchClick : HomeUIEvent()
    object OnNewSearchClick : HomeUIEvent()
    object OnErrorMessageShown : HomeUIEvent()
}
