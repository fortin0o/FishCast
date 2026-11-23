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
import androidx.compose.ui.unit.dp
import com.donald.fishcast.R
import com.donald.fishcast.domain.model.LocationInfo
import com.donald.fishcast.ui.components.*

@Composable
fun HomeScreen(
    uiState: HomeUiState,
    isIndonesian: Boolean = false,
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
                    // Offline / Error Notice if any
                    uiState.errorMessage?.let { error ->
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
                                        text = error,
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

                    // Fishing Score Card
                    uiState.fishingScore?.let { score ->
                        item {
                            FishingScoreCard(fishingScore = score)
                        }
                    }

                    // Weather & Marine Cards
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

                    // Recommended Fish Section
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
