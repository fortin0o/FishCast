package com.donald.fishcast.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.donald.fishcast.R
import com.donald.fishcast.domain.model.*
import com.donald.fishcast.ui.components.*
import com.donald.fishcast.ui.theme.*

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
    val isDark = LocalIsDarkTheme.current
    val headerGradient = if (isDark) HeroHeaderGradientDark else HeroHeaderGradientLight

    Scaffold(
        modifier = modifier.fillMaxSize(),
        containerColor = MaterialTheme.colorScheme.background
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            // Immersive Top Gradient Header
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(230.dp)
                    .background(headerGradient)
            )

            if (uiState.isLoading) {
                Column(
                    modifier = Modifier.fillMaxSize(),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    CircularProgressIndicator(
                        color = Color.White,
                        strokeWidth = 3.dp
                    )
                    Spacer(modifier = Modifier.height(14.dp))
                    Text(
                        text = stringResource(R.string.loading),
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color.White.copy(alpha = 0.9f)
                    )
                }
            } else {
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    // Header Area (Greeting & Refresh Action)
                    item {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(top = 4.dp, bottom = 12.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column {
                                Text(
                                    text = if (isIndonesian) "Halo, Angler 🎣" else "Hello, Angler 🎣",
                                    fontSize = 22.sp,
                                    fontWeight = FontWeight.ExtraBold,
                                    color = Color.White
                                )
                                Text(
                                    text = if (isIndonesian) "Pantau kondisi laut & target ikan" else "Monitor sea conditions & fish targets",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = Color.White.copy(alpha = 0.8f)
                                )
                            }

                            // Refresh Button in frosted glass circle
                            Surface(
                                onClick = onRefresh,
                                shape = CircleShape,
                                color = Color.White.copy(alpha = 0.18f),
                                contentColor = Color.White,
                                modifier = Modifier.size(42.dp)
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Icon(
                                        imageVector = Icons.Default.Refresh,
                                        contentDescription = stringResource(R.string.retry),
                                        modifier = Modifier.size(20.dp)
                                    )
                                }
                            }
                        }
                    }

                    // Location Header Selector (Embedded in gradient)
                    item {
                        LocationHeader(
                            selectedLocation = uiState.selectedLocation,
                            onLocationSelected = onLocationSelected,
                            isIndonesian = isIndonesian,
                            isTransparentBackground = true
                        )
                    }

                    // Error Message (if any)
                    uiState.errorMessage?.let {
                        item {
                            Card(
                                colors = CardDefaults.cardColors(
                                    containerColor = MaterialTheme.colorScheme.errorContainer
                                ),
                                shape = RoundedCornerShape(16.dp),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Row(
                                    modifier = Modifier.padding(14.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.Info,
                                        contentDescription = null,
                                        tint = MaterialTheme.colorScheme.onErrorContainer
                                    )
                                    Spacer(modifier = Modifier.width(10.dp))
                                    Text(
                                        text = stringResource(R.string.error_offline),
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onErrorContainer,
                                        modifier = Modifier.weight(1f)
                                    )
                                    TextButton(onClick = onRefresh) {
                                        Text(
                                            text = stringResource(R.string.retry),
                                            fontWeight = FontWeight.Bold,
                                            color = MaterialTheme.colorScheme.onErrorContainer
                                        )
                                    }
                                }
                            }
                        }
                    }

                    // Hero Score Card (Titanium / Cobalt Card)
                    uiState.fishingScore?.let { score ->
                        item {
                            FishingScoreCard(fishingScore = score)
                        }
                    }

                    // Weather Status
                    uiState.weather?.let { weather ->
                        item {
                            WeatherCard(weather = weather, isIndonesian = isIndonesian)
                        }
                    }

                    // Marine & Wave Status
                    uiState.marine?.let { marine ->
                        item {
                            MarineCard(marine = marine)
                        }
                    }

                    // Section Title: Recommended Fish
                    item {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(top = 8.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = stringResource(R.string.recommended_fish_title),
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                Text(
                                    text = stringResource(R.string.recommended_fish_subtitle),
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            TextButton(onClick = onViewAllFishClick) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Text(
                                        text = stringResource(R.string.view_all),
                                        style = MaterialTheme.typography.labelMedium,
                                        fontWeight = FontWeight.Bold,
                                        color = MaterialTheme.colorScheme.primary
                                    )
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Icon(
                                        imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                                        contentDescription = null,
                                        tint = MaterialTheme.colorScheme.primary,
                                        modifier = Modifier.size(14.dp)
                                    )
                                }
                            }
                        }
                    }

                    // Fish Recommendations List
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
                        Spacer(modifier = Modifier.height(20.dp))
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
