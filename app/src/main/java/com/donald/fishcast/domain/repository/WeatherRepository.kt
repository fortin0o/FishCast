package com.donald.fishcast.domain.repository

import com.donald.fishcast.domain.model.MarineInfo
import com.donald.fishcast.domain.model.WeatherInfo
import com.donald.fishcast.utils.Resource

interface WeatherRepository {
    suspend fun getWeatherInfo(lat: Double, lon: Double): Resource<WeatherInfo>
    suspend fun getMarineInfo(lat: Double, lon: Double): Resource<MarineInfo>
}
