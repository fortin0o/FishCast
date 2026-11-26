package com.donald.fishcast.ui.screens

import android.content.res.Configuration
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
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
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.donald.fishcast.R
import com.donald.fishcast.domain.model.*
import com.donald.fishcast.ui.components.*
import com.donald.fishcast.ui.theme.*

@Composable
fun HomeScreen(
    uiState: HomeUiState,
    isIndonesian: Boolean,
    onLocationSelected: (LocationInfo) -> Unit,
    onRefresh: () -> Unit,
    onFishClick: (String) -> Unit,
    onViewAllFishClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val isDark = LocalIsDarkTheme.current
    val headerGradient = if (isDark) HeroHeaderGradientDark else HeroHeaderGradientLight
    val configuration = LocalConfiguration.current
    val isLandscape = configuration.orientation == Configuration.ORIENTATION_LANDSCAPE

    Scaffold(
        modifier = modifier.fillMaxSize(),
        containerColor = MaterialTheme.colorScheme.background
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(bottom = paddingValues.calculateBottomPadding())
        ) {
            if (uiState.isLoading) {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        CircularProgressIndicator(
                            color = LuxuryGold,
                            strokeWidth = 3.dp
                        )
                        Spacer(modifier = Modifier.height(16.dp))
                        Text(
                            text = stringResource(R.string.loading),
                            style = MaterialTheme.typography.bodyMedium,
                            fontWeight = FontWeight.Medium,
                            color = MaterialTheme.colorScheme.onBackground
                        )
                    }
                }
            } else {
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(bottom = if (isLandscape) 24.dp else 108.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    // =========================================================================
                    // 1. DYNAMIC HERO HEADER (SCROLLS NATURALLY WITH CONTENT)
                    // =========================================================================
                    item {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(
                                    brush = headerGradient,
                                    shape = RoundedCornerShape(bottomStart = 28.dp, bottomEnd = 28.dp)
                                )
                                .statusBarsPadding()
                                .padding(horizontal = 16.dp)
                                .padding(top = 8.dp, bottom = if (isLandscape) 16.dp else 24.dp)
                        ) {
                            if (isLandscape) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Column(modifier = Modifier.weight(0.42f)) {
                                        Text(
                                            text = stringResource(R.string.app_name),
                                            style = MaterialTheme.typography.headlineMedium,
                                            fontWeight = FontWeight.ExtraBold,
                                            color = Color.White,
                                            letterSpacing = 0.5.sp
                                        )
                                        Text(
                                            text = stringResource(R.string.app_tagline),
                                            style = MaterialTheme.typography.bodySmall,
                                            color = Color.White.copy(alpha = 0.85f),
                                            maxLines = 1,
                                            overflow = TextOverflow.Ellipsis
                                        )
                                    }

                                    Spacer(modifier = Modifier.width(16.dp))

                                    Row(
                                        modifier = Modifier.weight(0.58f),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.End
                                    ) {
                                        Box(modifier = Modifier.weight(1f)) {
                                            LocationHeader(
                                                selectedLocation = uiState.selectedLocation,
                                                onLocationSelected = onLocationSelected,
                                                isIndonesian = isIndonesian,
                                                isTransparentBackground = true
                                            )
                                        }

                                        Spacer(modifier = Modifier.width(12.dp))

                                        Surface(
                                            shape = RoundedCornerShape(12.dp),
                                            color = Color.White.copy(alpha = 0.2f),
                                            border = BorderStroke(1.dp, Color.White.copy(alpha = 0.35f)),
                                            modifier = Modifier
                                                .size(40.dp)
                                                .clickable { onRefresh() }
                                        ) {
                                            Box(contentAlignment = Alignment.Center) {
                                                Icon(
                                                    imageVector = Icons.Default.Refresh,
                                                    contentDescription = "Muat Ulang",
                                                    tint = Color.White,
                                                    modifier = Modifier.size(20.dp)
                                                )
                                            }
                                        }
                                    }
                                }
                            } else {
                                Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Column(modifier = Modifier.weight(1f)) {
                                            Text(
                                                text = stringResource(R.string.app_name),
                                                style = MaterialTheme.typography.headlineMedium,
                                                fontWeight = FontWeight.ExtraBold,
                                                color = Color.White,
                                                letterSpacing = 0.5.sp
                                            )
                                            Text(
                                                text = stringResource(R.string.app_tagline),
                                                style = MaterialTheme.typography.bodySmall,
                                                color = Color.White.copy(alpha = 0.85f)
                                            )
                                        }

                                        Spacer(modifier = Modifier.width(12.dp))

                                        Surface(
                                            shape = RoundedCornerShape(12.dp),
                                            color = Color.White.copy(alpha = 0.2f),
                                            border = BorderStroke(1.dp, Color.White.copy(alpha = 0.35f)),
                                            modifier = Modifier
                                                .size(40.dp)
                                                .clickable { onRefresh() }
                                        ) {
                                            Box(contentAlignment = Alignment.Center) {
                                                Icon(
                                                    imageVector = Icons.Default.Refresh,
                                                    contentDescription = "Muat Ulang",
                                                    tint = Color.White,
                                                    modifier = Modifier.size(20.dp)
                                                )
                                            }
                                        }
                                    }

                                    LocationHeader(
                                        selectedLocation = uiState.selectedLocation,
                                        onLocationSelected = onLocationSelected,
                                        isIndonesian = isIndonesian,
                                        isTransparentBackground = true
                                    )
                                }
                            }
                        }
                    }

                    if (isLandscape) {
                        // =========================================================================
                        // LANDSCAPE MODE: 2-COLUMN TELEMETRY DASHBOARD
                        // =========================================================================
                        item {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 16.dp),
                                horizontalArrangement = Arrangement.spacedBy(16.dp),
                                verticalAlignment = Alignment.Top
                            ) {
                                // Left Column: Fishing Score & Spot-specific fishes
                                Column(
                                    modifier = Modifier.weight(1f),
                                    verticalArrangement = Arrangement.spacedBy(16.dp)
                                ) {
                                    uiState.errorMessage?.let { error ->
                                        ErrorBanner()
                                    }

                                    uiState.fishingScore?.let { score ->
                                        FishingScoreCard(fishingScore = score, isIndonesian = isIndonesian)
                                    }

                                    if (uiState.spotFish.isNotEmpty()) {
                                        SpotFishSection(
                                            spotFish = uiState.spotFish,
                                            locationName = uiState.selectedLocation.getName(isIndonesian),
                                            isIndonesian = isIndonesian,
                                            isDark = isDark,
                                            onFishClick = onFishClick
                                        )
                                    }
                                }

                                // Right Column: Weather, Marine, and Recommended Fish
                                Column(
                                    modifier = Modifier.weight(1f),
                                    verticalArrangement = Arrangement.spacedBy(16.dp)
                                ) {
                                    uiState.weather?.let { weather ->
                                        WeatherCard(weather = weather, isIndonesian = isIndonesian)
                                    }

                                    uiState.marine?.let { marine ->
                                        MarineCard(marine = marine, isIndonesian = isIndonesian)
                                    }

                                    RecommendedFishSection(
                                        recommendedFish = uiState.recommendedFish,
                                        isIndonesian = isIndonesian,
                                        onFishClick = onFishClick,
                                        onViewAllFishClick = onViewAllFishClick
                                    )
                                }
                            }
                        }
                    } else {
                        // =========================================================================
                        // PORTRAIT MODE: STACKED SINGLE COLUMN
                        // =========================================================================
                        uiState.errorMessage?.let { error ->
                            item {
                                Box(modifier = Modifier.padding(horizontal = 16.dp)) {
                                    ErrorBanner()
                                }
                            }
                        }

                        uiState.fishingScore?.let { score ->
                            item {
                                Box(modifier = Modifier.padding(horizontal = 16.dp)) {
                                    FishingScoreCard(fishingScore = score, isIndonesian = isIndonesian)
                                }
                            }
                        }

                        if (uiState.spotFish.isNotEmpty()) {
                            item {
                                Box(modifier = Modifier.padding(horizontal = 16.dp)) {
                                    SpotFishSection(
                                        spotFish = uiState.spotFish,
                                        locationName = uiState.selectedLocation.getName(isIndonesian),
                                        isIndonesian = isIndonesian,
                                        isDark = isDark,
                                        onFishClick = onFishClick
                                    )
                                }
                            }
                        }

                        uiState.weather?.let { weather ->
                            item {
                                Box(modifier = Modifier.padding(horizontal = 16.dp)) {
                                    WeatherCard(weather = weather, isIndonesian = isIndonesian)
                                }
                            }
                        }

                        uiState.marine?.let { marine ->
                            item {
                                Box(modifier = Modifier.padding(horizontal = 16.dp)) {
                                    MarineCard(marine = marine, isIndonesian = isIndonesian)
                                }
                            }
                        }

                        item {
                            Box(modifier = Modifier.padding(horizontal = 16.dp)) {
                                RecommendedFishSection(
                                    recommendedFish = uiState.recommendedFish,
                                    isIndonesian = isIndonesian,
                                    onFishClick = onFishClick,
                                    onViewAllFishClick = onViewAllFishClick
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun ErrorBanner() {
    Surface(
        shape = RoundedCornerShape(12.dp),
        color = MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.85f),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.error.copy(alpha = 0.4f)),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = Icons.Default.Info,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.error,
                modifier = Modifier.size(20.dp)
            )
            Spacer(modifier = Modifier.width(12.dp))
            Text(
                text = stringResource(R.string.error_offline),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onErrorContainer
            )
        }
    }
}

@Composable
private fun SpotFishSection(
    spotFish: List<Fish>,
    locationName: String,
    isIndonesian: Boolean,
    isDark: Boolean,
    onFishClick: (String) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 4.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = if (isIndonesian) "IKAN KHAS SPOT INI" else "SPOT TARGET SPECIES",
                    style = MaterialTheme.typography.labelSmall,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary,
                    letterSpacing = 1.sp
                )
                Text(
                    text = if (isIndonesian) "Spesies Populer di $locationName" else "Popular at $locationName",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        LazyRow(
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            items(spotFish, key = { it.id }) { fish ->
                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = if (isDark) DarkSurfaceSubtle else LightSurfaceSubtle,
                    border = BorderStroke(1.dp, if (isDark) DarkBorder else LightBorder),
                    modifier = Modifier
                        .width(150.dp)
                        .clickable { onFishClick(fish.id) }
                ) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(88.dp)
                                .clip(RoundedCornerShape(12.dp))
                                .background(if (isDark) DarkSurface else LightSurface)
                        ) {
                            AsyncImage(
                                model = fish.imageUrl,
                                contentDescription = fish.getName(isIndonesian),
                                contentScale = ContentScale.Crop,
                                placeholder = painterResource(id = R.drawable.ic_launcher_foreground),
                                error = painterResource(id = R.drawable.ic_launcher_foreground),
                                modifier = Modifier.fillMaxSize()
                            )
                        }
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = fish.getName(isIndonesian),
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurface,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(
                            text = fish.depth,
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun RecommendedFishSection(
    recommendedFish: List<Fish>,
    isIndonesian: Boolean,
    onFishClick: (String) -> Unit,
    onViewAllFishClick: () -> Unit
) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 4.dp),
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
                        modifier = Modifier.size(16.dp)
                    )
                }
            }
        }

        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            recommendedFish.forEach { fish ->
                FishCard(
                    fish = fish,
                    isIndonesian = isIndonesian,
                    onClick = { onFishClick(fish.id) }
                )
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
            descriptionEn = "Prized reef fish",
            descriptionId = "Ikan karang primadona",
            imageUrl = "",
            minTemp = 24.0,
            maxTemp = 30.0,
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
                recommendedFish = sampleFish,
                spotFish = sampleFish
            ),
            isIndonesian = true,
            onLocationSelected = {},
            onRefresh = {},
            onFishClick = {},
            onViewAllFishClick = {}
        )
    }
}
