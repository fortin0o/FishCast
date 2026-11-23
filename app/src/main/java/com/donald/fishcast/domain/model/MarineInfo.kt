package com.donald.fishcast.domain.model

data class MarineInfo(
    val waveHeight: Double, // in meters
    val seaTemperature: Double, // in Celsius
    val wavePeriod: Double, // in seconds
    val waveDirection: Int // in degrees
)
