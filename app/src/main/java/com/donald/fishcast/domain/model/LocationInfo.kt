package com.donald.fishcast.domain.model

data class LocationInfo(
    val id: String,
    val nameEn: String,
    val nameId: String,
    val latitude: Double,
    val longitude: Double
) {
    fun getName(isIndonesian: Boolean): String = if (isIndonesian) nameId else nameEn

    companion object {
        val DEFAULT_LOCATIONS = listOf(
            LocationInfo("jakarta", "Jakarta Coastal Sea", "Laut Pesisir Jakarta", -6.12, 106.83),
            LocationInfo("bali", "Bali Strait", "Selat Bali", -8.34, 115.09),
            LocationInfo("sunda", "Sunda Strait", "Selat Sunda", -5.93, 105.98),
            LocationInfo("makassar", "Makassar Sea", "Laut Makassar", -5.14, 119.41)
        )
    }
}
