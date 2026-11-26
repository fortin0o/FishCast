package com.donald.fishcast.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.TrendingUp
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
import androidx.compose.ui.text.style.TextOverflow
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
    isDarkTheme: Boolean = LocalIsDarkTheme.current,
    isIndonesian: Boolean = true
) {
    var expanded by remember { mutableStateOf(false) }

    val (statusLabel, statusColor) = when (fishingScore.status) {
        FishingScoreStatus.EXCELLENT -> Pair(if (isIndonesian) "Sangat Bagus" else "Excellent", ScoreExcellent)
        FishingScoreStatus.GOOD -> Pair(if (isIndonesian) "Kondusif" else "Good", ScoreGood)
        FishingScoreStatus.POOR -> Pair(if (isIndonesian) "Waspada" else "Caution", ScorePoor)
    }

    val cardGradient = if (isDarkTheme) {
        Brush.linearGradient(
            colors = listOf(
                Color(0xFF141C2B),
                Color(0xFF192437),
                Color(0xFF1F2D44)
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
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = Color.Transparent),
        modifier = modifier
            .fillMaxWidth()
            .shadow(
                elevation = 6.dp,
                shape = RoundedCornerShape(20.dp),
                ambientColor = if (isDarkTheme) Color.Black.copy(alpha = 0.5f) else Color(0x33002952),
                spotColor = if (isDarkTheme) Color.Black.copy(alpha = 0.6f) else Color(0x40003F7D)
            )
            .border(
                width = 1.dp,
                color = if (isDarkTheme) Color(0x2EFFFFFF) else Color(0x40FFFFFF),
                shape = RoundedCornerShape(20.dp)
            )
            .background(cardGradient, shape = RoundedCornerShape(20.dp))
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            // Header Row: Card Title on Left (weighted), Expand/Collapse toggle on Right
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
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "FISHCAST INDEX",
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.ExtraBold,
                            color = LuxuryGold,
                            letterSpacing = 1.2.sp,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        Text(
                            text = stringResource(R.string.score_title),
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = Color.White,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }

                Spacer(modifier = Modifier.width(8.dp))

                Surface(
                    onClick = { expanded = !expanded },
                    shape = RoundedCornerShape(10.dp),
                    color = Color.White.copy(alpha = 0.15f),
                    contentColor = Color.White
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = if (expanded) stringResource(R.string.collapse) else stringResource(R.string.details),
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Icon(
                            imageVector = if (expanded) Icons.Default.ExpandLess else Icons.Default.ExpandMore,
                            contentDescription = null,
                            modifier = Modifier.size(14.dp)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Center: Big Score & Status Pill
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column(modifier = Modifier.weight(1f, fill = false)) {
                    Row(verticalAlignment = Alignment.Bottom) {
                        Text(
                            text = "${fishingScore.score}",
                            fontSize = 42.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = Color.White,
                            lineHeight = 42.sp
                        )
                        Text(
                            text = " / 100",
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Medium,
                            color = Color.White.copy(alpha = 0.65f),
                            modifier = Modifier.padding(bottom = 6.dp, start = 2.dp)
                        )
                    }

                    Spacer(modifier = Modifier.height(4.dp))

                    // Linear Indicator
                    val progress = (fishingScore.score / 100f).coerceIn(0f, 1f)
                    Box(
                        modifier = Modifier
                            .width(112.dp)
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

                Spacer(modifier = Modifier.width(8.dp))

                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = statusColor,
                    shadowElevation = 3.dp
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Default.Stars,
                            contentDescription = null,
                            tint = Color.White,
                            modifier = Modifier.size(15.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = statusLabel,
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.ExtraBold,
                            color = Color.White,
                            letterSpacing = 0.2.sp,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }
            }

            // Expandable Factor Breakdown
            AnimatedVisibility(
                visible = expanded,
                enter = fadeIn() + expandVertically(),
                exit = fadeOut() + shrinkVertically()
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 16.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(Color.Black.copy(alpha = 0.25f))
                        .padding(12.dp)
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
                        label = if (isIndonesian) "Kecepatan Angin (<15 km/j)" else "Wind Speed (<15 km/h)",
                        score = fishingScore.factors.windScore,
                        maxScore = 30
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    ScoreFactorBar(
                        label = if (isIndonesian) "Tinggi Gelombang (<1.0 m)" else "Wave Height (<1.0 m)",
                        score = fishingScore.factors.waveScore,
                        maxScore = 30
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    ScoreFactorBar(
                        label = if (isIndonesian) "Kondisi Cuaca Kondusif" else "Good Weather Conditions",
                        score = fishingScore.factors.weatherScore,
                        maxScore = 20
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    ScoreFactorBar(
                        label = if (isIndonesian) "Suhu Perairan (25-30°C)" else "Water Temp (25-30°C)",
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
                color = Color.White.copy(alpha = 0.9f),
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier.weight(1f)
            )
            Spacer(modifier = Modifier.width(8.dp))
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
