package com.donald.fishcast.utils

object WeatherCodeMapper {
    fun getWeatherDescription(code: Int, isIndonesian: Boolean = false): String {
        return when (code) {
            0 -> if (isIndonesian) "Cerah" else "Clear Sky"
            1 -> if (isIndonesian) "Sebagian Besar Cerah" else "Mainly Clear"
            2 -> if (isIndonesian) "Berawan Sebagian" else "Partly Cloudy"
            3 -> if (isIndonesian) "Berawan" else "Overcast"
            45, 48 -> if (isIndonesian) "Berhitung / Kabut" else "Foggy"
            51, 53, 55 -> if (isIndonesian) "Gerimis" else "Drizzle"
            61, 63, 65 -> if (isIndonesian) "Hujan" else "Rain"
            80, 81, 82 -> if (isIndonesian) "Hujan Lebat" else "Rain Showers"
            95, 96, 99 -> if (isIndonesian) "Badai Petir" else "Thunderstorm"
            else -> if (isIndonesian) "Cerah Berawan" else "Clear / Partly Cloudy"
        }
    }

    fun isGoodWeather(code: Int): Boolean {
        return code in 0..2
    }
}
