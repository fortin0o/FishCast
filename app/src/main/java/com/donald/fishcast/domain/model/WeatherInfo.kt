package com.donald.fishcast.domain.model

data class WeatherInfo(
    val temperature: Double,
    val weatherCode: Int,
    val windSpeed: Double, // in km/h
    val windDirection: Int, // in degrees
    val humidity: Int
)
