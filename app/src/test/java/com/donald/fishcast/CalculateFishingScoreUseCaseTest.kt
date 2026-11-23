package com.donald.fishcast

import com.donald.fishcast.domain.model.FishingScoreStatus
import com.donald.fishcast.domain.model.MarineInfo
import com.donald.fishcast.domain.model.WeatherInfo
import com.donald.fishcast.domain.usecase.CalculateFishingScoreUseCase
import org.junit.Assert.assertEquals
import org.junit.Test

class CalculateFishingScoreUseCaseTest {

    private val calculateFishingScoreUseCase = CalculateFishingScoreUseCase()

    @Test
    fun `test perfect conditions give excellent score 100`() {
        val weather = WeatherInfo(
            temperature = 28.0,
            weatherCode = 0, // Clear
            windSpeed = 10.0, // < 15 km/h (+30)
            windDirection = 120,
            humidity = 70
        )
        val marine = MarineInfo(
            waveHeight = 0.5, // < 1.0 m (+30)
            seaTemperature = 28.0, // 25-30°C (+20)
            wavePeriod = 6.0,
            waveDirection = 130
        )

        val result = calculateFishingScoreUseCase(weather, marine)

        assertEquals(100, result.score)
        assertEquals(FishingScoreStatus.EXCELLENT, result.status)
        assertEquals(30, result.factors.windScore)
        assertEquals(30, result.factors.waveScore)
        assertEquals(20, result.factors.weatherScore)
        assertEquals(20, result.factors.tempScore)
    }

    @Test
    fun `test rough marine conditions give poor score`() {
        val weather = WeatherInfo(
            temperature = 34.0, // Out of 25-30°C range (+10)
            weatherCode = 80, // Heavy Rain (+10)
            windSpeed = 30.0, // High wind (+5)
            windDirection = 180,
            humidity = 90
        )
        val marine = MarineInfo(
            waveHeight = 2.5, // High wave (+5)
            seaTemperature = 34.0,
            wavePeriod = 4.0,
            waveDirection = 200
        )

        val result = calculateFishingScoreUseCase(weather, marine)

        assertEquals(30, result.score)
        assertEquals(FishingScoreStatus.POOR, result.status)
    }
}
