package com.donald.fishcast.ui.screens

import androidx.compose.animation.core.*
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.donald.fishcast.R
import com.donald.fishcast.ui.theme.*
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

/**
 * Animated Splash Screen featuring a dynamic "Shatter to Unified" assembly animation.
 * The distinct fragments (Compass star points, ocean wave, leaping fish, and outer ring)
 * fly in from scattered coordinates and snap into the unified FishCast emblem, identical to
 * the application launcher icon.
 */
@Composable
fun SplashScreen(
    onSplashFinished: () -> Unit
) {
    // Assembly progress from 0f (scattered shards) to 1f (fully fused emblem)
    val assembleProgress = remember { Animatable(0f) }

    // Elastic lock-in punch when shards connect
    val emblemPunchScale = remember { Animatable(0.92f) }

    // Shockwave pulse emitted when pieces fuse
    val shockwaveScale = remember { Animatable(0.6f) }
    val shockwaveAlpha = remember { Animatable(0f) }

    // Content fade-in for brand name, tagline, and footer
    val contentAlpha = remember { Animatable(0f) }
    val contentSlideY = remember { Animatable(24f) }

    // Continuous ambient sonar ripple rings
    val infiniteTransition = rememberInfiniteTransition(label = "ambientRipples")

    val ripple1Scale by infiniteTransition.animateFloat(
        initialValue = 0.95f,
        targetValue = 1.65f,
        animationSpec = infiniteRepeatable(
            animation = tween(2400, easing = LinearOutSlowInEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "ripple1Scale"
    )

    val ripple1Alpha by infiniteTransition.animateFloat(
        initialValue = 0.45f,
        targetValue = 0f,
        animationSpec = infiniteRepeatable(
            animation = tween(2400, easing = LinearOutSlowInEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "ripple1Alpha"
    )

    val ripple2Scale by infiniteTransition.animateFloat(
        initialValue = 0.95f,
        targetValue = 1.95f,
        animationSpec = infiniteRepeatable(
            animation = tween(2800, delayMillis = 600, easing = LinearOutSlowInEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "ripple2Scale"
    )

    val ripple2Alpha by infiniteTransition.animateFloat(
        initialValue = 0.35f,
        targetValue = 0f,
        animationSpec = infiniteRepeatable(
            animation = tween(2800, delayMillis = 600, easing = LinearOutSlowInEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "ripple2Alpha"
    )

    // Executive Navy Gradient (Identical to app launcher background)
    val backgroundGradient = Brush.verticalGradient(
        colors = listOf(
            Color(0xFF001428),
            Color(0xFF002244),
            Color(0xFF003D66)
        )
    )

    LaunchedEffect(key1 = true) {
        // Step 1: Fly all shards from outer scattered positions to center
        launch {
            assembleProgress.animateTo(
                targetValue = 1f,
                animationSpec = tween(
                    durationMillis = 950,
                    easing = FastOutSlowInEasing
                )
            )
        }

        // Delay until shards connect, then trigger the fusion punch and shockwave
        delay(920)

        launch {
            // Elastic snap on fusion
            emblemPunchScale.animateTo(
                targetValue = 1.08f,
                animationSpec = tween(durationMillis = 140, easing = FastOutLinearInEasing)
            )
            emblemPunchScale.animateTo(
                targetValue = 1f,
                animationSpec = spring(
                    dampingRatio = Spring.DampingRatioMediumBouncy,
                    stiffness = Spring.StiffnessLow
                )
            )
        }

        launch {
            // Shockwave flash ring
            shockwaveAlpha.snapTo(0.85f)
            shockwaveScale.snapTo(0.7f)
            shockwaveScale.animateTo(
                targetValue = 2.1f,
                animationSpec = tween(durationMillis = 600, easing = LinearOutSlowInEasing)
            )
        }
        launch {
            shockwaveAlpha.animateTo(
                targetValue = 0f,
                animationSpec = tween(durationMillis = 600, easing = LinearOutSlowInEasing)
            )
        }

        // Step 2: Fade in and slide up brand identity
        launch {
            contentAlpha.animateTo(
                targetValue = 1f,
                animationSpec = tween(durationMillis = 500)
            )
        }
        launch {
            contentSlideY.animateTo(
                targetValue = 0f,
                animationSpec = tween(durationMillis = 500, easing = FastOutSlowInEasing)
            )
        }

        // Step 3: Complete splash presentation and proceed to app
        delay(1200)
        onSplashFinished()
    }

    val progress = assembleProgress.value
    // Ease factor for shard positions: 1 - progress goes from 1 down to 0
    val scatter = 1f - progress

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(backgroundGradient),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            modifier = Modifier.padding(horizontal = 24.dp)
        ) {
            // Emblem and Shard Assembly Arena
            Box(
                modifier = Modifier.size(220.dp),
                contentAlignment = Alignment.Center
            ) {
                // Background Ambient Sonar Ripple 2
                Box(
                    modifier = Modifier
                        .size(140.dp)
                        .scale(ripple2Scale)
                        .alpha(ripple2Alpha)
                        .border(1.5.dp, CyanAccent, CircleShape)
                )

                // Background Ambient Sonar Ripple 1
                Box(
                    modifier = Modifier
                        .size(140.dp)
                        .scale(ripple1Scale)
                        .alpha(ripple1Alpha)
                        .border(1.5.dp, LuxuryGold, CircleShape)
                )

                // Fusion Shockwave Ring (Triggers when shards merge)
                if (shockwaveAlpha.value > 0f) {
                    Box(
                        modifier = Modifier
                            .size(140.dp)
                            .scale(shockwaveScale.value)
                            .alpha(shockwaveAlpha.value)
                            .border(2.5.dp, LuxuryGold, CircleShape)
                    )
                }

                // Outer Frosted Glass Disc Backing (Holds the logo)
                Box(
                    modifier = Modifier
                        .size(144.dp)
                        .scale(emblemPunchScale.value)
                        .clip(CircleShape)
                        .background(Color.White.copy(alpha = 0.08f))
                        .border(
                            width = 2.dp,
                            color = LuxuryGold.copy(alpha = 0.35f + (0.3f * progress)),
                            shape = CircleShape
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    // Inner Circular Dial with radial navy depth
                    Box(
                        modifier = Modifier
                            .size(126.dp)
                            .clip(CircleShape)
                            .background(
                                Brush.radialGradient(
                                    colors = listOf(
                                        Color(0xFF003866),
                                        Color(0xFF001833)
                                    )
                                )
                            )
                            .border(1.dp, Color.White.copy(alpha = 0.2f), CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        val logoSize = 118.dp

                        // ----------------------------------------------------
                        // SHARD 1: Outer Ring & Center Jewel Pin
                        // ----------------------------------------------------
                        Image(
                            painter = painterResource(id = R.drawable.ic_logo_shard_ring),
                            contentDescription = null,
                            modifier = Modifier
                                .size(logoSize)
                                .scale(0.6f + (0.4f * progress))
                                .alpha(progress.coerceIn(0f, 1f))
                        )

                        // ----------------------------------------------------
                        // SHARD 2: North Compass Star Point (Gold)
                        // Flies in from top (Y: -120dp -> 0dp)
                        // ----------------------------------------------------
                        Image(
                            painter = painterResource(id = R.drawable.ic_logo_shard_north),
                            contentDescription = null,
                            modifier = Modifier
                                .size(logoSize)
                                .offset(y = (-110 * scatter).dp)
                                .rotate(30f * scatter)
                                .alpha(progress.coerceIn(0f, 1f))
                        )

                        // ----------------------------------------------------
                        // SHARD 3: South Compass Star Point (Silver/White)
                        // Flies in from bottom (Y: +110dp -> 0dp)
                        // ----------------------------------------------------
                        Image(
                            painter = painterResource(id = R.drawable.ic_logo_shard_south),
                            contentDescription = null,
                            modifier = Modifier
                                .size(logoSize)
                                .offset(y = (110 * scatter).dp)
                                .rotate(-30f * scatter)
                                .alpha(progress.coerceIn(0f, 1f))
                        )

                        // ----------------------------------------------------
                        // SHARD 4: West Compass Star Point
                        // Flies in from left (X: -110dp -> 0dp)
                        // ----------------------------------------------------
                        Image(
                            painter = painterResource(id = R.drawable.ic_logo_shard_west),
                            contentDescription = null,
                            modifier = Modifier
                                .size(logoSize)
                                .offset(x = (-110 * scatter).dp)
                                .rotate(-25f * scatter)
                                .alpha(progress.coerceIn(0f, 1f))
                        )

                        // ----------------------------------------------------
                        // SHARD 5: East Compass Star Point
                        // Flies in from right (X: +110dp -> 0dp)
                        // ----------------------------------------------------
                        Image(
                            painter = painterResource(id = R.drawable.ic_logo_shard_east),
                            contentDescription = null,
                            modifier = Modifier
                                .size(logoSize)
                                .offset(x = (110 * scatter).dp)
                                .rotate(25f * scatter)
                                .alpha(progress.coerceIn(0f, 1f))
                        )

                        // ----------------------------------------------------
                        // SHARD 6: Ocean Crest Wave (Cyan)
                        // Surges up from bottom-left (X: -90dp, Y: +90dp -> 0dp)
                        // ----------------------------------------------------
                        Image(
                            painter = painterResource(id = R.drawable.ic_logo_shard_wave),
                            contentDescription = null,
                            modifier = Modifier
                                .size(logoSize)
                                .offset(
                                    x = (-90 * scatter).dp,
                                    y = (90 * scatter).dp
                                )
                                .scale(0.5f + (0.5f * progress))
                                .rotate(20f * scatter)
                                .alpha(progress.coerceIn(0f, 1f))
                        )

                        // ----------------------------------------------------
                        // SHARD 7: Leaping Fish (White shimmer & gold fins)
                        // Leaps from top-right down to center (X: +90dp, Y: -90dp -> 0dp)
                        // ----------------------------------------------------
                        Image(
                            painter = painterResource(id = R.drawable.ic_logo_shard_fish),
                            contentDescription = null,
                            modifier = Modifier
                                .size(logoSize)
                                .offset(
                                    x = (90 * scatter).dp,
                                    y = (-90 * scatter).dp
                                )
                                .scale(0.5f + (0.5f * progress))
                                .rotate(-25f * scatter)
                                .alpha(progress.coerceIn(0f, 1f))
                        )

                        // ----------------------------------------------------
                        // FULL UNIFIED EMBLEM (Fades in seamlessly once fused)
                        // Exactly identical to ic_launcher_foreground
                        // ----------------------------------------------------
                        if (progress >= 0.95f) {
                            Image(
                                painter = painterResource(id = R.drawable.ic_launcher_foreground),
                                contentDescription = "FishCast Logo",
                                modifier = Modifier
                                    .size(logoSize)
                                    .alpha((progress - 0.95f) / 0.05f)
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(32.dp))

            // Brand Typography and Tagline with synchronized slide-in
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier
                    .offset(y = contentSlideY.value.dp)
                    .alpha(contentAlpha.value)
            ) {
                Text(
                    text = stringResource(R.string.app_name),
                    fontSize = 38.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = Color.White,
                    letterSpacing = 2.sp
                )

                Spacer(modifier = Modifier.height(10.dp))

                Surface(
                    shape = CircleShape,
                    color = Color.White.copy(alpha = 0.12f),
                    border = androidx.compose.foundation.BorderStroke(1.dp, LuxuryGold.copy(alpha = 0.45f))
                ) {
                    Text(
                        text = stringResource(R.string.app_tagline).uppercase(),
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.Bold,
                        color = LuxuryGold,
                        letterSpacing = 1.2.sp,
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 6.dp)
                    )
                }
            }
        }

        // Bottom Loading Dots & Subtitle Label
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 36.dp)
                .alpha(contentAlpha.value)
        ) {
            Row(
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                repeat(3) { index ->
                    val dotAlpha by infiniteTransition.animateFloat(
                        initialValue = 0.3f,
                        targetValue = 1f,
                        animationSpec = infiniteRepeatable(
                            animation = tween(600, delayMillis = index * 200, easing = LinearEasing),
                            repeatMode = RepeatMode.Reverse
                        ),
                        label = "dotAlpha$index"
                    )
                    Box(
                        modifier = Modifier
                            .size(6.dp)
                            .alpha(dotAlpha)
                            .clip(CircleShape)
                            .background(LuxuryGold)
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = "INDONESIA SMART FISHING ASSISTANT",
                style = MaterialTheme.typography.labelSmall,
                color = Color.White.copy(alpha = 0.5f),
                letterSpacing = 1.sp,
                fontSize = 10.sp
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun SplashScreenPreview() {
    FishCastTheme {
        SplashScreen(onSplashFinished = {})
    }
}
