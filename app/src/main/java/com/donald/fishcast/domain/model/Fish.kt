package com.donald.fishcast.domain.model

data class Fish(
    val id: String,
    val nameEn: String,
    val nameId: String,
    val scientificName: String,
    val habitatEn: String,
    val habitatId: String,
    val depth: String,
    val bestTimeEn: String,
    val bestTimeId: String,
    val recommendedBaitEn: String,
    val recommendedBaitId: String,
    val descriptionEn: String,
    val descriptionId: String,
    val imageUrl: String,
    val minTemp: Double,
    val maxTemp: Double,
    val maxWaveHeight: Double,
    val commonLocationsEn: List<String> = emptyList(),
    val commonLocationsId: List<String> = emptyList()
) {
    fun getName(isIndonesian: Boolean = true): String = if (isIndonesian) nameId else nameEn
    fun getHabitat(isIndonesian: Boolean = true): String = if (isIndonesian) habitatId else habitatEn
    fun getBestTime(isIndonesian: Boolean = true): String = if (isIndonesian) bestTimeId else bestTimeEn
    fun getRecommendedBait(isIndonesian: Boolean = true): String = if (isIndonesian) recommendedBaitId else recommendedBaitEn
    fun getDescription(isIndonesian: Boolean = true): String = if (isIndonesian) descriptionId else descriptionEn
    fun getCommonLocations(isIndonesian: Boolean = true): List<String> =
        if (isIndonesian) commonLocationsId else commonLocationsEn
}
