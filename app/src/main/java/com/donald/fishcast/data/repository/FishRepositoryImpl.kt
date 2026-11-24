package com.donald.fishcast.data.repository

import com.donald.fishcast.data.local.FishDataSource
import com.donald.fishcast.domain.model.Fish
import com.donald.fishcast.domain.model.LocationInfo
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

    override suspend fun getFishForLocation(location: LocationInfo): List<Fish> {
        val allFish = getAllFish()
        val targetIds = location.targetFishIds.toSet()
        val matched = allFish.filter { it.id in targetIds }
        return if (matched.isNotEmpty()) matched else allFish.take(6)
    }

    override suspend fun getRecommendedFish(
        weather: WeatherInfo,
        marine: MarineInfo,
        location: LocationInfo?
    ): List<Fish> {
        val allFish = getAllFish()
        if (allFish.isEmpty()) return emptyList()

        // Filter based on marine conditions
        val waveTolerant = allFish.filter { fish ->
            marine.waveHeight <= fish.maxWaveHeight + 0.35
        }
        val pool = if (waveTolerant.isNotEmpty()) waveTolerant else allFish

        if (location != null && location.targetFishIds.isNotEmpty()) {
            val locationTargetIds = location.targetFishIds.toSet()
            val spotSpecific = pool.filter { it.id in locationTargetIds }
            val otherCandidates = pool.filterNot { it.id in locationTargetIds }
            val combined = spotSpecific + otherCandidates
            return combined.take(6)
        }

        return pool.take(6)
    }
}
