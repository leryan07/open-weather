package com.example.openweather.domain.location

import android.location.Location

interface ILocationTracker {
    suspend fun getCurrentLocation(): Location?
}