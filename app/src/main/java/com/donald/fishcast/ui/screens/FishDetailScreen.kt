package com.donald.fishcast.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Waves
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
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
import com.donald.fishcast.ui.theme.FishCastTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FishDetailScreen(
    uiState: FishDetailUiState,
    isIndonesian: Boolean = false,
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Scaffold(
        modifier = modifier.fillMaxSize(),
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = uiState.fish?.getName(isIndonesian) ?: stringResource(R.string.encyclopedia_title),
                        fontWeight = FontWeight.Bold
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back"
                        )
                    }
                }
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
                CircularProgressIndicator()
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
                    AsyncImage(
                        model = fish.imageUrl,
                        contentDescription = fish.getName(isIndonesian),
                        contentScale = ContentScale.Crop,
                        placeholder = painterResource(id = R.drawable.ic_launcher_foreground),
                        error = painterResource(id = R.drawable.ic_launcher_foreground),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(240.dp)
                    )

                    Column(modifier = Modifier.padding(20.dp)) {
                        Text(
                            text = fish.getName(isIndonesian),
                            fontSize = 28.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = MaterialTheme.colorScheme.primary
                        )

                        Text(
                            text = fish.scientificName,
                            fontSize = 16.sp,
                            fontStyle = FontStyle.Italic,
                            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f)
                        )

                        Spacer(modifier = Modifier.height(20.dp))

                        InfoRow(
                            icon = Icons.Default.Waves,
                            label = stringResource(R.string.habitat),
                            value = fish.getHabitat(isIndonesian)
                        )

                        Spacer(modifier = Modifier.height(12.dp))

                        InfoRow(
                            icon = Icons.Default.Info,
                            label = stringResource(R.string.depth),
                            value = fish.depth
                        )

                        Spacer(modifier = Modifier.height(12.dp))

                        InfoRow(
                            icon = Icons.Default.Info,
                            label = stringResource(R.string.best_time),
                            value = fish.getBestTime(isIndonesian)
                        )

                        Spacer(modifier = Modifier.height(12.dp))

                        InfoRow(
                            icon = Icons.Default.Info,
                            label = stringResource(R.string.recommended_bait),
                            value = fish.getRecommendedBait(isIndonesian)
                        )

                        Spacer(modifier = Modifier.height(24.dp))

                        Card(
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
                            shape = RoundedCornerShape(16.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(modifier = Modifier.padding(16.dp)) {
                                Text(
                                    text = stringResource(R.string.description),
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.primary
                                )
                                Spacer(modifier = Modifier.height(8.dp))
                                Text(
                                    text = fish.getDescription(isIndonesian),
                                    style = MaterialTheme.typography.bodyMedium,
                                    lineHeight = 22.sp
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
private fun InfoRow(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    label: String,
    value: String
) {
    Card(
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.5f)),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(22.dp)
            )
            Spacer(modifier = Modifier.width(10.dp))
            Column {
                Text(
                    text = label,
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.7f)
                )
                Text(
                    text = value,
                    style = MaterialTheme.typography.bodyMedium,
                    fontWeight = FontWeight.SemiBold,
                    color = MaterialTheme.colorScheme.onPrimaryContainer
                )
            }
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
        descriptionEn = "Red Snapper is one of the most prized marine fish in tropical coastal waters. Known for its distinct reddish color and strong fight, it thrives in warm, reef-rich waters with moderate current.",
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
            isIndonesian = false,
            onBackClick = {}
        )
    }
}
