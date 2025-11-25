package com.example.openweather.presentation.ui

import com.example.openweather.data.location.FakeLocationTracker
import com.example.openweather.data.repository.FakeWeatherRepository
import com.example.openweather.presentation.HomeUIEvent
import com.example.openweather.presentation.WeatherViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class WeatherViewModelTest {

    private val viewModel = WeatherViewModel(
        weatherRepository = FakeWeatherRepository(),
        locationTracker = FakeLocationTracker()
    )

    private val testDispatcher = UnconfinedTestDispatcher()

    @Before
    fun setUp() {
        Dispatchers.setMain(testDispatcher)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun onSearchUIEvent_OnCityChange_Dallas() {
        viewModel.onHomeUIEvent(HomeUIEvent.OnCityChange("Mountain View"))
        Assert.assertEquals("Mountain View", viewModel.state.city)
    }

    @Test
    fun onSearchUIEvent_OnStateCodeChange_TX() {
        viewModel.onHomeUIEvent(HomeUIEvent.OnStateCodeChange("CA"))
        Assert.assertEquals("CA", viewModel.state.stateCode)
    }

    @Test
    fun onSearchUIEvent_OnCountryCodeChange_US() {
        viewModel.onHomeUIEvent(HomeUIEvent.OnCountryCodeChange("US"))
        Assert.assertEquals("US", viewModel.state.countryCode)
    }
}