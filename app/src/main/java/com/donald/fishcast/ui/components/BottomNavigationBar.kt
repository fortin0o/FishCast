package com.donald.fishcast.ui.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.automirrored.outlined.MenuBook
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Waves
import androidx.compose.material.icons.filled.WbSunny
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material.icons.outlined.WbSunny
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.donald.fishcast.R
import com.donald.fishcast.ui.theme.*

sealed class BottomNavItem(
    val route: String,
    val titleRes: Int,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector
) {
    object Home : BottomNavItem("home", R.string.nav_home, Icons.Filled.Home, Icons.Outlined.Home)
    object Weather : BottomNavItem("weather_detail", R.string.nav_weather, Icons.Filled.WbSunny, Icons.Outlined.WbSunny)
    object Encyclopedia : BottomNavItem("encyclopedia", R.string.nav_encyclopedia, Icons.AutoMirrored.Filled.MenuBook, Icons.AutoMirrored.Outlined.MenuBook)
    object Settings : BottomNavItem("settings", R.string.nav_settings, Icons.Filled.Settings, Icons.Outlined.Settings)
}

@Composable
fun FishCastBottomNavigationBar(
    currentRoute: String?,
    onNavigate: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val items = listOf(
        BottomNavItem.Home,
        BottomNavItem.Weather,
        BottomNavItem.Encyclopedia,
        BottomNavItem.Settings
    )

    val isDark = LocalIsDarkTheme.current
    val navSurfaceColor = if (isDark) DarkSurface else LightSurface
    val navBorderColor = if (isDark) DarkBorder else LightBorder

    Column(
        modifier = modifier.fillMaxWidth()
    ) {
        // Soft Transparent Gradient Scrim
        // Eliminates the harsh cutting rectangle above navbar, giving a silky smooth fade transition to scrolling content
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(24.dp)
                .background(
                    Brush.verticalGradient(
                        colors = listOf(
                            Color.Transparent,
                            navSurfaceColor.copy(alpha = 0.5f),
                            navSurfaceColor
                        )
                    )
                )
        )

        // Main Navigation Bar Dock
        Surface(
            color = navSurfaceColor,
            border = BorderStroke(1.dp, navBorderColor),
            shadowElevation = 8.dp,
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .navigationBarsPadding()
                    .padding(vertical = 6.dp, horizontal = 4.dp),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically
            ) {
                items.forEach { item ->
                    val selected = currentRoute == item.route

                    val iconColor by animateColorAsState(
                        targetValue = if (selected) {
                            if (isDark) OceanicBlueDark else BankNavyPrimary
                        } else {
                            if (isDark) DarkOnSurfaceVariant else LightOnSurfaceVariant
                        },
                        animationSpec = tween(durationMillis = 200, easing = FastOutSlowInEasing),
                        label = "iconColor"
                    )

                    val textColor by animateColorAsState(
                        targetValue = if (selected) {
                            if (isDark) OceanicBlueDark else BankNavyPrimary
                        } else {
                            if (isDark) DarkOnSurfaceVariant else LightOnSurfaceVariant
                        },
                        animationSpec = tween(durationMillis = 200, easing = FastOutSlowInEasing),
                        label = "textColor"
                    )

                    val scale by animateFloatAsState(
                        targetValue = if (selected) 1.05f else 1.0f,
                        animationSpec = tween(durationMillis = 200, easing = FastOutSlowInEasing),
                        label = "scale"
                    )

                    val interactionSource = remember { MutableInteractionSource() }

                    // Each item takes exactly 25% (weight(1f)) to prevent wrapping or pushing down
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center,
                        modifier = Modifier
                            .weight(1f)
                            .clip(RoundedCornerShape(10.dp))
                            .clickable(
                                interactionSource = interactionSource,
                                indication = null
                            ) {
                                onNavigate(item.route)
                            }
                            .padding(vertical = 4.dp, horizontal = 2.dp)
                    ) {
                        Box(
                            contentAlignment = Alignment.Center,
                            modifier = Modifier.scale(scale)
                        ) {
                            Icon(
                                imageVector = if (selected) item.selectedIcon else item.unselectedIcon,
                                contentDescription = stringResource(item.titleRes),
                                tint = iconColor,
                                modifier = Modifier.size(22.dp)
                            )
                        }

                        Spacer(modifier = Modifier.height(3.dp))

                        // Label is strictly single-line, center-aligned, with ellipsis prevention of overflow
                        Text(
                            text = stringResource(item.titleRes),
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium,
                            fontSize = 11.sp,
                            color = textColor,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                            textAlign = TextAlign.Center
                        )

                        Spacer(modifier = Modifier.height(2.dp))

                        // Sleek Active Indicator Dot
                        Box(
                            modifier = Modifier
                                .size(width = if (selected) 14.dp else 0.dp, height = 2.5.dp)
                                .clip(CircleShape)
                                .background(
                                    if (selected) {
                                        if (isDark) OceanicBlueDark else BankNavyPrimary
                                    } else {
                                        Color.Transparent
                                    }
                                )
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun FishCastNavigationRail(
    currentRoute: String?,
    onNavigate: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val items = listOf(
        BottomNavItem.Home,
        BottomNavItem.Weather,
        BottomNavItem.Encyclopedia,
        BottomNavItem.Settings
    )

    val isDark = LocalIsDarkTheme.current
    val navSurfaceColor = if (isDark) DarkSurface else LightSurface
    val navBorderColor = if (isDark) DarkBorder else LightBorder

    Surface(
        color = navSurfaceColor,
        border = BorderStroke(1.dp, navBorderColor),
        shadowElevation = 8.dp,
        modifier = modifier
            .fillMaxHeight()
            .width(84.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxHeight()
                .statusBarsPadding()
                .navigationBarsPadding()
                .padding(vertical = 12.dp, horizontal = 4.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            // App Mini Branding Badge
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(CircleShape)
                    .background(MaterialTheme.colorScheme.primaryContainer),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Default.Waves,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(22.dp)
                )
            }

            // Navigation Destinations
            Column(
                verticalArrangement = Arrangement.spacedBy(10.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                items.forEach { item ->
                    val selected = currentRoute == item.route

                    val iconColor by animateColorAsState(
                        targetValue = if (selected) {
                            if (isDark) OceanicBlueDark else BankNavyPrimary
                        } else {
                            if (isDark) DarkOnSurfaceVariant else LightOnSurfaceVariant
                        },
                        animationSpec = tween(durationMillis = 200, easing = FastOutSlowInEasing),
                        label = "railIconColor"
                    )

                    val textColor by animateColorAsState(
                        targetValue = if (selected) {
                            if (isDark) OceanicBlueDark else BankNavyPrimary
                        } else {
                            if (isDark) DarkOnSurfaceVariant else LightOnSurfaceVariant
                        },
                        animationSpec = tween(durationMillis = 200, easing = FastOutSlowInEasing),
                        label = "railTextColor"
                    )

                    Surface(
                        onClick = { onNavigate(item.route) },
                        shape = RoundedCornerShape(12.dp),
                        color = if (selected) {
                            MaterialTheme.colorScheme.primary.copy(alpha = 0.12f)
                        } else {
                            Color.Transparent
                        },
                        modifier = Modifier
                            .width(74.dp)
                            .padding(vertical = 2.dp)
                    ) {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.Center,
                            modifier = Modifier.padding(vertical = 8.dp, horizontal = 4.dp)
                        ) {
                            Icon(
                                imageVector = if (selected) item.selectedIcon else item.unselectedIcon,
                                contentDescription = stringResource(item.titleRes),
                                tint = iconColor,
                                modifier = Modifier.size(22.dp)
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = stringResource(item.titleRes),
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium,
                                fontSize = 10.sp,
                                color = textColor,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                                textAlign = TextAlign.Center
                            )
                        }
                    }
                }
            }

            // Bottom anchor
            Spacer(modifier = Modifier.height(8.dp))
        }
    }
}

@Preview(showBackground = true)
@Composable
fun BottomNavigationBarPreview() {
    FishCastTheme {
        FishCastBottomNavigationBar(
            currentRoute = BottomNavItem.Home.route,
            onNavigate = {}
        )
    }
}
