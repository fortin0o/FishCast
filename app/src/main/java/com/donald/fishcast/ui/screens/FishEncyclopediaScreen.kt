package com.donald.fishcast.ui.screens

import android.content.res.Configuration
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.SearchOff
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.donald.fishcast.R
import com.donald.fishcast.domain.model.Fish
import com.donald.fishcast.ui.components.FishCard
import com.donald.fishcast.ui.theme.*

@Composable
fun FishEncyclopediaScreen(
    uiState: FishEncyclopediaUiState,
    isIndonesian: Boolean = true,
    onSearchQueryChanged: (String) -> Unit,
    onFishClick: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val isDark = LocalIsDarkTheme.current
    val configuration = LocalConfiguration.current
    val isLandscape = configuration.orientation == Configuration.ORIENTATION_LANDSCAPE
    val allLabel = if (isIndonesian) "Semua" else "All"
    val reefLabel = if (isIndonesian) "Karang & Tubiran" else "Coral & Reef"
    val pelagicLabel = if (isIndonesian) "Pelagis Samudra" else "Open Pelagic"
    val estuaryLabel = if (isIndonesian) "Muara & Bakau" else "Estuary & Mangrove"
    val coastalLabel = if (isIndonesian) "Pesisir Dangkal" else "Shallow Coastal"

    var selectedCategory by remember(isIndonesian) { mutableStateOf(allLabel) }

    val categories = remember(isIndonesian) {
        listOf(allLabel, reefLabel, pelagicLabel, estuaryLabel, coastalLabel)
    }

    val displayedFish = remember(uiState.filteredFish, selectedCategory, isIndonesian) {
        if (selectedCategory == allLabel) {
            uiState.filteredFish
        } else {
            uiState.filteredFish.filter { fish ->
                val hab = fish.getHabitat(isIndonesian).lowercase()
                when (selectedCategory) {
                    reefLabel -> hab.contains("karang") || hab.contains("batu") || hab.contains("tubiran") || hab.contains("reef")
                    pelagicLabel -> hab.contains("pelagis") || hab.contains("samudra") || hab.contains("lepas") || hab.contains("palung") || hab.contains("rumpon") || hab.contains("pelagic") || hab.contains("ocean")
                    estuaryLabel -> hab.contains("muara") || hab.contains("mangrove") || hab.contains("bakau") || hab.contains("payau") || hab.contains("estuar")
                    coastalLabel -> hab.contains("pantai") || hab.contains("dangkal") || hab.contains("pesisir") || hab.contains("lamun") || hab.contains("coastal")
                    else -> true
                }
            }
        }
    }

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
                    if (isLandscape) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(modifier = Modifier.weight(0.38f)) {
                                Text(
                                    text = if (isIndonesian) "KATALOG SPESIES" else "SPECIES CATALOG",
                                    style = MaterialTheme.typography.labelSmall,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.primary,
                                    letterSpacing = 1.sp
                                )
                                Text(
                                    text = stringResource(R.string.encyclopedia_title),
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                            }

                            Spacer(modifier = Modifier.width(16.dp))

                            Box(modifier = Modifier.weight(0.62f)) {
                                OutlinedTextField(
                                    value = uiState.searchQuery,
                                    onValueChange = onSearchQueryChanged,
                                    placeholder = {
                                        Text(
                                            text = stringResource(R.string.search_fish_hint),
                                            style = MaterialTheme.typography.bodyMedium,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    },
                                    leadingIcon = {
                                        Icon(
                                            imageVector = Icons.Default.Search,
                                            contentDescription = null,
                                            tint = MaterialTheme.colorScheme.primary,
                                            modifier = Modifier.size(24.dp)
                                        )
                                    },
                                    trailingIcon = {
                                        if (uiState.searchQuery.isNotEmpty()) {
                                            IconButton(onClick = { onSearchQueryChanged("") }) {
                                                Icon(
                                                    imageVector = Icons.Default.Close,
                                                    contentDescription = "Hapus pencarian",
                                                    tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                                    modifier = Modifier.size(20.dp)
                                                )
                                            }
                                        }
                                    },
                                    shape = RoundedCornerShape(16.dp),
                                    colors = OutlinedTextFieldDefaults.colors(
                                        focusedContainerColor = if (isDark) DarkSurfaceSubtle else LightSurfaceSubtle,
                                        unfocusedContainerColor = if (isDark) DarkSurfaceSubtle else LightSurfaceSubtle,
                                        focusedBorderColor = MaterialTheme.colorScheme.primary,
                                        unfocusedBorderColor = if (isDark) DarkBorder else LightBorder
                                    ),
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .shadow(1.dp, RoundedCornerShape(16.dp)),
                                    singleLine = true
                                )
                            }
                        }
                    } else {
                        Text(
                            text = if (isIndonesian) "KATALOG SPESIES NUSANTARA" else "INDONESIAN FISH SPECIES CATALOG",
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary,
                            letterSpacing = 1.sp
                        )
                        Text(
                            text = stringResource(R.string.encyclopedia_title),
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurface
                        )

                        Spacer(modifier = Modifier.height(16.dp))

                        OutlinedTextField(
                            value = uiState.searchQuery,
                            onValueChange = onSearchQueryChanged,
                            placeholder = {
                                Text(
                                    text = stringResource(R.string.search_fish_hint),
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            },
                            leadingIcon = {
                                Icon(
                                    imageVector = Icons.Default.Search,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.primary,
                                    modifier = Modifier.size(24.dp)
                                )
                            },
                            trailingIcon = {
                                if (uiState.searchQuery.isNotEmpty()) {
                                    IconButton(onClick = { onSearchQueryChanged("") }) {
                                        Icon(
                                            imageVector = Icons.Default.Close,
                                            contentDescription = "Hapus pencarian",
                                            tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                            modifier = Modifier.size(20.dp)
                                        )
                                    }
                                }
                            },
                            shape = RoundedCornerShape(16.dp),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedContainerColor = if (isDark) DarkSurfaceSubtle else LightSurfaceSubtle,
                                unfocusedContainerColor = if (isDark) DarkSurfaceSubtle else LightSurfaceSubtle,
                                focusedBorderColor = MaterialTheme.colorScheme.primary,
                                unfocusedBorderColor = if (isDark) DarkBorder else LightBorder
                            ),
                            modifier = Modifier
                                .fillMaxWidth()
                                .shadow(1.dp, RoundedCornerShape(16.dp)),
                            singleLine = true
                        )
                    }

                    Spacer(modifier = Modifier.height(if (isLandscape) 8.dp else 12.dp))

                    // Category Filter Chips
                    LazyRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        items(categories) { cat ->
                            val isSelected = selectedCategory == cat
                            FilterChip(
                                selected = isSelected,
                                onClick = { selectedCategory = cat },
                                label = {
                                    Text(
                                        text = cat,
                                        style = MaterialTheme.typography.labelSmall,
                                        fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium
                                    )
                                },
                                shape = RoundedCornerShape(8.dp),
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = MaterialTheme.colorScheme.primary,
                                    selectedLabelColor = Color.White,
                                    containerColor = if (isDark) DarkSurfaceSubtle else LightSurfaceSubtle,
                                    labelColor = MaterialTheme.colorScheme.onSurface
                                ),
                                border = FilterChipDefaults.filterChipBorder(
                                    enabled = true,
                                    selected = isSelected,
                                    borderColor = if (isSelected) Color.Transparent else if (isDark) DarkBorder else LightBorder
                                )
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
            if (displayedFish.isEmpty()) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(paddingValues),
                    contentAlignment = Alignment.Center
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Box(
                            modifier = Modifier
                                .size(64.dp)
                                .clip(CircleShape)
                                .background(if (isDark) DarkSurfaceSubtle else LightSurfaceSubtle),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.SearchOff,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.size(32.dp)
                            )
                        }
                        Spacer(modifier = Modifier.height(16.dp))
                        Text(
                            text = if (isIndonesian) "Ikan tidak ditemukan" else "No fish found",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = if (isIndonesian) "Coba cari dengan kata kunci lain atau ganti kategori" else "Try searching with different keywords or category",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            } else {
                LazyVerticalGrid(
                    columns = if (isLandscape) GridCells.Fixed(2) else GridCells.Fixed(1),
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(paddingValues),
                    contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 16.dp, bottom = if (isLandscape) 24.dp else 108.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    // Summary Info Banner spans all columns
                    item(span = { GridItemSpan(maxLineSpan) }) {
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.4f),
                            border = androidx.compose.foundation.BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.2f)),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Info,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.primary,
                                    modifier = Modifier.size(20.dp)
                                )
                                Spacer(modifier = Modifier.width(12.dp))
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = if (isIndonesian) "${displayedFish.size} Spesies Tersedia di Katalog" else "${displayedFish.size} Species Available in Catalog",
                                        style = MaterialTheme.typography.titleSmall,
                                        fontWeight = FontWeight.Bold,
                                        color = MaterialTheme.colorScheme.onSurface,
                                        maxLines = 1,
                                        overflow = androidx.compose.ui.text.style.TextOverflow.Ellipsis
                                    )
                                    Text(
                                        text = if (isIndonesian) "Meliputi 38 Spot Pemancingan di Seluruh Nusantara" else "Covers 38 Fishing Spots across Indonesia",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                                        fontSize = 11.sp,
                                        maxLines = 1,
                                        overflow = androidx.compose.ui.text.style.TextOverflow.Ellipsis
                                    )
                                }
                            }
                        }
                    }

                    items(displayedFish, key = { it.id }) { fish ->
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
}

@Preview(showBackground = true)
@Composable
fun FishEncyclopediaScreenPreview() {
    val sampleList = listOf(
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
            maxWaveHeight = 1.5,
            commonLocationsEn = listOf("Seribu", "Karimunjawa"),
            commonLocationsId = listOf("Kepulauan Seribu", "Karimunjawa")
        )
    )

    FishCastTheme {
        FishEncyclopediaScreen(
            uiState = FishEncyclopediaUiState(
                isLoading = false,
                allFish = sampleList,
                filteredFish = sampleList
            ),
            isIndonesian = true,
            onSearchQueryChanged = {},
            onFishClick = {}
        )
    }
}
