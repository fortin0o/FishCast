package com.donald.fishcast.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Place
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.filled.Thermostat
import androidx.compose.material.icons.filled.VerticalAlignBottom
import androidx.compose.material.icons.filled.Waves
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.donald.fishcast.R
import com.donald.fishcast.domain.model.Fish
import com.donald.fishcast.ui.components.GlassCard
import com.donald.fishcast.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FishDetailScreen(
    uiState: FishDetailUiState,
    isIndonesian: Boolean = true,
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val isDark = LocalIsDarkTheme.current

    Scaffold(
        modifier = modifier.fillMaxSize(),
        containerColor = MaterialTheme.colorScheme.background,
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = uiState.fish?.getName(isIndonesian) ?: stringResource(R.string.encyclopedia_title),
                        fontWeight = FontWeight.Bold,
                        style = MaterialTheme.typography.titleMedium
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Kembali",
                            tint = MaterialTheme.colorScheme.primary
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = if (isDark) DarkSurface else LightSurface
                )
            )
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
            val fish = uiState.fish
            if (fish != null) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(paddingValues)
                        .verticalScroll(rememberScrollState())
                ) {
                    // Image Banner with rounded bottom corners
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(240.dp)
                            .background(if (isDark) DarkSurfaceSubtle else LightSurfaceSubtle)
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

                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        // Header Card: Fish Name & Scientific Name
                        GlassCard(
                            modifier = Modifier.fillMaxWidth(),
                            cornerRadius = 24.dp,
                            elevation = 4.dp
                        ) {
                            Column(modifier = Modifier.padding(24.dp)) {
                                Text(
                                    text = fish.getName(isIndonesian),
                                    fontSize = 28.sp,
                                    fontWeight = FontWeight.ExtraBold,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                Text(
                                    text = fish.scientificName,
                                    fontSize = 16.sp,
                                    fontStyle = FontStyle.Italic,
                                    color = MaterialTheme.colorScheme.primary,
                                    fontWeight = FontWeight.Medium
                                )

                                Spacer(modifier = Modifier.height(16.dp))

                                Row(
                                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Surface(
                                        shape = RoundedCornerShape(8.dp),
                                        color = MaterialTheme.colorScheme.primaryContainer
                                    ) {
                                        Text(
                                            text = "Suhu: ${fish.minTemp.toInt()}-${fish.maxTemp.toInt()}°C",
                                            style = MaterialTheme.typography.labelSmall,
                                            fontWeight = FontWeight.Bold,
                                            color = MaterialTheme.colorScheme.onPrimaryContainer,
                                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp)
                                        )
                                    }

                                    Surface(
                                        shape = RoundedCornerShape(8.dp),
                                        color = CyanAccent.copy(alpha = if (isDark) 0.2f else 0.12f)
                                    ) {
                                        Text(
                                            text = "Maks Gelombang: ${fish.maxWaveHeight}m",
                                            style = MaterialTheme.typography.labelSmall,
                                            fontWeight = FontWeight.Bold,
                                            color = if (isDark) CyanAccent else BankNavyMedium,
                                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp)
                                        )
                                    }
                                }
                            }
                        }

                        // Specifications Breakdown
                        GlassCard(
                            modifier = Modifier.fillMaxWidth(),
                            cornerRadius = 24.dp,
                            elevation = 4.dp
                        ) {
                            Column(
                                modifier = Modifier.padding(24.dp),
                                verticalArrangement = Arrangement.spacedBy(16.dp)
                            ) {
                                Text(
                                    text = "SPESIFIKASI HABITAT & TEKNIK",
                                    style = MaterialTheme.typography.labelSmall,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.primary,
                                    letterSpacing = 1.sp
                                )

                                SpecItem(
                                    icon = Icons.Default.Waves,
                                    label = stringResource(R.string.habitat),
                                    value = fish.getHabitat(isIndonesian)
                                )

                                HorizontalDivider(color = if (isDark) DarkBorder else LightBorderSubtle)

                                SpecItem(
                                    icon = Icons.Default.VerticalAlignBottom,
                                    label = stringResource(R.string.depth),
                                    value = fish.depth
                                )

                                HorizontalDivider(color = if (isDark) DarkBorder else LightBorderSubtle)

                                SpecItem(
                                    icon = Icons.Default.Schedule,
                                    label = stringResource(R.string.best_time),
                                    value = fish.getBestTime(isIndonesian)
                                )

                                HorizontalDivider(color = if (isDark) DarkBorder else LightBorderSubtle)

                                SpecItem(
                                    icon = Icons.Default.Info,
                                    label = stringResource(R.string.recommended_bait),
                                    value = fish.getRecommendedBait(isIndonesian)
                                )
                            }
                        }

                        // Description Card
                        GlassCard(
                            modifier = Modifier.fillMaxWidth(),
                            cornerRadius = 24.dp,
                            elevation = 4.dp
                        ) {
                            Column(modifier = Modifier.padding(24.dp)) {
                                Text(
                                    text = stringResource(R.string.description).uppercase(),
                                    style = MaterialTheme.typography.labelSmall,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.primary,
                                    letterSpacing = 1.sp
                                )
                                Spacer(modifier = Modifier.height(16.dp))
                                Text(
                                    text = fish.getDescription(isIndonesian),
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurface,
                                    lineHeight = 24.sp
                                )
                            }
                        }

                        // Best Fishing Spots in Indonesia
                        val commonLocations = fish.getCommonLocations(isIndonesian)
                        if (commonLocations.isNotEmpty()) {
                            GlassCard(
                                modifier = Modifier.fillMaxWidth(),
                                cornerRadius = 24.dp,
                                elevation = 4.dp
                            ) {
                                Column(modifier = Modifier.padding(24.dp)) {
                                    Text(
                                        text = if (isIndonesian) "SPOT POPULER DI INDONESIA" else "TOP FISHING SPOTS IN INDONESIA",
                                        style = MaterialTheme.typography.labelSmall,
                                        fontWeight = FontWeight.Bold,
                                        color = MaterialTheme.colorScheme.primary,
                                        letterSpacing = 1.sp
                                    )
                                    Spacer(modifier = Modifier.height(16.dp))
                                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                        commonLocations.forEach { locName ->
                                            Surface(
                                                shape = RoundedCornerShape(12.dp),
                                                color = if (isDark) DarkSurfaceSubtle else LightSurfaceSubtle,
                                                border = androidx.compose.foundation.BorderStroke(
                                                    1.dp,
                                                    if (isDark) DarkBorder else LightBorder
                                                ),
                                                modifier = Modifier.fillMaxWidth()
                                            ) {
                                                Row(
                                                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp),
                                                    verticalAlignment = Alignment.CenterVertically
                                                ) {
                                                    Icon(
                                                        imageVector = Icons.Default.Place,
                                                        contentDescription = null,
                                                        tint = MaterialTheme.colorScheme.primary,
                                                        modifier = Modifier.size(18.dp)
                                                    )
                                                    Spacer(modifier = Modifier.width(12.dp))
                                                    Text(
                                                        text = locName,
                                                        style = MaterialTheme.typography.bodyMedium,
                                                        fontWeight = FontWeight.SemiBold,
                                                        color = MaterialTheme.colorScheme.onSurface
                                                    )
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(24.dp))
                    }
                }
            }
        }
    }
}

@Composable
private fun SpecItem(
    icon: ImageVector,
    label: String,
    value: String
) {
    val isDark = LocalIsDarkTheme.current

    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(40.dp)
                .clip(CircleShape)
                .background(if (isDark) DarkSurfaceSubtle else LightSurfaceSubtle),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(24.dp)
            )
        }
        Spacer(modifier = Modifier.width(16.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Text(
                text = value,
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.colorScheme.onSurface
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun FishDetailScreenPreview() {
    val sampleFish = Fish(
        id = "red_snapper",
        nameEn = "Red Snapper",
        nameId = "Kakap Merah",
        scientificName = "Lutjanus campechanus",
        habitatEn = "Coral reefs, rocky sea floors, and offshore structures",
        habitatId = "Terumbu karang, dasar laut berbatu",
        depth = "10 - 90 m",
        bestTimeEn = "Early Morning & Late Afternoon",
        bestTimeId = "Pagi Hari & Sore Hari",
        recommendedBaitEn = "Squid, Live Shrimp, Sardines",
        recommendedBaitId = "Cumi-cumi, Udang Hidup",
        descriptionEn = "Red Snapper is one of the most prized marine fish in tropical coastal waters.",
        descriptionId = "Kakap Merah merupakan salah satu ikan laut primadona di perairan tropis.",
        imageUrl = "",
        minTemp = 24.0,
        maxTemp = 31.0,
        maxWaveHeight = 1.5
    )

    FishCastTheme {
        FishDetailScreen(
            uiState = FishDetailUiState(
                isLoading = false,
                fish = sampleFish
            ),
            isIndonesian = true,
            onBackClick = {}
        )
    }
}
