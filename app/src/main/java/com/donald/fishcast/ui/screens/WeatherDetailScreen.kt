package com.donald.fishcast.ui.screens

import android.content.res.Configuration
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Air
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Security
import androidx.compose.material.icons.filled.Thermostat
import androidx.compose.material.icons.filled.Timer
import androidx.compose.material.icons.filled.WaterDrop
import androidx.compose.material.icons.filled.Waves
import androidx.compose.material.icons.filled.WbSunny
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.donald.fishcast.R
import com.donald.fishcast.domain.model.*
import com.donald.fishcast.ui.components.GlassCard
import com.donald.fishcast.ui.theme.*
import com.donald.fishcast.utils.WeatherCodeMapper

@Composable
fun WeatherDetailScreen(
    uiState: WeatherDetailUiState,
    isIndonesian: Boolean = true,
    onRefresh: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    val isDark = LocalIsDarkTheme.current
    val configuration = LocalConfiguration.current
    val isLandscape = configuration.orientation == Configuration.ORIENTATION_LANDSCAPE

    Scaffold(
        modifier = modifier.fillMaxSize(),
        containerColor = MaterialTheme.colorScheme.background,
        topBar = {
            Surface(
                color = if (isDark) DarkSurface else LightSurface,
                border = androidx.compose.foundation.BorderStroke(
                    1.dp,
                    if (isDark) DarkBorder else LightBorder
                ),
                shadowElevation = 2.dp
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .statusBarsPadding()
                        .padding(horizontal = 16.dp, vertical = if (isLandscape) 10.dp else 16.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = if (isIndonesian) "PRAKIRAAN CUACA & LAUT" else "WEATHER & MARINE FORECAST",
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary,
                            letterSpacing = 1.sp
                        )

                        IconButton(
                            onClick = onRefresh,
                            modifier = Modifier.size(32.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.Refresh,
                                contentDescription = "Refresh",
                                tint = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(20.dp)
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(4.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = uiState.selectedLocation.getName(isIndonesian),
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurface,
                            modifier = Modifier.weight(1f)
                        )
                        Surface(
                            shape = RoundedCornerShape(6.dp),
                            color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.6f)
                        ) {
                            Text(
                                text = uiState.selectedLocation.getRegion(isIndonesian),
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                            )
                        }
                    }
                }
            }
        }
    ) { paddingValues ->
        if (uiState.isLoading) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator(color = MaterialTheme.colorScheme.primary)
            }
        } else {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues),
                contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 16.dp, bottom = if (isLandscape) 24.dp else 108.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                // Safety & Recommendation Advisory Card (Bank advisory alert style)
                uiState.fishingScore?.let { score ->
                    item {
                        val (tipRes, tipColor, tipBg) = when (score.status) {
                            FishingScoreStatus.EXCELLENT -> Triple(R.string.tip_excellent, ScoreExcellent, ScoreExcellentBg)
                            FishingScoreStatus.GOOD -> Triple(R.string.tip_good, ScoreGood, ScoreGoodBg)
                            FishingScoreStatus.POOR -> Triple(R.string.tip_poor, ScorePoor, ScorePoorBg)
                        }

                        Card(
                            colors = CardDefaults.cardColors(
                                containerColor = if (isDark) tipColor.copy(alpha = 0.15f) else tipBg
                            ),
                            border = androidx.compose.foundation.BorderStroke(
                                1.dp,
                                tipColor.copy(alpha = 0.4f)
                            ),
                            shape = RoundedCornerShape(16.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(
                                modifier = Modifier.padding(16.dp),
                                verticalAlignment = Alignment.Top
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(40.dp)
                                        .clip(CircleShape)
                                        .background(tipColor.copy(alpha = 0.2f)),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.Security,
                                        contentDescription = null,
                                        tint = tipColor,
                                        modifier = Modifier.size(24.dp)
                                    )
                                }
                                Spacer(modifier = Modifier.width(16.dp))
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = stringResource(R.string.fishing_recommendation_tip),
                                        style = MaterialTheme.typography.titleSmall,
                                        fontWeight = FontWeight.Bold,
                                        color = if (isDark) Color.White else tipColor
                                    )
                                    Spacer(modifier = Modifier.height(4.dp))
                                    Text(
                                        text = stringResource(tipRes),
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                }
                            }
                        }
                    }
                }

                // Weather Detailed Breakdown Card
                uiState.weather?.let { weather ->
                    item {
                        GlassCard(
                            modifier = Modifier.fillMaxWidth(),
                            cornerRadius = 24.dp,
                            elevation = 4.dp
                        ) {
                            Column(modifier = Modifier.padding(24.dp)) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Box(
                                        modifier = Modifier
                                            .size(32.dp)
                                            .clip(RoundedCornerShape(8.dp))
                                            .background(LuxuryGold.copy(alpha = 0.15f)),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Icon(
                                            imageVector = Icons.Default.WbSunny,
                                            contentDescription = null,
                                            tint = LuxuryGold,
                                            modifier = Modifier.size(16.dp)
                                        )
                                    }
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Text(
                                        text = stringResource(R.string.card_weather_title),
                                        style = MaterialTheme.typography.titleMedium,
                                        fontWeight = FontWeight.Bold,
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                }

                                Spacer(modifier = Modifier.height(16.dp))

                                DetailRow(
                                    icon = Icons.Default.Thermostat,
                                    label = stringResource(R.string.temperature),
                                    value = "${weather.temperature}°C"
                                )
                                HorizontalDivider(
                                    modifier = Modifier.padding(vertical = 8.dp),
                                    color = if (isDark) DarkBorder else LightBorderSubtle
                                )
                                DetailRow(
                                    icon = Icons.Default.WbSunny,
                                    label = "Kondisi Langit",
                                    value = WeatherCodeMapper.getWeatherDescription(weather.weatherCode, isIndonesian)
                                )
                                HorizontalDivider(
                                    modifier = Modifier.padding(vertical = 8.dp),
                                    color = if (isDark) DarkBorder else LightBorderSubtle
                                )
                                DetailRow(
                                    icon = Icons.Default.Air,
                                    label = stringResource(R.string.wind_speed),
                                    value = "${stringResource(R.string.unit_kmh, weather.windSpeed.toInt())} (${weather.windDirection}°)"
                                )
                                HorizontalDivider(
                                    modifier = Modifier.padding(vertical = 8.dp),
                                    color = if (isDark) DarkBorder else LightBorderSubtle
                                )
                                DetailRow(
                                    icon = Icons.Default.WaterDrop,
                                    label = stringResource(R.string.humidity),
                                    value = "${weather.humidity}%"
                                )
                            }
                        }
                    }
                }

                // Marine Detailed Breakdown Card
                uiState.marine?.let { marine ->
                    item {
                        GlassCard(
                            modifier = Modifier.fillMaxWidth(),
                            cornerRadius = 24.dp,
                            elevation = 4.dp
                        ) {
                            Column(modifier = Modifier.padding(24.dp)) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Box(
                                        modifier = Modifier
                                            .size(32.dp)
                                            .clip(RoundedCornerShape(8.dp))
                                            .background(if (isDark) MarineTealDark.copy(alpha = 0.2f) else CyanAccent.copy(alpha = 0.15f)),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Icon(
                                            imageVector = Icons.Default.Waves,
                                            contentDescription = null,
                                            tint = if (isDark) MarineTealDark else CyanAccent,
                                            modifier = Modifier.size(16.dp)
                                        )
                                    }
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Text(
                                        text = stringResource(R.string.card_marine_title),
                                        style = MaterialTheme.typography.titleMedium,
                                        fontWeight = FontWeight.Bold,
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                }

                                Spacer(modifier = Modifier.height(16.dp))

                                DetailRow(
                                    icon = Icons.Default.Waves,
                                    label = stringResource(R.string.wave_height),
                                    value = stringResource(R.string.unit_meters, marine.waveHeight.toString())
                                )
                                HorizontalDivider(
                                    modifier = Modifier.padding(vertical = 8.dp),
                                    color = if (isDark) DarkBorder else LightBorderSubtle
                                )
                                DetailRow(
                                    icon = Icons.Default.Thermostat,
                                    label = stringResource(R.string.sea_temperature),
                                    value = "${marine.seaTemperature}°C"
                                )
                                HorizontalDivider(
                                    modifier = Modifier.padding(vertical = 8.dp),
                                    color = if (isDark) DarkBorder else LightBorderSubtle
                                )
                                DetailRow(
                                    icon = Icons.Default.Timer,
                                    label = stringResource(R.string.wave_period),
                                    value = stringResource(R.string.unit_seconds, marine.wavePeriod.toString())
                                )
                            }
                        }
                    }
                }

                item {
                    Spacer(modifier = Modifier.height(24.dp))
                }
            }
        }
    }
}

@Composable
private fun DetailRow(
    icon: ImageVector,
    label: String,
    value: String
) {
    val isDark = LocalIsDarkTheme.current

    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.weight(1f)
        ) {
            Box(
                modifier = Modifier
                    .size(32.dp)
                    .clip(CircleShape)
                    .background(if (isDark) DarkSurfaceSubtle else LightSurfaceSubtle),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(16.dp)
                )
            }
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = label,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
        Spacer(modifier = Modifier.width(8.dp))
        Text(
            text = value,
            style = MaterialTheme.typography.bodyMedium,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onSurface,
            textAlign = TextAlign.End,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            modifier = Modifier.weight(1f)
        )
    }
}

@Preview(showBackground = true)
@Composable
fun WeatherDetailScreenPreview() {
    val sampleWeather = WeatherInfo(28.5, 0, 12.0, 120, 75)
    val sampleMarine = MarineInfo(0.6, 28.0, 5.5, 135)
    val sampleScore = FishingScore(
        score = 85,
        status = FishingScoreStatus.GOOD,
        factors = ScoreFactors(30, 30, 20, 5)
    )

    FishCastTheme {
        WeatherDetailScreen(
            uiState = WeatherDetailUiState(
                isLoading = false,
                selectedLocation = LocationInfo.DEFAULT_LOCATIONS.first(),
                weather = sampleWeather,
                marine = sampleMarine,
                fishingScore = sampleScore
            ),
            isIndonesian = true
        )
    }
}
