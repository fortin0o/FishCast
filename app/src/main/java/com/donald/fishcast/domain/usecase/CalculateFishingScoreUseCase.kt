package com.donald.fishcast.domain.usecase

import com.donald.fishcast.domain.model.FishingScore
import com.donald.fishcast.domain.model.FishingScoreStatus
import com.donald.fishcast.domain.model.MarineInfo
import com.donald.fishcast.domain.model.ScoreFactors
import com.donald.fishcast.domain.model.WeatherInfo
import com.donald.fishcast.utils.WeatherCodeMapper

class CalculateFishingScoreUseCase {

    operator fun invoke(weather: WeatherInfo, marine: MarineInfo): FishingScore {
        var score = 0

        val windScore = if (weather.windSpeed < 15.0) 30 else if (weather.windSpeed < 25.0) 15 else 5
        score += windScore

        val waveScore = if (marine.waveHeight < 1.0) 30 else if (marine.waveHeight < 1.8) 15 else 5
        score += waveScore

        val weatherScore = if (WeatherCodeMapper.isGoodWeather(weather.weatherCode)) 20 else 10
        score += weatherScore

        val tempScore = if (weather.temperature in 25.0..30.0 || marine.seaTemperature in 25.0..30.0) 20 else 10
        score += tempScore

        val finalScore = score.coerceIn(0, 100)

        val status = when {
            finalScore >= 90 -> FishingScoreStatus.EXCELLENT
            finalScore >= 70 -> FishingScoreStatus.GOOD
            else -> FishingScoreStatus.POOR
        }

        return FishingScore(
            score = finalScore,
            status = status,
            factors = ScoreFactors(
                windScore = windScore,
                waveScore = waveScore,
                weatherScore = weatherScore,
                tempScore = tempScore
            )
        )
    }
}
