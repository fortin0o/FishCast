package com.donald.fishcast.data.api

import com.donald.fishcast.data.api.model.MarineApiResponse
import com.donald.fishcast.data.api.model.WeatherApiResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface WeatherApiService {
    @GET("v1/forecast")
    suspend fun getWeatherForecast(
        @Query("latitude") latitude: Double,
        @Query("longitude") longitude: Double,
        @Query("current") current: String = "temperature_2m,relative_humidity_2m,weather_code,wind_speed_10m,wind_direction_10m",
        @Query("hourly") hourly: String = "temperature_2m,weather_code,wind_speed_10m"
    ): WeatherApiResponse
}

interface MarineApiService {
    @GET("v1/marine")
    suspend fun getMarineForecast(
        @Query("latitude") latitude: Double,
        @Query("longitude") longitude: Double,
        @Query("current") current: String = "wave_height,wave_direction,wave_period,ocean_current_velocity",
        @Query("hourly") hourly: String = "wave_height"
    ): MarineApiResponse
}
