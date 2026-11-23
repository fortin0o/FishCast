package com.donald.fishcast.domain.repository

import com.donald.fishcast.domain.model.Fish
import com.donald.fishcast.domain.model.MarineInfo
import com.donald.fishcast.domain.model.WeatherInfo

interface FishRepository {
    suspend fun getAllFish(): List<Fish>
    suspend fun getFishById(id: String): Fish?
    suspend fun getRecommendedFish(weather: WeatherInfo, marine: MarineInfo): List<Fish>
}
