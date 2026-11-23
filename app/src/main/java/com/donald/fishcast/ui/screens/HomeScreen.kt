package com.donald.fishcast.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.donald.fishcast.R
import com.donald.fishcast.domain.model.*
import com.donald.fishcast.ui.components.*
import com.donald.fishcast.ui.theme.FishCastTheme

@Composable
fun HomeScreen(
    uiState: HomeUiState,
    isIndonesian: Boolean = true,
    onLocationSelected: (LocationInfo) -> Unit,
    onRefresh: () -> Unit,
    onFishClick: (String) -> Unit,
    onViewAllFishClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Scaffold(
        modifier = modifier.fillMaxSize(),
        topBar = {
            Column(modifier = Modifier.padding(16.dp)) {
                LocationHeader(
                    selectedLocation = uiState.selectedLocation,
                    onLocationSelected = onLocationSelected,
                    isIndonesian = isIndonesian
                )
            }
        }
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            if (uiState.isLoading) {
                Column(
                    modifier = Modifier.fillMaxSize(),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    CircularProgressIndicator(color = MaterialTheme.colorScheme.primary)
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(text = stringResource(R.string.loading))
                }
            } else {
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    uiState.errorMessage?.let {
                        item {
                            Card(
                                colors = CardDefaults.cardColors(
                                    containerColor = MaterialTheme.colorScheme.errorContainer
                                ),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Row(
                                    modifier = Modifier.padding(12.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.Info,
                                        contentDescription = null,
                                        tint = MaterialTheme.colorScheme.onErrorContainer
                                    )
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Text(
                                        text = stringResource(R.string.error_offline),
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onErrorContainer,
                                        modifier = Modifier.weight(1f)
                                    )
                                    IconButton(onClick = onRefresh) {
                                        Icon(
                                            imageVector = Icons.Default.Refresh,
                                            contentDescription = stringResource(R.string.retry)
                                        )
                                    }
                                }
                            }
                        }
                    }

                    uiState.fishingScore?.let { score ->
                        item {
                            FishingScoreCard(fishingScore = score)
                        }
                    }

                    uiState.weather?.let { weather ->
                        item {
                            WeatherCard(weather = weather, isIndonesian = isIndonesian)
                        }
                    }

                    uiState.marine?.let { marine ->
                        item {
                            MarineCard(marine = marine)
                        }
                    }

                    item {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column {
                                Text(
                                    text = stringResource(R.string.recommended_fish_title),
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = stringResource(R.string.recommended_fish_subtitle),
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.7f)
                                )
                            }
                            TextButton(onClick = onViewAllFishClick) {
                                Text(text = stringResource(R.string.view_all))
                            }
                        }
                    }

                    item {
                        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                            uiState.recommendedFish.forEach { fish ->
                                FishCard(
                                    fish = fish,
                                    isIndonesian = isIndonesian,
                                    onClick = { onFishClick(fish.id) }
                                )
                            }
                        }
                    }

                    item {
                        Spacer(modifier = Modifier.height(16.dp))
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun HomeScreenPreview() {
    val sampleWeather = WeatherInfo(28.5, 0, 12.0, 120, 75)
    val sampleMarine = MarineInfo(0.6, 28.0, 5.5, 135)
    val sampleScore = FishingScore(
        score = 85,
        status = FishingScoreStatus.GOOD,
        factors = ScoreFactors(30, 30, 20, 5)
    )

    val sampleFish = listOf(
        Fish(
            id = "red_snapper",
            nameEn = "Red Snapper",
            nameId = "Kakap Merah",
            scientificName = "Lutjanus campechanus",
            habitatEn = "Coral Reefs",
            habitatId = "Terumbu Karang",
            depth = "10 - 90 m",
            bestTimeEn = "Morning",
            bestTimeId = "Pagi Hari",
            recommendedBaitEn = "Squid",
            recommendedBaitId = "Cumi-cumi",
            descriptionEn = "Prized reef fish.",
            descriptionId = "Ikan karang primadona.",
            imageUrl = "",
            minTemp = 24.0,
            maxTemp = 31.0,
            maxWaveHeight = 1.5
        )
    )

    FishCastTheme {
        HomeScreen(
            uiState = HomeUiState(
                isLoading = false,
                selectedLocation = LocationInfo.DEFAULT_LOCATIONS.first(),
                weather = sampleWeather,
                marine = sampleMarine,
                fishingScore = sampleScore,
                recommendedFish = sampleFish
            ),
            isIndonesian = true,
            onLocationSelected = {},
            onRefresh = {},
            onFishClick = {},
            onViewAllFishClick = {}
        )
    }
}
