package com.donald.fishcast

import com.donald.fishcast.data.local.FishDataSource
import com.donald.fishcast.data.repository.FishRepositoryImpl
import com.donald.fishcast.domain.model.Fish
import com.donald.fishcast.domain.model.MarineInfo
import com.donald.fishcast.domain.model.WeatherInfo
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Test

class FishRepositoryTest {

    private val sampleFishList = listOf(
        Fish(
            id = "red_snapper",
            nameEn = "Red Snapper",
            nameId = "Kakap Merah",
            scientificName = "Lutjanus campechanus",
            habitatEn = "Coral reefs",
            habitatId = "Terumbu karang",
            depth = "10 - 90 m",
            bestTimeEn = "Morning",
            bestTimeId = "Pagi",
            recommendedBaitEn = "Squid",
            recommendedBaitId = "Cumi",
            descriptionEn = "Red snapper description",
            descriptionId = "Deskripsi kakap merah",
            imageUrl = "https://example.com/snapper.jpg",
            minTemp = 24.0,
            maxTemp = 31.0,
            maxWaveHeight = 1.5
        ),
        Fish(
            id = "barramundi",
            nameEn = "Barramundi",
            nameId = "Kakap Putih",
            scientificName = "Lates calcarifer",
            habitatEn = "Mangroves",
            habitatId = "Bakau",
            depth = "1 - 15 m",
            bestTimeEn = "Night",
            bestTimeId = "Malam",
            recommendedBaitEn = "Live Prawns",
            recommendedBaitId = "Udang Hidup",
            descriptionEn = "Barramundi description",
            descriptionId = "Deskripsi barramundi",
            imageUrl = "https://example.com/barramundi.jpg",
            minTemp = 24.0,
            maxTemp = 31.0,
            maxWaveHeight = 0.8
        )
    )

    private val fakeDataSource = object : FishDataSource {
        override fun getFishList(): List<Fish> = sampleFishList
    }

    @Test
    fun `test getFishById returns correct fish`() = runBlocking {
        val repository = FishRepositoryImpl(fakeDataSource)
        val fish = repository.getFishById("red_snapper")

        assertNotNull(fish)
        assertEquals("Red Snapper", fish?.nameEn)
        assertEquals("Kakap Merah", fish?.nameId)
    }

    @Test
    fun `test getRecommendedFish filters by wave height`() = runBlocking {
        val repository = FishRepositoryImpl(fakeDataSource)
        val weather = WeatherInfo(28.0, 0, 10.0, 120, 70)
        val calmMarine = MarineInfo(0.6, 28.0, 5.0, 120)

        val recommended = repository.getRecommendedFish(weather, calmMarine)

        assertEquals(2, recommended.size)
    }
}
