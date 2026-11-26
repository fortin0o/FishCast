package com.donald.fishcast.ui.screens

import android.content.res.Configuration
import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.donald.fishcast.R
import com.donald.fishcast.domain.model.Fish
import com.donald.fishcast.domain.model.FishGuideHelper
import com.donald.fishcast.domain.model.FishGuideInfo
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
    val configuration = LocalConfiguration.current
    val isLandscape = configuration.orientation == Configuration.ORIENTATION_LANDSCAPE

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
                val guideInfo = remember(fish.id) { FishGuideHelper.getGuideInfo(fish.id) }

                if (isLandscape) {
                    Row(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(paddingValues)
                            .padding(horizontal = 16.dp, vertical = 12.dp),
                        horizontalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        // Left Column (Hero Image & Core Badges/Header)
                        Column(
                            modifier = Modifier
                                .weight(0.42f)
                                .fillMaxHeight()
                                .verticalScroll(rememberScrollState()),
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            HeroImageBanner(
                                fish = fish,
                                isIndonesian = isIndonesian,
                                isDark = isDark,
                                height = 180.dp,
                                isRounded = true
                            )

                            FishHeaderCard(
                                fish = fish,
                                isIndonesian = isIndonesian,
                                isDark = isDark
                            )
                        }

                        // Right Column (All detailed fishing guides, gear, baits, habitats)
                        Column(
                            modifier = Modifier
                                .weight(0.58f)
                                .fillMaxHeight()
                                .verticalScroll(rememberScrollState()),
                            verticalArrangement = Arrangement.spacedBy(16.dp)
                        ) {
                            FishDetailsContent(
                                fish = fish,
                                guideInfo = guideInfo,
                                isIndonesian = isIndonesian,
                                isDark = isDark
                            )
                            Spacer(modifier = Modifier.height(16.dp))
                        }
                    }
                } else {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(paddingValues)
                            .verticalScroll(rememberScrollState())
                    ) {
                        HeroImageBanner(
                            fish = fish,
                            isIndonesian = isIndonesian,
                            isDark = isDark,
                            height = 260.dp,
                            isRounded = false
                        )

                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(16.dp)
                        ) {
                            FishHeaderCard(
                                fish = fish,
                                isIndonesian = isIndonesian,
                                isDark = isDark
                            )

                            FishDetailsContent(
                                fish = fish,
                                guideInfo = guideInfo,
                                isIndonesian = isIndonesian,
                                isDark = isDark
                            )

                            Spacer(modifier = Modifier.height(24.dp))
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun HeroImageBanner(
    fish: Fish,
    isIndonesian: Boolean,
    isDark: Boolean,
    height: Dp,
    isRounded: Boolean
) {
    val shape = if (isRounded) RoundedCornerShape(20.dp) else RoundedCornerShape(0.dp)
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(height)
            .clip(shape)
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

        // Bottom gradient shadow for readable text overlay
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(110.dp)
                .align(Alignment.BottomCenter)
                .background(
                    Brush.verticalGradient(
                        colors = listOf(Color.Transparent, Color.Black.copy(alpha = 0.75f))
                    )
                )
        )

        // Floating badges inside image
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .align(Alignment.BottomStart)
                .padding(14.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.Bottom
        ) {
            Surface(
                shape = RoundedCornerShape(8.dp),
                color = LuxuryGold
            ) {
                Text(
                    text = if (isIndonesian) "Target Populer" else "Popular Target",
                    style = MaterialTheme.typography.labelSmall,
                    fontWeight = FontWeight.Bold,
                    color = Color.Black,
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                )
            }

            Surface(
                shape = RoundedCornerShape(8.dp),
                color = Color.Black.copy(alpha = 0.6f),
                border = androidx.compose.foundation.BorderStroke(1.dp, Color.White.copy(alpha = 0.3f))
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.VerticalAlignBottom,
                        contentDescription = null,
                        tint = if (isDark) MarineTealDark else CyanAccent,
                        modifier = Modifier.size(14.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = fish.depth,
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                }
            }
        }
    }
}

@Composable
private fun FishHeaderCard(
    fish: Fish,
    isIndonesian: Boolean,
    isDark: Boolean
) {
    GlassCard(
        modifier = Modifier.fillMaxWidth(),
        cornerRadius = 24.dp,
        elevation = 4.dp
    ) {
        Column(modifier = Modifier.padding(20.dp)) {
            Text(
                text = fish.getName(isIndonesian),
                fontSize = 24.sp,
                fontWeight = FontWeight.ExtraBold,
                color = MaterialTheme.colorScheme.onSurface
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = fish.scientificName,
                fontSize = 14.sp,
                fontStyle = FontStyle.Italic,
                color = MaterialTheme.colorScheme.primary,
                fontWeight = FontWeight.Medium
            )

            Spacer(modifier = Modifier.height(14.dp))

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
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                    )
                }

                Surface(
                    shape = RoundedCornerShape(8.dp),
                    color = if (isDark) MarineTealDark.copy(alpha = 0.15f) else CyanAccent.copy(alpha = 0.12f)
                ) {
                    Text(
                        text = "Maks Ombak: ${fish.maxWaveHeight}m",
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.Bold,
                        color = if (isDark) MarineTealDark else BankNavyMedium,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                    )
                }
            }
        }
    }
}

@Composable
private fun FishDetailsContent(
    fish: Fish,
    guideInfo: FishGuideInfo,
    isIndonesian: Boolean,
    isDark: Boolean
) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {

                        // Fight Power & Aggressiveness Rating Card (New)
                        GlassCard(
                            modifier = Modifier.fillMaxWidth(),
                            cornerRadius = 24.dp,
                            elevation = 4.dp
                        ) {
                            Column(modifier = Modifier.padding(24.dp)) {
                                Text(
                                    text = if (isIndonesian) "KARAKTERISTIK TARIKAN & DAYA TARIK" else "FIGHT POWER & AGGRESSIVENESS",
                                    style = MaterialTheme.typography.labelSmall,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.primary,
                                    letterSpacing = 1.sp
                                )

                                Spacer(modifier = Modifier.height(16.dp))

                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(
                                            text = if (isIndonesian) "Daya Tarik Melawan Kail" else "Fight Power",
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                                            maxLines = 1,
                                            overflow = TextOverflow.Ellipsis
                                        )
                                        Row(
                                            verticalAlignment = Alignment.CenterVertically,
                                            modifier = Modifier.padding(top = 4.dp)
                                        ) {
                                            repeat(5) { index ->
                                                Icon(
                                                    imageVector = Icons.Default.Star,
                                                    contentDescription = null,
                                                    tint = if (index < guideInfo.fightPower) LuxuryGold else MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.25f),
                                                    modifier = Modifier.size(18.dp)
                                                )
                                            }
                                            Spacer(modifier = Modifier.width(6.dp))
                                            Text(
                                                text = "${guideInfo.fightPower}/5",
                                                style = MaterialTheme.typography.titleSmall,
                                                fontWeight = FontWeight.Bold,
                                                color = LuxuryGold
                                            )
                                        }
                                    }

                                    Spacer(modifier = Modifier.width(8.dp))

                                    Surface(
                                        shape = RoundedCornerShape(8.dp),
                                        color = if (isDark) DarkSurfaceSubtle else LightSurfaceSubtle,
                                        border = androidx.compose.foundation.BorderStroke(1.dp, if (isDark) DarkBorder else LightBorder)
                                    ) {
                                        Column(
                                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                                            horizontalAlignment = Alignment.End
                                        ) {
                                            Text(
                                                text = if (isIndonesian) "Tingkat Keahlian" else "Difficulty",
                                                style = MaterialTheme.typography.labelSmall,
                                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                                fontSize = 10.sp,
                                                maxLines = 1
                                            )
                                            Text(
                                                text = guideInfo.getDifficulty(isIndonesian),
                                                style = MaterialTheme.typography.labelSmall,
                                                fontWeight = FontWeight.Bold,
                                                color = MaterialTheme.colorScheme.primary,
                                                maxLines = 1,
                                                overflow = TextOverflow.Ellipsis
                                            )
                                        }
                                    }
                                }

                                Spacer(modifier = Modifier.height(12.dp))

                                Surface(
                                    shape = RoundedCornerShape(12.dp),
                                    color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.35f),
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Row(
                                        modifier = Modifier.padding(12.dp),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Icon(
                                            imageVector = Icons.Default.Bolt,
                                            contentDescription = null,
                                            tint = LuxuryGold,
                                            modifier = Modifier.size(18.dp)
                                        )
                                        Spacer(modifier = Modifier.width(8.dp))
                                        Text(
                                            text = guideInfo.getAggressiveness(isIndonesian),
                                            style = MaterialTheme.typography.bodySmall,
                                            fontWeight = FontWeight.SemiBold,
                                            color = MaterialTheme.colorScheme.onSurface,
                                            maxLines = 1,
                                            overflow = TextOverflow.Ellipsis,
                                            modifier = Modifier.weight(1f)
                                        )
                                    }
                                }
                            }
                        }

                        // Tackle & Technique Guide Card (New)
                        GlassCard(
                            modifier = Modifier.fillMaxWidth(),
                            cornerRadius = 24.dp,
                            elevation = 4.dp
                        ) {
                            Column(modifier = Modifier.padding(24.dp)) {
                                Text(
                                    text = if (isIndonesian) "PANDUAN TEKNIK & PIRANTI PANCING" else "TECHNIQUE & TACKLE GUIDE",
                                    style = MaterialTheme.typography.labelSmall,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.primary,
                                    letterSpacing = 1.sp
                                )

                                Spacer(modifier = Modifier.height(16.dp))

                                // Technique Chips (Horizontally Scrollable so they never overflow outside the card)
                                Text(
                                    text = if (isIndonesian) "Teknik Pancing yang Efektif:" else "Effective Techniques:",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    fontWeight = FontWeight.Bold
                                )
                                Spacer(modifier = Modifier.height(8.dp))
                                Row(
                                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .horizontalScroll(rememberScrollState())
                                ) {
                                    guideInfo.getTechniques(isIndonesian).forEach { tech ->
                                        Surface(
                                            shape = RoundedCornerShape(8.dp),
                                            color = MaterialTheme.colorScheme.primary.copy(alpha = 0.12f),
                                            border = androidx.compose.foundation.BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.25f))
                                        ) {
                                            Text(
                                                text = tech,
                                                style = MaterialTheme.typography.labelSmall,
                                                fontWeight = FontWeight.Bold,
                                                color = MaterialTheme.colorScheme.primary,
                                                maxLines = 1,
                                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                                            )
                                        }
                                    }
                                }

                                Spacer(modifier = Modifier.height(16.dp))
                                HorizontalDivider(color = if (isDark) DarkBorder else LightBorderSubtle)
                                Spacer(modifier = Modifier.height(16.dp))

                                // Recommended Tackle Setup
                                SpecItem(
                                    icon = Icons.Default.Tune,
                                    label = if (isIndonesian) "Setup Joran, Reel & Senar" else "Recommended Rod, Reel & Line",
                                    value = guideInfo.getRecommendedTackle(isIndonesian)
                                )

                                Spacer(modifier = Modifier.height(12.dp))
                                HorizontalDivider(color = if (isDark) DarkBorder else LightBorderSubtle)
                                Spacer(modifier = Modifier.height(12.dp))

                                // Recommended Bait
                                SpecItem(
                                    icon = Icons.Default.Info,
                                    label = stringResource(R.string.recommended_bait),
                                    value = fish.getRecommendedBait(isIndonesian)
                                )

                                Spacer(modifier = Modifier.height(12.dp))
                                HorizontalDivider(color = if (isDark) DarkBorder else LightBorderSubtle)
                                Spacer(modifier = Modifier.height(12.dp))

                                // Best Season
                                SpecItem(
                                    icon = Icons.Default.CalendarMonth,
                                    label = if (isIndonesian) "Musim Terbaik di Indonesia" else "Best Season in Indonesia",
                                    value = guideInfo.getSeason(isIndonesian)
                                )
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
                                    text = if (isIndonesian) "SPESIFIKASI HABITAT & LINGKUNGAN" else "HABITAT & ENVIRONMENT SPECS",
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
                                    icon = Icons.Default.Restaurant,
                                    label = if (isIndonesian) "Nilai Kuliner & Olahraga" else "Culinary & Sport Value",
                                    value = guideInfo.getCulinaryRating(isIndonesian)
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

                        // Angler Pro Tips Card (New)
                        GlassCard(
                            modifier = Modifier.fillMaxWidth(),
                            cornerRadius = 24.dp,
                            elevation = 4.dp
                        ) {
                            Column(modifier = Modifier.padding(24.dp)) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(
                                        imageVector = Icons.Default.Lightbulb,
                                        contentDescription = null,
                                        tint = LuxuryGold,
                                        modifier = Modifier.size(20.dp)
                                    )
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Text(
                                        text = if (isIndonesian) "TIPS & TRIK PEMANCING PROFESIONAL" else "ANGLER PRO TIPS",
                                        style = MaterialTheme.typography.labelSmall,
                                        fontWeight = FontWeight.Bold,
                                        color = MaterialTheme.colorScheme.primary,
                                        letterSpacing = 1.sp
                                    )
                                }

                                Spacer(modifier = Modifier.height(16.dp))

                                guideInfo.getProTips(isIndonesian).forEachIndexed { index, tip ->
                                    Row(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(vertical = 4.dp),
                                        verticalAlignment = Alignment.Top
                                    ) {
                                        Surface(
                                            shape = CircleShape,
                                            color = LuxuryGold.copy(alpha = 0.2f),
                                            modifier = Modifier.size(22.dp)
                                        ) {
                                            Box(contentAlignment = Alignment.Center) {
                                                Text(
                                                    text = "${index + 1}",
                                                    style = MaterialTheme.typography.labelSmall,
                                                    fontWeight = FontWeight.Bold,
                                                    color = LuxuryGold,
                                                    fontSize = 11.sp
                                                )
                                            }
                                        }
                                        Spacer(modifier = Modifier.width(12.dp))
                                        Text(
                                            text = tip,
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.onSurface,
                                            lineHeight = 20.sp,
                                            modifier = Modifier.weight(1f)
                                        )
                                    }
                                }
                            }
                        }

                        // Best Fishing Spots in Indonesia Card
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

                        Spacer(modifier = Modifier.height(8.dp))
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
        verticalAlignment = Alignment.Top
    ) {
        Surface(
            shape = RoundedCornerShape(10.dp),
            color = if (isDark) DarkSurfaceSubtle else LightSurfaceSubtle,
            modifier = Modifier.size(36.dp)
        ) {
            Box(contentAlignment = Alignment.Center) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(18.dp)
                )
            }
        }

        Spacer(modifier = Modifier.width(16.dp))

        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = label.uppercase(),
                style = MaterialTheme.typography.labelSmall,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary,
                letterSpacing = 0.5.sp,
                fontSize = 11.sp
            )
            Spacer(modifier = Modifier.height(2.dp))
            Text(
                text = value,
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.colorScheme.onSurface,
                lineHeight = 20.sp
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun FishDetailScreenPreview() {
    val sampleFish = Fish(
        id = "giant_trevally",
        nameEn = "Giant Trevally",
        nameId = "Kuwe Gerong (GT)",
        scientificName = "Caranx ignobilis",
        habitatEn = "Reef Edges",
        habitatId = "Pinggiran Karang & Selat",
        depth = "2 - 50 m",
        bestTimeEn = "High Tide & Early Morning",
        bestTimeId = "Saat Pasang & Pagi Buta",
        recommendedBaitEn = "Popper, Stickbait",
        recommendedBaitId = "Popper, Stickbait",
        descriptionEn = "Apex reef predator with immense power.",
        descriptionId = "Raja predator karang nusantara bertenaga dahsyat.",
        imageUrl = "",
        minTemp = 25.0,
        maxTemp = 32.0,
        maxWaveHeight = 1.8,
        commonLocationsEn = listOf("Labuan Bajo", "Raja Ampat"),
        commonLocationsId = listOf("Labuan Bajo Komodo", "Raja Ampat")
    )

    FishCastTheme {
        FishDetailScreen(
            uiState = FishDetailUiState(isLoading = false, fish = sampleFish),
            onBackClick = {}
        )
    }
}
