package com.donald.fishcast.data.api.model

import com.google.gson.annotations.SerializedName

data class WeatherApiResponse(
    @SerializedName("current") val current: CurrentWeatherUnits?,
    @SerializedName("hourly") val hourly: HourlyWeatherUnits?
)

data class CurrentWeatherUnits(
    @SerializedName("temperature_2m") val temperature: Double?,
    @SerializedName("relative_humidity_2m") val humidity: Int?,
    @SerializedName("weather_code") val weatherCode: Int?,
    @SerializedName("wind_speed_10m") val windSpeed: Double?,
    @SerializedName("wind_direction_10m") val windDirection: Int?
)

data class HourlyWeatherUnits(
    @SerializedName("time") val time: List<String>?,
    @SerializedName("temperature_2m") val temperature: List<Double>?,
    @SerializedName("weather_code") val weatherCode: List<Int>?,
    @SerializedName("wind_speed_10m") val windSpeed: List<Double>?
)

data class MarineApiResponse(
    @SerializedName("current") val current: CurrentMarineUnits?,
    @SerializedName("hourly") val hourly: HourlyMarineUnits?
)

data class CurrentMarineUnits(
    @SerializedName("wave_height") val waveHeight: Double?,
    @SerializedName("wave_direction") val waveDirection: Int?,
    @SerializedName("wave_period") val wavePeriod: Double?,
    @SerializedName("ocean_current_velocity") val oceanCurrentVelocity: Double?
)

data class HourlyMarineUnits(
    @SerializedName("time") val time: List<String>?,
    @SerializedName("wave_height") val waveHeight: List<Double>?
)
