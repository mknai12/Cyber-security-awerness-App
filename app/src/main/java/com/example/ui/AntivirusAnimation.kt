package com.example.ui

import androidx.compose.animation.core.*
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathMeasure
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.airbnb.lottie.compose.*

sealed class AntivirusState {
    object Scanning : AntivirusState()
    object Clean : AntivirusState()
    object ThreatDetected : AntivirusState()
}

@Composable
fun AntivirusAnimation(
    state: AntivirusState,
    modifier: Modifier = Modifier,
    size: Dp = 150.dp
) {
    Box(
        contentAlignment = Alignment.Center,
        modifier = modifier
            .size(size)
            .testTag("antivirus_lottie_container")
    ) {
        when (state) {
            AntivirusState.Scanning -> {
                // Scanning Interactive Radar Lottie or Native Fallback
                val lottieUrl = "https://assets10.lottiefiles.com/packages/lf20_6s6bdfas.json" // standard scanning radar
                LottieOrNativeFallback(
                    url = lottieUrl,
                    fallback = { ScanningRadarNative(size) }
                )
            }
            AntivirusState.Clean -> {
                // Success Secure Green Check Lottie or Native Fallback
                val lottieUrl = "https://assets9.lottiefiles.com/packages/lf20_5tk78pru.json" // shield green check
                LottieOrNativeFallback(
                    url = lottieUrl,
                    fallback = { CleanSecureNative(size) }
                )
            }
            AntivirusState.ThreatDetected -> {
                // Alert Critical Red Threat Lottie or Native Fallback
                val lottieUrl = "https://assets5.lottiefiles.com/packages/lf20_p0g8gcar.json" // warning pulse exclamation
                LottieOrNativeFallback(
                    url = lottieUrl,
                    fallback = { ThreatDetectedNative(size) }
                )
            }
        }
    }
}

@Composable
fun LottieOrNativeFallback(
    url: String,
    fallback: @Composable () -> Unit
) {
    val compositionResult = rememberLottieComposition(
        spec = LottieCompositionSpec.Url(url)
    )
    
    val composition = compositionResult.value
    
    if (composition != null) {
        val progress by animateLottieCompositionAsState(
            composition = composition,
            iterations = LottieConstants.IterateForever
        )
        LottieAnimation(
            composition = composition,
            progress = { progress },
            modifier = Modifier.fillMaxSize()
        )
    } else {
        // Fallback to high-fidelity native animation if loading or offline
        fallback()
    }
}

@Composable
fun ScanningRadarNative(animSize: Dp) {
    val infiniteTransition = rememberInfiniteTransition(label = "scanning_infinite")
    
    val rotation by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(
            animation = tween(2200, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "radar_rotate"
    )

    val pulseScale by infiniteTransition.animateFloat(
        initialValue = 0.8f,
        targetValue = 1.35f,
        animationSpec = infiniteRepeatable(
            animation = tween(1200, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "pulse_scale"
    )

    val ringAlpha by infiniteTransition.animateFloat(
        initialValue = 0.8f,
        targetValue = 0.0f,
        animationSpec = infiniteRepeatable(
            animation = tween(1800, easing = EaseOutExpo),
            repeatMode = RepeatMode.Restart
        ),
        label = "ring_alpha"
    )

    Box(
        contentAlignment = Alignment.Center,
        modifier = Modifier.size(animSize)
    ) {
        // Echo rings
        Box(
            modifier = Modifier
                .size(animSize * 0.75f)
                .scale(pulseScale)
                .border(2.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.2f), CircleShape)
        )
        Box(
            modifier = Modifier
                .size(animSize * 0.9f)
                .scale(1.2f * pulseScale)
                .border(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = ringAlpha), CircleShape)
        )

        Canvas(modifier = Modifier.fillMaxSize()) {
            val center = Offset(animSize.toPx() / 2, animSize.toPx() / 2)
            val radius = (animSize.toPx() / 2) * 0.85f

            // Background scanning hub
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(
                        Color(0xFF00B4D8).copy(alpha = 0.15f),
                        Color.Transparent
                    ),
                    center = center,
                    radius = radius
                ),
                radius = radius,
                center = center
            )

            // Outer primary compass ring
            drawCircle(
                color = Color(0xFF00B4D8).copy(alpha = 0.4f),
                radius = radius,
                center = center,
                style = Stroke(width = 2.dp.toPx())
            )

            // Dynamic scanning line sweep
            val beamPath = Path().apply {
                moveTo(center.x, center.y)
                val angleRad = Math.toRadians(rotation.toDouble())
                val testX = center.x + radius * Math.cos(angleRad).toFloat()
                val testY = center.y + radius * Math.sin(angleRad).toFloat()
                lineTo(testX, testY)
            }
            drawPath(
                path = beamPath,
                color = Color(0xFF00E676),
                style = Stroke(width = 3.dp.toPx(), cap = StrokeCap.Round)
            )

            // Subtle ticks
            for (i in 0 until 360 step 30) {
                val angleRad = Math.toRadians(i.toDouble())
                val startX = center.x + (radius - 8.dp.toPx()) * Math.cos(angleRad).toFloat()
                val startY = center.y + (radius - 8.dp.toPx()) * Math.sin(angleRad).toFloat()
                val endX = center.x + radius * Math.cos(angleRad).toFloat()
                val endY = center.y + radius * Math.sin(angleRad).toFloat()
                drawLine(
                    color = Color(0xFF00B4D8).copy(alpha = 0.5f),
                    start = Offset(startX, startY),
                    end = Offset(endX, endY),
                    strokeWidth = 1.5.dp.toPx()
                )
            }
        }
    }
}

@Composable
fun CleanSecureNative(animSize: Dp) {
    val infiniteTransition = rememberInfiniteTransition(label = "clean_infinite")
    
    // Rotating particles
    val particleAngle by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(
            animation = tween(8000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "particle_angle"
    )

    // Shield pulse
    val shieldScale by infiniteTransition.animateFloat(
        initialValue = 0.95f,
        targetValue = 1.05f,
        animationSpec = infiniteRepeatable(
            animation = tween(1500, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "shield_pulse"
    )

    // Draw path progress for Checkmark
    val checkmarkProgress = remember { Animatable(0f) }
    LaunchedEffect(Unit) {
        checkmarkProgress.animateTo(
            targetValue = 1f,
            animationSpec = tween(1000, easing = FastOutSlowInEasing)
        )
    }

    Box(
        contentAlignment = Alignment.Center,
        modifier = Modifier
            .size(animSize)
            .scale(shieldScale)
    ) {
        // Glowing halo
        Box(
            modifier = Modifier
                .size(animSize * 0.75f)
                .clip(CircleShape)
                .background(
                    Brush.radialGradient(
                        colors = listOf(Color(0x2200E676), Color.Transparent)
                    )
                )
        )

        Canvas(modifier = Modifier.fillMaxSize()) {
            val cx = animSize.toPx() / 2
            val cy = animSize.toPx() / 2
            val radius = (animSize.toPx() / 2) * 0.85f

            // 1. Draw glowing safety circular shield
            drawCircle(
                color = Color(0xFF00E676).copy(alpha = 0.12f),
                radius = radius * 0.85f,
                center = Offset(cx, cy)
            )
            drawCircle(
                color = Color(0xFF00E676).copy(alpha = 0.4f),
                radius = radius * 0.85f,
                center = Offset(cx, cy),
                style = Stroke(width = 2.dp.toPx())
            )

            // 2. Draw outer rotating safety particles
            val particleCount = 4
            for (i in 0 until particleCount) {
                val initialAngle = i * (360f / particleCount)
                val finalAngle = Math.toRadians((initialAngle + particleAngle).toDouble())
                val px = cx + (radius * 0.95f) * Math.cos(finalAngle).toFloat()
                val py = cy + (radius * 0.95f) * Math.sin(finalAngle).toFloat()
                drawCircle(
                    color = Color(0xFF00E676),
                    radius = 4.dp.toPx(),
                    center = Offset(px, py)
                )
            }

            // 3. Draw cybersecurity Shield shape
            val shieldPath = Path().apply {
                val sw = radius * 0.9f
                val sh = radius * 1.05f
                moveTo(cx, cy - sh * 0.5f)
                cubicTo(cx + sw * 0.35f, cy - sh * 0.55f, cx + sw * 0.45f, cy - sh * 0.35f, cx + sw * 0.45f, cy - sh * 0.1f)
                cubicTo(cx + sw * 0.45f, cy + sh * 0.25f, cx + sw * 0.2f, cy + sh * 0.45f, cx, cy + sh * 0.55f)
                cubicTo(cx - sw * 0.2f, cy + sh * 0.45f, cx - sw * 0.45f, cy + sh * 0.25f, cx - sw * 0.45f, cy - sh * 0.1f)
                cubicTo(cx - sw * 0.45f, cy - sh * 0.35f, cx - sw * 0.35f, cy - sh * 0.55f, cx, cy - sh * 0.5f)
                close()
            }
            drawPath(
                path = shieldPath,
                color = Color(0x3300D462)
            )
            drawPath(
                path = shieldPath,
                color = Color(0xFF00E676),
                style = Stroke(width = 3.dp.toPx(), cap = StrokeCap.Round)
            )

            // 4. Draw safety self-animating checkmark
            val checkPath = Path().apply {
                val scaleFactor = radius * 0.35f
                moveTo(cx - scaleFactor * 0.8f, cy - scaleFactor * 0.1f)
                lineTo(cx - scaleFactor * 0.1f, cy + scaleFactor * 0.6f)
                lineTo(cx + scaleFactor * 0.9f, cy - scaleFactor * 0.5f)
            }
            
            // Only draw up to checkmarkProgress
            val pathMeasure = PathMeasure()
            pathMeasure.setPath(checkPath, false)
            val segmentPath = Path()
            pathMeasure.getSegment(0f, checkmarkProgress.value * pathMeasure.length, segmentPath, true)
            
            drawPath(
                path = segmentPath,
                color = Color(0xFF00E676),
                style = Stroke(width = 4.5.dp.toPx(), cap = StrokeCap.Round)
            )
        }
    }
}

@Composable
fun ThreatDetectedNative(animSize: Dp) {
    val infiniteTransition = rememberInfiniteTransition(label = "threat_infinite")
    
    // Shaking offset
    val shakeOffset by infiniteTransition.animateFloat(
        initialValue = -3.dp.value,
        targetValue = 3.dp.value,
        animationSpec = infiniteRepeatable(
            animation = tween(80, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "shake"
    )

    // Pulsing circle scale
    val pulseSizeMultiplier by infiniteTransition.animateFloat(
        initialValue = 0.85f,
        targetValue = 1.25f,
        animationSpec = infiniteRepeatable(
            animation = tween(1200, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "pulse_radar"
    )

    Box(
        contentAlignment = Alignment.Center,
        modifier = Modifier
            .size(animSize)
            .offset(x = shakeOffset.dp)
    ) {
        // Red warning glow ripples
        Box(
            modifier = Modifier
                .size(animSize * 0.8f)
                .scale(pulseSizeMultiplier)
                .border(2.dp, Color(0xFFFF5252).copy(alpha = 1f - (pulseSizeMultiplier - 0.85f) / 0.4f), CircleShape)
        )

        Canvas(modifier = Modifier.fillMaxSize()) {
            val cx = animSize.toPx() / 2
            val cy = animSize.toPx() / 2
            val radius = (animSize.toPx() / 2) * 0.8f

            // Warning shield/triangle background red
            val trianglePath = Path().apply {
                moveTo(cx, cy - radius)
                lineTo(cx + radius, cy + radius * 0.9f)
                lineTo(cx - radius, cy + radius * 0.9f)
                close()
            }
            
            drawPath(
                path = trianglePath,
                color = Color(0x22FF5252)
            )
            drawPath(
                path = trianglePath,
                color = Color(0xFFFF5252),
                style = Stroke(width = 3.dp.toPx(), cap = StrokeCap.Round)
            )

            // Exclamation Symbol inside
            val symPath = Path().apply {
                // Line part
                moveTo(cx, cy - radius * 0.35f)
                lineTo(cx, cy + radius * 0.2f)
            }
            drawPath(
                path = symPath,
                color = Color(0xFFFF5252),
                style = Stroke(width = 4.5.dp.toPx(), cap = StrokeCap.Round)
            )

            // Exclamation Dot
            drawCircle(
                color = Color(0xFFFF5252),
                radius = 4.dp.toPx(),
                center = Offset(cx, cy + radius * 0.48f)
            )

            // Brackets alerting frame edges
            val padding = 12.dp.toPx()
            val arcSize = size.copy(width = size.width + padding, height = size.height + padding)
            drawArc(
                color = Color(0xFFFF5252).copy(alpha = 0.5f),
                startAngle = 135f,
                sweepAngle = 90f,
                useCenter = false,
                style = Stroke(width = 2.dp.toPx()),
                size = arcSize,
                topLeft = Offset(-padding/2, -padding/2)
            )
            drawArc(
                color = Color(0xFFFF5252).copy(alpha = 0.5f),
                startAngle = -45f,
                sweepAngle = 90f,
                useCenter = false,
                style = Stroke(width = 2.dp.toPx()),
                size = arcSize,
                topLeft = Offset(-padding/2, -padding/2)
            )
        }
    }
}
