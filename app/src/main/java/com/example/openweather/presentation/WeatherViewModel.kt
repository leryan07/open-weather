package com.example.openweather.presentation

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.openweather.R
import com.example.openweather.domain.location.ILocationTracker
import com.example.openweather.domain.repository.IWeatherRepository
import com.example.openweather.domain.util.Resource
import com.example.openweather.domain.weather.WeatherInfo
import com.example.openweather.utils.UiText
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class WeatherViewModel @Inject constructor(
    private val weatherRepository: IWeatherRepository,
    private val locationTracker: ILocationTracker,
) : ViewModel() {

    var state by mutableStateOf(HomeUIState())
        private set

    fun onHomeUIEvent(event: HomeUIEvent) {
        when (event) {
            is HomeUIEvent.OnCityChange -> {
                state = state.copy(city = event.city)
            }

            is HomeUIEvent.OnStateCodeChange -> {
                state = state.copy(stateCode = event.stateCode)
            }

            is HomeUIEvent.OnCountryCodeChange -> {
                state = state.copy(countryCode = event.countryCode)
            }

            is HomeUIEvent.OnSearchClick -> {
                if (isFormValid()) {
                    viewModelScope.launch {
                        try {
                            val query = StringBuilder(state.city)
                            if (state.stateCode.isNotEmpty()) query.append(",${state.stateCode}")
                            if (state.countryCode.isNotEmpty()) query.append(",${state.countryCode}")

                            state = state.copy(isLoading = true)

                            val response =
                                weatherRepository.getWeather(query.toString())
                            handleResponse(response)
                        } catch (e: Exception) {
                            state = state.copy(
                                error = UiText.StringResource(R.string.an_error_occurred_try_again),
                                isLoading = false
                            )
                        }
                    }
                }
            }

            is HomeUIEvent.OnLocationSearchClick -> {
                viewModelScope.launch {
                    state = state.copy(isLoading = true, error = null)

                    locationTracker.getCurrentLocation()?.let {
                        val response = weatherRepository.getWeather(
                            it.latitude,
                            it.longitude
                        )
                        handleResponse(response)
                    } ?: run {
                        state = state.copy(
                            isLoading = false,
                            error = UiText.StringResource(R.string.location_tracker_error)
                        )
                    }
                }
            }

            is HomeUIEvent.OnNewSearchClick -> {
                state = HomeUIState()
            }

            is HomeUIEvent.OnErrorMessageShown -> {
                state = state.copy(error = null)
            }
        }
    }

    private fun isFormValid(): Boolean {
        if (state.city.isEmpty()) {
            state =
                state.copy(formError = UiText.StringResource(R.string.city_is_required_error))
            return false
        }

        // When searching by state code, city and country code can't be empty
        if (state.stateCode.isNotEmpty() && (state.city.isEmpty() || state.countryCode.isEmpty())) {
            state =
                state.copy(formError = UiText.StringResource(R.string.state_code_search_error))
            return false
        }

        state = state.copy(formError = null)
        return true
    }

    private fun handleResponse(response: Resource<WeatherInfo>) {
        state = when (response) {
            is Resource.Success -> {
                state.copy(
                    weatherInfo = response.data,
                    isLoading = false,
                    error = null
                )
            }

            is Resource.Error -> {
                val errorMessage = if (response.message != null) {
                    UiText.DynamicString(response.message)
                } else {
                    UiText.StringResource(R.string.an_error_occurred_try_again)
                }

                state.copy(
                    weatherInfo = null,
                    isLoading = false,
                    error = errorMessage
                )
            }
        }
    }
}