package com.donald.fishcast.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.donald.fishcast.ui.theme.GlassBorderDark
import com.donald.fishcast.ui.theme.GlassBorderLight
import com.donald.fishcast.ui.theme.GlassCardDark
import com.donald.fishcast.ui.theme.GlassCardLight

@Composable
fun GlassCard(
    modifier: Modifier = Modifier,
    cornerRadius: Dp = 24.dp,
    isDarkTheme: Boolean = isSystemInDarkTheme(),
    onClick: (() -> Unit)? = null,
    content: @Composable ColumnScope.() -> Unit
) {
    val containerColor = if (isDarkTheme) GlassCardDark else GlassCardLight
    val borderColor = if (isDarkTheme) GlassBorderDark else GlassBorderLight

    if (onClick != null) {
        Card(
            onClick = onClick,
            modifier = modifier.clip(RoundedCornerShape(cornerRadius)),
            colors = CardDefaults.cardColors(containerColor = containerColor),
            border = BorderStroke(1.dp, borderColor),
            elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
        ) {
            Column { content() }
        }
    } else {
        Card(
            modifier = modifier.clip(RoundedCornerShape(cornerRadius)),
            colors = CardDefaults.cardColors(containerColor = containerColor),
            border = BorderStroke(1.dp, borderColor),
            elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
        ) {
            Column { content() }
        }
    }
}
