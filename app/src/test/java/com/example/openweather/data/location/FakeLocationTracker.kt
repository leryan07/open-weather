package com.example.openweather.data.location

import android.location.Location
import com.example.openweather.domain.location.ILocationTracker

class FakeLocationTracker : ILocationTracker {

    override suspend fun getCurrentLocation(): Location? {
        return null
    }
}