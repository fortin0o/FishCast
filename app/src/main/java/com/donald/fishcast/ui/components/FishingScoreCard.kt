package com.donald.fishcast.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.TrendingUp
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.filled.Stars
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.donald.fishcast.R
import com.donald.fishcast.domain.model.FishingScore
import com.donald.fishcast.domain.model.FishingScoreStatus
import com.donald.fishcast.domain.model.ScoreFactors
import com.donald.fishcast.ui.theme.*

@Composable
fun FishingScoreCard(
    fishingScore: FishingScore,
    modifier: Modifier = Modifier,
    isDarkTheme: Boolean = LocalIsDarkTheme.current
) {
    var expanded by remember { mutableStateOf(false) }

    val (statusTextRes, statusColor, statusBgColor) = when (fishingScore.status) {
        FishingScoreStatus.EXCELLENT -> Triple(R.string.score_excellent, ScoreExcellent, ScoreExcellentBg)
        FishingScoreStatus.GOOD -> Triple(R.string.score_good, ScoreGood, ScoreGoodBg)
        FishingScoreStatus.POOR -> Triple(R.string.score_poor, ScorePoor, ScorePoorBg)
    }

    val cardGradient = if (isDarkTheme) {
        Brush.linearGradient(
            colors = listOf(
                Color(0xFF0F1A2C),
                Color(0xFF16253D),
                Color(0xFF1D3252)
            )
        )
    } else {
        Brush.linearGradient(
            colors = listOf(
                Color(0xFF002952),
                Color(0xFF003F7D),
                Color(0xFF005AA8)
            )
        )
    }

    Card(
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = Color.Transparent),
        modifier = modifier
            .fillMaxWidth()
            .shadow(
                elevation = 8.dp,
                shape = RoundedCornerShape(24.dp),
                ambientColor = Color(0x33002952),
                spotColor = Color(0x40003F7D)
            )
            .border(
                width = 1.dp,
                color = if (isDarkTheme) Color(0x4000A3FF) else Color(0x40FFFFFF),
                shape = RoundedCornerShape(24.dp)
            )
            .background(cardGradient, shape = RoundedCornerShape(24.dp))
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(22.dp)
        ) {
            // Header Row: Card Title & Toggle
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier
                            .size(36.dp)
                            .clip(CircleShape)
                            .background(Color.White.copy(alpha = 0.15f)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.TrendingUp,
                            contentDescription = null,
                            tint = LuxuryGold,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                    Spacer(modifier = Modifier.width(12.dp))
                    Column {
                        Text(
                            text = "FISHCAST INDEX",
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.ExtraBold,
                            color = LuxuryGold,
                            letterSpacing = 1.2.sp
                        )
                        Text(
                            text = stringResource(R.string.score_title),
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                    }
                }

                Surface(
                    onClick = { expanded = !expanded },
                    shape = RoundedCornerShape(12.dp),
                    color = Color.White.copy(alpha = 0.15f),
                    contentColor = Color.White
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = if (expanded) "Tutup" else "Detail",
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Icon(
                            imageVector = if (expanded) Icons.Default.ExpandLess else Icons.Default.ExpandMore,
                            contentDescription = null,
                            modifier = Modifier.size(16.dp)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            // Center: Big Score & Status Pill
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column {
                    Row(verticalAlignment = Alignment.Bottom) {
                        Text(
                            text = "${fishingScore.score}",
                            fontSize = 48.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = Color.White,
                            lineHeight = 48.sp
                        )
                        Text(
                            text = " / 100",
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Medium,
                            color = Color.White.copy(alpha = 0.65f),
                            modifier = Modifier.padding(bottom = 6.dp, start = 4.dp)
                        )
                    }

                    // Linear Indicator
                    val progress = (fishingScore.score / 100f).coerceIn(0f, 1f)
                    Box(
                        modifier = Modifier
                            .width(140.dp)
                            .height(6.dp)
                            .clip(RoundedCornerShape(3.dp))
                            .background(Color.White.copy(alpha = 0.2f))
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxHeight()
                                .fillMaxWidth(progress)
                                .clip(RoundedCornerShape(3.dp))
                                .background(statusColor)
                        )
                    }
                }

                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = statusColor,
                    shadowElevation = 4.dp
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Default.Stars,
                            contentDescription = null,
                            tint = Color.White,
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = stringResource(statusTextRes),
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.ExtraBold,
                            color = Color.White,
                            letterSpacing = 0.3.sp
                        )
                    }
                }
            }

            // Expandable Factor Breakdown (Executive Banking Breakdown style)
            AnimatedVisibility(
                visible = expanded,
                enter = fadeIn() + expandVertically(),
                exit = fadeOut() + shrinkVertically()
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 18.dp)
                        .clip(RoundedCornerShape(16.dp))
                        .background(Color.Black.copy(alpha = 0.25f))
                        .padding(16.dp)
                ) {
                    Text(
                        text = stringResource(R.string.score_breakdown).uppercase(),
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.Bold,
                        color = LuxuryGold,
                        letterSpacing = 1.sp
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    ScoreFactorBar(
                        label = "Kecepatan Angin (<15 km/j)",
                        score = fishingScore.factors.windScore,
                        maxScore = 30
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    ScoreFactorBar(
                        label = "Tinggi Gelombang (<1.0 m)",
                        score = fishingScore.factors.waveScore,
                        maxScore = 30
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    ScoreFactorBar(
                        label = "Kondisi Cuaca Cerah",
                        score = fishingScore.factors.weatherScore,
                        maxScore = 20
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    ScoreFactorBar(
                        label = "Suhu Optimal (25-30°C)",
                        score = fishingScore.factors.tempScore,
                        maxScore = 20
                    )
                }
            }
        }
    }
}

@Composable
private fun ScoreFactorBar(
    label: String,
    score: Int,
    maxScore: Int
) {
    Column(modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = label,
                style = MaterialTheme.typography.bodySmall,
                color = Color.White.copy(alpha = 0.9f)
            )
            Text(
                text = "+$score / $maxScore",
                style = MaterialTheme.typography.labelSmall,
                fontWeight = FontWeight.Bold,
                color = if (score > 0) ScoreExcellent else Color.White.copy(alpha = 0.5f)
            )
        }
        Spacer(modifier = Modifier.height(4.dp))
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(4.dp)
                .clip(RoundedCornerShape(2.dp))
                .background(Color.White.copy(alpha = 0.15f))
        ) {
            val fraction = if (maxScore > 0) (score.toFloat() / maxScore).coerceIn(0f, 1f) else 0f
            Box(
                modifier = Modifier
                    .fillMaxHeight()
                    .fillMaxWidth(fraction)
                    .clip(RoundedCornerShape(2.dp))
                    .background(if (score > 0) ScoreExcellent else Color.Transparent)
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun FishingScoreCardPreview() {
    val sampleScore = FishingScore(
        score = 85,
        status = FishingScoreStatus.GOOD,
        factors = ScoreFactors(30, 30, 20, 5)
    )

    FishCastTheme {
        Box(modifier = Modifier.padding(16.dp)) {
            FishingScoreCard(fishingScore = sampleScore)
        }
    }
}
