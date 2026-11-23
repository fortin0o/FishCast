package com.donald.fishcast.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Air
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Waves
import androidx.compose.material.icons.filled.WbSunny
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
import com.donald.fishcast.ui.theme.FishCastTheme
import com.donald.fishcast.utils.WeatherCodeMapper

@Composable
fun WeatherDetailScreen(
    uiState: WeatherDetailUiState,
    isIndonesian: Boolean = true,
    modifier: Modifier = Modifier
) {
    Scaffold(
        modifier = modifier.fillMaxSize(),
        topBar = {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = stringResource(R.string.weather_detail_title),
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )
                Text(
                    text = if (isIndonesian) uiState.selectedLocation.nameId else uiState.selectedLocation.nameEn,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.7f)
                )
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
                CircularProgressIndicator()
            }
        } else {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                uiState.fishingScore?.let { score ->
                    item {
                        val tipRes = when (score.status) {
                            FishingScoreStatus.EXCELLENT -> R.string.tip_excellent
                            FishingScoreStatus.GOOD -> R.string.tip_good
                            FishingScoreStatus.POOR -> R.string.tip_poor
                        }
                        Card(
                            colors = CardDefaults.cardColors(
                                containerColor = MaterialTheme.colorScheme.primaryContainer
                            ),
                            shape = RoundedCornerShape(16.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(
                                modifier = Modifier.padding(16.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Info,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.primary,
                                    modifier = Modifier.size(32.dp)
                                )
                                Spacer(modifier = Modifier.width(12.dp))
                                Column {
                                    Text(
                                        text = stringResource(R.string.fishing_recommendation_tip),
                                        style = MaterialTheme.typography.titleSmall,
                                        fontWeight = FontWeight.Bold,
                                        color = MaterialTheme.colorScheme.onPrimaryContainer
                                    )
                                    Spacer(modifier = Modifier.height(4.dp))
                                    Text(
                                        text = stringResource(tipRes),
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.9f)
                                    )
                                }
                            }
                        }
                    }
                }

                uiState.weather?.let { weather ->
                    item {
                        Card(
                            shape = RoundedCornerShape(16.dp),
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(modifier = Modifier.padding(16.dp)) {
                                Text(
                                    text = stringResource(R.string.card_weather_title),
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.primary
                                )
                                Spacer(modifier = Modifier.height(12.dp))

                                DetailRow(
                                    icon = Icons.Default.WbSunny,
                                    label = stringResource(R.string.temperature),
                                    value = "${weather.temperature}°C"
                                )
                                HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp))
                                DetailRow(
                                    icon = Icons.Default.WbSunny,
                                    label = stringResource(R.string.card_weather_title),
                                    value = WeatherCodeMapper.getWeatherDescription(weather.weatherCode, isIndonesian)
                                )
                                HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp))
                                DetailRow(
                                    icon = Icons.Default.Air,
                                    label = stringResource(R.string.wind_speed),
                                    value = "${stringResource(R.string.unit_kmh, weather.windSpeed.toInt())} (${weather.windDirection}°)"
                                )
                                HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp))
                                DetailRow(
                                    icon = Icons.Default.Info,
                                    label = stringResource(R.string.humidity),
                                    value = "${weather.humidity}%"
                                )
                            }
                        }
                    }
                }

                uiState.marine?.let { marine ->
                    item {
                        Card(
                            shape = RoundedCornerShape(16.dp),
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(modifier = Modifier.padding(16.dp)) {
                                Text(
                                    text = stringResource(R.string.card_marine_title),
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.secondary
                                )
                                Spacer(modifier = Modifier.height(12.dp))

                                DetailRow(
                                    icon = Icons.Default.Waves,
                                    label = stringResource(R.string.wave_height),
                                    value = stringResource(R.string.unit_meters, marine.waveHeight.toString())
                                )
                                HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp))
                                DetailRow(
                                    icon = Icons.Default.Waves,
                                    label = stringResource(R.string.sea_temperature),
                                    value = "${marine.seaTemperature}°C"
                                )
                                HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp))
                                DetailRow(
                                    icon = Icons.Default.Waves,
                                    label = stringResource(R.string.wave_period),
                                    value = stringResource(R.string.unit_seconds, marine.wavePeriod.toString())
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
private fun DetailRow(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    label: String,
    value: String
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(20.dp)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = label,
                style = MaterialTheme.typography.bodyMedium
            )
        }
        Text(
            text = value,
            style = MaterialTheme.typography.bodyMedium,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onSurface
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
