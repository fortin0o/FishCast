package com.donald.fishcast.data.repository

import com.donald.fishcast.data.local.FishDataSource
import com.donald.fishcast.domain.model.Fish
import com.donald.fishcast.domain.model.MarineInfo
import com.donald.fishcast.domain.model.WeatherInfo
import com.donald.fishcast.domain.repository.FishRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class FishRepositoryImpl(
    private val dataSource: FishDataSource
) : FishRepository {

    private var cachedFishList: List<Fish> = emptyList()

    override suspend fun getAllFish(): List<Fish> {
        return withContext(Dispatchers.IO) {
            if (cachedFishList.isEmpty()) {
                cachedFishList = dataSource.getFishList()
            }
            cachedFishList
        }
    }

    override suspend fun getFishById(id: String): Fish? {
        return getAllFish().find { it.id == id }
    }

    override suspend fun getRecommendedFish(weather: WeatherInfo, marine: MarineInfo): List<Fish> {
        val allFish = getAllFish()
        if (allFish.isEmpty()) return emptyList()

        val suitable = allFish.filter { fish ->
            marine.waveHeight <= fish.maxWaveHeight + 0.3
        }

        return if (suitable.isNotEmpty()) suitable.take(4) else allFish.take(4)
    }
}
