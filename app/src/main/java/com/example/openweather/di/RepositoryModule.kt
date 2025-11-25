package com.example.openweather.di

import com.example.openweather.data.location.DefaultLocationTracker
import com.example.openweather.data.repository.WeatherRepository
import com.example.openweather.domain.location.ILocationTracker
import com.example.openweather.domain.repository.IWeatherRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    @Singleton
    abstract fun bindWeatherRepository(weatherRepository: WeatherRepository): IWeatherRepository
}