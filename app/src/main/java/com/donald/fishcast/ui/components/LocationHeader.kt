package com.donald.fishcast.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.Place
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.donald.fishcast.R
import com.donald.fishcast.domain.model.LocationInfo
import com.donald.fishcast.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LocationHeader(
    selectedLocation: LocationInfo,
    onLocationSelected: (LocationInfo) -> Unit,
    isIndonesian: Boolean = true,
    isTransparentBackground: Boolean = false,
    modifier: Modifier = Modifier
) {
    var showSheet by remember { mutableStateOf(false) }
    val isDark = LocalIsDarkTheme.current

    val containerColor = if (isTransparentBackground) {
        Color.White.copy(alpha = 0.15f)
    } else {
        if (isDark) DarkSurface else LightSurface
    }

    val contentColor = if (isTransparentBackground) {
        Color.White
    } else {
        MaterialTheme.colorScheme.onSurface
    }

    val borderColor = if (isTransparentBackground) {
        Color.White.copy(alpha = 0.25f)
    } else {
        if (isDark) DarkBorder else LightBorder
    }

    Surface(
        modifier = modifier
            .fillMaxWidth()
            .shadow(
                elevation = if (isTransparentBackground) 0.dp else 2.dp,
                shape = RoundedCornerShape(16.dp)
            )
            .clip(RoundedCornerShape(16.dp)),
        color = containerColor,
        border = BorderStroke(1.dp, borderColor)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clickable { showSheet = true }
                .padding(horizontal = 16.dp, vertical = 16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.weight(1f)
            ) {
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = if (isTransparentBackground) LuxuryGold.copy(alpha = 0.2f) else MaterialTheme.colorScheme.primaryContainer,
                    modifier = Modifier.size(40.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = Icons.Default.Place,
                            contentDescription = null,
                            tint = if (isTransparentBackground) LuxuryGold else MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(24.dp)
                        )
                    }
                }

                Spacer(modifier = Modifier.width(16.dp))

                Column(modifier = Modifier.weight(1f)) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = stringResource(R.string.location_header_title).uppercase(),
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            color = if (isTransparentBackground) Color.White.copy(alpha = 0.75f) else MaterialTheme.colorScheme.onSurfaceVariant,
                            letterSpacing = 0.8.sp,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Surface(
                            shape = RoundedCornerShape(4.dp),
                            color = if (isTransparentBackground) LuxuryGold.copy(alpha = 0.25f) else MaterialTheme.colorScheme.primary.copy(alpha = 0.12f)
                        ) {
                            Text(
                                text = selectedLocation.getRegion(isIndonesian),
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.Bold,
                                color = if (isTransparentBackground) LuxuryGold else MaterialTheme.colorScheme.primary,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(2.dp))

                    Text(
                        text = selectedLocation.getName(isIndonesian),
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = contentColor,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }

            Icon(
                imageVector = Icons.Default.KeyboardArrowDown,
                contentDescription = "Pilih Lokasi",
                tint = contentColor,
                modifier = Modifier.size(24.dp)
            )
        }
    }

    if (showSheet) {
        val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
        var searchQuery by remember { mutableStateOf("") }
        val allLabel = if (isIndonesian) "Semua" else "All"
        var selectedRegion by remember(isIndonesian) { mutableStateOf(allLabel) }

        val regions = remember(isIndonesian) {
            if (isIndonesian) {
                listOf("Semua", "Jawa", "Sumatera", "Bali & Nusa Tenggara", "Kalimantan", "Sulawesi", "Maluku", "Papua")
            } else {
                listOf("All", "Java", "Sumatra", "Bali & Nusa Tenggara", "Kalimantan", "Sulawesi", "Maluku", "Papua")
            }
        }

        val filteredLocations = remember(searchQuery, selectedRegion, isIndonesian) {
            val isAll = selectedRegion == "Semua" || selectedRegion == "All"
            LocationInfo.DEFAULT_LOCATIONS.filter { loc ->
                val matchesRegion = isAll ||
                        loc.getRegion(isIndonesian).contains(selectedRegion, ignoreCase = true) ||
                        loc.getRegion(!isIndonesian).contains(selectedRegion, ignoreCase = true)
                val matchesSearch = searchQuery.isBlank() ||
                        loc.getName(isIndonesian).contains(searchQuery, ignoreCase = true) ||
                        loc.getRegion(isIndonesian).contains(searchQuery, ignoreCase = true) ||
                        loc.getDescription(isIndonesian).contains(searchQuery, ignoreCase = true) ||
                        loc.getSpotType(isIndonesian).contains(searchQuery, ignoreCase = true)
                matchesRegion && matchesSearch
            }
        }

        ModalBottomSheet(
            onDismissRequest = { showSheet = false },
            sheetState = sheetState,
            containerColor = if (isDark) DarkSurface else LightSurface,
            scrimColor = Color.Black.copy(alpha = 0.5f),
            dragHandle = {
                Box(
                    modifier = Modifier
                        .padding(vertical = 12.dp)
                        .width(48.dp)
                        .height(4.dp)
                        .clip(CircleShape)
                        .background(if (isDark) DarkBorder else LightBorder)
                )
            }
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .fillMaxHeight(0.85f)
                    .padding(horizontal = 16.dp)
            ) {
                // Header
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text(
                            text = if (isIndonesian) "SPOT MANCING INDONESIA" else "INDONESIA FISHING SPOTS",
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary,
                            letterSpacing = 1.sp
                        )
                        Text(
                            text = if (isIndonesian) "Pilih Destinasi Memancing" else "Select Fishing Destination",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }

                    IconButton(onClick = { showSheet = false }) {
                        Icon(
                            imageVector = Icons.Default.Close,
                            contentDescription = "Tutup",
                            tint = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Search Bar
                OutlinedTextField(
                    value = searchQuery,
                    onValueChange = { searchQuery = it },
                    placeholder = {
                        Text(
                            text = if (isIndonesian) "Cari nama spot, pulau, atau provinsi..." else "Search spot, island, or province...",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    },
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Default.Search,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(20.dp)
                        )
                    },
                    trailingIcon = {
                        if (searchQuery.isNotEmpty()) {
                            IconButton(onClick = { searchQuery = "" }) {
                                Icon(
                                    imageVector = Icons.Default.Close,
                                    contentDescription = "Hapus",
                                    tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                    modifier = Modifier.size(18.dp)
                                )
                            }
                        }
                    },
                    singleLine = true,
                    shape = RoundedCornerShape(16.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedContainerColor = if (isDark) DarkSurfaceSubtle else LightSurfaceSubtle,
                        unfocusedContainerColor = if (isDark) DarkSurfaceSubtle else LightSurfaceSubtle,
                        focusedBorderColor = MaterialTheme.colorScheme.primary,
                        unfocusedBorderColor = if (isDark) DarkBorder else LightBorder
                    ),
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(16.dp))

                // Region Filter Chips
                LazyRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    items(regions) { reg ->
                        val isSelected = selectedRegion == reg
                        FilterChip(
                            selected = isSelected,
                            onClick = { selectedRegion = reg },
                            label = {
                                Text(
                                    text = reg,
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

                Spacer(modifier = Modifier.height(16.dp))

                // Spot Count
                Text(
                    text = if (isIndonesian) "${filteredLocations.size} Spot Mancing Tersedia" else "${filteredLocations.size} Fishing Spots Available",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    fontWeight = FontWeight.SemiBold
                )

                Spacer(modifier = Modifier.height(8.dp))

                // Spot List
                LazyColumn(
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                    contentPadding = PaddingValues(bottom = 24.dp),
                    modifier = Modifier.fillMaxSize()
                ) {
                    items(filteredLocations, key = { it.id }) { loc ->
                        val isSelected = loc.id == selectedLocation.id

                        Surface(
                            shape = RoundedCornerShape(16.dp),
                            color = if (isSelected) {
                                MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.45f)
                            } else {
                                if (isDark) DarkSurfaceSubtle else LightSurfaceSubtle
                            },
                            border = BorderStroke(
                                width = if (isSelected) 1.5.dp else 1.dp,
                                color = if (isSelected) MaterialTheme.colorScheme.primary else if (isDark) DarkBorder else LightBorder
                            ),
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable {
                                    onLocationSelected(loc)
                                    showSheet = false
                                }
                        ) {
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(16.dp)
                            ) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.Top
                                ) {
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        modifier = Modifier.weight(1f)
                                    ) {
                                        Surface(
                                            shape = RoundedCornerShape(10.dp),
                                            color = if (isSelected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.primary.copy(alpha = 0.15f),
                                            modifier = Modifier.size(36.dp)
                                        ) {
                                            Box(contentAlignment = Alignment.Center) {
                                                Icon(
                                                    imageVector = Icons.Default.Place,
                                                    contentDescription = null,
                                                    tint = if (isSelected) Color.White else MaterialTheme.colorScheme.primary,
                                                    modifier = Modifier.size(20.dp)
                                                )
                                            }
                                        }

                                        Spacer(modifier = Modifier.width(12.dp))

                                        Column {
                                            Text(
                                                text = loc.getName(isIndonesian),
                                                style = MaterialTheme.typography.titleSmall,
                                                fontWeight = FontWeight.Bold,
                                                color = MaterialTheme.colorScheme.onSurface
                                            )
                                            Row(
                                                verticalAlignment = Alignment.CenterVertically,
                                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                                            ) {
                                                Text(
                                                    text = loc.getRegion(isIndonesian),
                                                    style = MaterialTheme.typography.labelSmall,
                                                    color = MaterialTheme.colorScheme.primary,
                                                    fontWeight = FontWeight.Bold
                                                )
                                                Text(
                                                    text = "•",
                                                    style = MaterialTheme.typography.labelSmall,
                                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                                )
                                                Text(
                                                    text = loc.getSpotType(isIndonesian),
                                                    style = MaterialTheme.typography.labelSmall,
                                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                                )
                                            }
                                        }
                                    }

                                    if (isSelected) {
                                        Surface(
                                            shape = CircleShape,
                                            color = MaterialTheme.colorScheme.primary,
                                            modifier = Modifier.size(24.dp)
                                        ) {
                                            Box(contentAlignment = Alignment.Center) {
                                                Icon(
                                                    imageVector = Icons.Default.Check,
                                                    contentDescription = "Dipilih",
                                                    tint = Color.White,
                                                    modifier = Modifier.size(16.dp)
                                                )
                                            }
                                        }
                                    }
                                }

                                Spacer(modifier = Modifier.height(8.dp))

                                Text(
                                    text = loc.getDescription(isIndonesian),
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    lineHeight = 18.sp
                                )

                                if (loc.targetFishIds.isNotEmpty()) {
                                    Spacer(modifier = Modifier.height(8.dp))
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        modifier = Modifier.fillMaxWidth()
                                    ) {
                                        Text(
                                            text = if (isIndonesian) "Ikan Khas:" else "Target Fish:",
                                            style = MaterialTheme.typography.labelSmall,
                                            fontWeight = FontWeight.Bold,
                                            color = MaterialTheme.colorScheme.primary
                                        )
                                        Spacer(modifier = Modifier.width(6.dp))
                                        Text(
                                            text = loc.targetFishIds.joinToString(", ") { id ->
                                                formatFishName(id, isIndonesian)
                                            },
                                            style = MaterialTheme.typography.labelSmall,
                                            color = MaterialTheme.colorScheme.onSurface,
                                            maxLines = 1,
                                            overflow = TextOverflow.Ellipsis
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

private fun formatFishName(id: String, isIndonesian: Boolean): String {
    return when (id) {
        "red_snapper" -> if (isIndonesian) "Kakap Merah" else "Red Snapper"
        "grouper" -> if (isIndonesian) "Kerapu" else "Grouper"
        "yellowfin_tuna" -> if (isIndonesian) "Tuna Sirip Kuning" else "Yellowfin Tuna"
        "giant_trevally" -> "Kuwe GT"
        "spanish_mackerel" -> if (isIndonesian) "Tenggiri" else "Mackerel"
        "mahi_mahi" -> if (isIndonesian) "Lemadang" else "Mahi Mahi"
        "barramundi" -> if (isIndonesian) "Kakap Putih" else "Barramundi"
        "barracuda" -> if (isIndonesian) "Barakuda" else "Barracuda"
        "skipjack_tuna" -> if (isIndonesian) "Cakalang" else "Skipjack"
        "sailfish" -> if (isIndonesian) "Layaran" else "Sailfish"
        "black_marlin" -> "Black Marlin"
        "wahoo" -> "Wahoo"
        "dogtooth_tuna" -> "Dogtooth Tuna"
        "bluefin_trevally" -> if (isIndonesian) "Kuwe Lilin" else "Bluefin GT"
        "mangrove_jack" -> if (isIndonesian) "Kakap Bakau" else "Mangrove Jack"
        "leopard_coral_trout" -> if (isIndonesian) "Kerapu Sunu" else "Coral Trout"
        "giant_grouper" -> if (isIndonesian) "Kerapu Kertang" else "Giant Grouper"
        "yellowtail_fusilier" -> if (isIndonesian) "Ekor Kuning" else "Yellowtail"
        "rabbitfish" -> if (isIndonesian) "Baronang" else "Rabbitfish"
        "talang_talang" -> if (isIndonesian) "Talang-talang" else "Queenfish"
        "black_pomfret" -> if (isIndonesian) "Bawal Hitam" else "Black Pomfret"
        "silver_pomfret" -> if (isIndonesian) "Bawal Putih" else "Silver Pomfret"
        "kawakawa" -> if (isIndonesian) "Tongkol Komo" else "Kawakawa"
        else -> id.replace("_", " ").replaceFirstChar { it.uppercase() }
    }
}

@Preview(showBackground = true)
@Composable
fun LocationHeaderPreview() {
    FishCastTheme {
        Box(modifier = Modifier.padding(16.dp)) {
            LocationHeader(
                selectedLocation = LocationInfo.DEFAULT_LOCATIONS.first(),
                onLocationSelected = {},
                isIndonesian = true
            )
        }
    }
}
