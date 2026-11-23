package com.donald.fishcast.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.donald.fishcast.R
import com.donald.fishcast.domain.model.Fish
import com.donald.fishcast.ui.components.FishCard
import com.donald.fishcast.ui.theme.FishCastTheme

@Composable
fun FishEncyclopediaScreen(
    uiState: FishEncyclopediaUiState,
    isIndonesian: Boolean = false,
    onSearchQueryChanged: (String) -> Unit,
    onFishClick: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    Scaffold(
        modifier = modifier.fillMaxSize(),
        topBar = {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = stringResource(R.string.encyclopedia_title),
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )
                Spacer(modifier = Modifier.height(12.dp))
                OutlinedTextField(
                    value = uiState.searchQuery,
                    onValueChange = onSearchQueryChanged,
                    placeholder = { Text(text = stringResource(R.string.search_fish_hint)) },
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Default.Search,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary
                        )
                    },
                    trailingIcon = {
                        if (uiState.searchQuery.isNotEmpty()) {
                            IconButton(onClick = { onSearchQueryChanged("") }) {
                                Icon(
                                    imageVector = Icons.Default.Close,
                                    contentDescription = "Clear search"
                                )
                            }
                        }
                    },
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true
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
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(
                    items = uiState.filteredFish,
                    key = { it.id }
                ) { fish ->
                    FishCard(
                        fish = fish,
                        isIndonesian = isIndonesian,
                        onClick = { onFishClick(fish.id) }
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun FishEncyclopediaScreenPreview() {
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
            bestTimeId = "Pagi",
            recommendedBaitEn = "Squid",
            recommendedBaitId = "Cumi",
            descriptionEn = "Prized reef fish.",
            descriptionId = "Ikan karang primadona.",
            imageUrl = "",
            minTemp = 24.0,
            maxTemp = 31.0,
            maxWaveHeight = 1.5
        ),
        Fish(
            id = "grouper",
            nameEn = "Grouper",
            nameId = "Kerapu",
            scientificName = "Epinephelinae",
            habitatEn = "Deep Reefs",
            habitatId = "Karang Dalam",
            depth = "15 - 120 m",
            bestTimeEn = "Morning",
            bestTimeId = "Pagi",
            recommendedBaitEn = "Live Fish",
            recommendedBaitId = "Ikan Hidup",
            descriptionEn = "Heavy bottom predator.",
            descriptionId = "Predator dasar laut.",
            imageUrl = "",
            minTemp = 23.0,
            maxTemp = 30.0,
            maxWaveHeight = 1.2
        )
    )

    FishCastTheme {
        FishEncyclopediaScreen(
            uiState = FishEncyclopediaUiState(
                isLoading = false,
                allFish = sampleFish,
                filteredFish = sampleFish
            ),
            isIndonesian = false,
            onSearchQueryChanged = {},
            onFishClick = {}
        )
    }
}
