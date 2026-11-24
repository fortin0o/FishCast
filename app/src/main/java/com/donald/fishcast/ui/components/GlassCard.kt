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
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.donald.fishcast.ui.theme.DarkBorder
import com.donald.fishcast.ui.theme.DarkSurface
import com.donald.fishcast.ui.theme.LightBorder
import com.donald.fishcast.ui.theme.LightSurface

@Composable
fun GlassCard(
    modifier: Modifier = Modifier,
    cornerRadius: Dp = 20.dp,
    elevation: Dp = 4.dp,
    containerColor: Color? = null,
    borderColor: Color? = null,
    isDarkTheme: Boolean = isSystemInDarkTheme(),
    onClick: (() -> Unit)? = null,
    content: @Composable ColumnScope.() -> Unit
) {
    val defaultContainerColor = containerColor ?: if (isDarkTheme) DarkSurface else LightSurface
    val defaultBorderColor = borderColor ?: if (isDarkTheme) DarkBorder else LightBorder

    val shape = RoundedCornerShape(cornerRadius)

    if (onClick != null) {
        Card(
            onClick = onClick,
            modifier = modifier
                .shadow(
                    elevation = elevation,
                    shape = shape,
                    ambientColor = if (isDarkTheme) Color.Black.copy(alpha = 0.5f) else Color(0x1A002244),
                    spotColor = if (isDarkTheme) Color.Black.copy(alpha = 0.6f) else Color(0x14003865)
                )
                .clip(shape),
            colors = CardDefaults.cardColors(containerColor = defaultContainerColor),
            border = BorderStroke(1.dp, defaultBorderColor),
            shape = shape
        ) {
            Column { content() }
        }
    } else {
        Card(
            modifier = modifier
                .shadow(
                    elevation = elevation,
                    shape = shape,
                    ambientColor = if (isDarkTheme) Color.Black.copy(alpha = 0.5f) else Color(0x1A002244),
                    spotColor = if (isDarkTheme) Color.Black.copy(alpha = 0.6f) else Color(0x14003865)
                )
                .clip(shape),
            colors = CardDefaults.cardColors(containerColor = defaultContainerColor),
            border = BorderStroke(1.dp, defaultBorderColor),
            shape = shape
        ) {
            Column { content() }
        }
    }
}
