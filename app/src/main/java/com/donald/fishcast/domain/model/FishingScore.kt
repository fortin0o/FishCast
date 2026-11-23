package com.donald.fishcast.domain.model

enum class FishingScoreStatus {
    EXCELLENT,
    GOOD,
    POOR
}

data class ScoreFactors(
    val windScore: Int,
    val waveScore: Int,
    val weatherScore: Int,
    val tempScore: Int
)

data class FishingScore(
    val score: Int, // 0 to 100
    val status: FishingScoreStatus,
    val factors: ScoreFactors
)
