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
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.*
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.delay
import kotlin.math.cos
import kotlin.math.sin

/**
 * A highly styled vector animation component behaving like premium Lottie animations.
 * Completely native, lightweight, supports dynamic scaling, ambient neon glows,
 * multi-ring cascading pulses, and floating micro-particles.
 */
@Composable
fun LottieSubtleAnimation(
    riskLevel: String,
    modifier: Modifier = Modifier
) {
    // Determine the theme parameters based on risk level
    val primaryColor = when (riskLevel) {
        "LOW" -> Color(0xFF00E676)       // Ultra-smooth safe green
        "MEDIUM" -> Color(0xFFFFD166)    // Warning gold
        "HIGH" -> Color(0xFFF4A261)      // Orange hazard
        else -> Color(0xFFFF5252)        // Dangerous/Critical crimson red
    }

    // Spring/Interpolation states triggered on entry or change
    var triggerEntrance by remember { mutableStateOf(false) }
    
    // Animation Specs
    val progress = animateFloatAsState(
        targetValue = if (triggerEntrance) 1f else 0f,
        animationSpec = spring(
            dampingRatio = Spring.DampingRatioMediumBouncy,
            stiffness = Spring.StiffnessLow
        ),
        label = "entrance_scale"
    )

    val trimProgress = animateFloatAsState(
        targetValue = if (triggerEntrance) 1f else 0f,
        animationSpec = tween(
            durationMillis = 900,
            delayMillis = 200,
            easing = FastOutSlowInEasing
        ),
        label = "trim_progress"
    )

    // Infinite pulsing background rings to look premium and alive
    val infiniteTransition = rememberInfiniteTransition(label = "halo_transition")
    
    val pulseScale1 by infiniteTransition.animateFloat(
        initialValue = 0.95f,
        targetValue = 1.35f,
        animationSpec = infiniteRepeatable(
            animation = tween(2200, easing = LinearOutSlowInEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "pulse_scale_1"
    )

    val pulseAlpha1 by infiniteTransition.animateFloat(
        initialValue = 0.35f,
        targetValue = 0f,
        animationSpec = infiniteRepeatable(
            animation = tween(2200, easing = LinearOutSlowInEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "pulse_alpha_1"
    )

    val pulseScale2 by infiniteTransition.animateFloat(
        initialValue = 0.95f,
        targetValue = 1.6f,
        animationSpec = infiniteRepeatable(
            animation = tween(3000, delayMillis = 600, easing = LinearOutSlowInEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "pulse_scale_2"
    )

    val pulseAlpha2 by infiniteTransition.animateFloat(
        initialValue = 0.25f,
        targetValue = 0f,
        animationSpec = infiniteRepeatable(
            animation = tween(3000, delayMillis = 600, easing = LinearOutSlowInEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "pulse_alpha_2"
    )

    // Micro particle flow rotation
    val particlePhase by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(
            animation = tween(6000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "particles"
    )

    // Let the spring slide into action
    LaunchedEffect(riskLevel) {
        triggerEntrance = false
        delay(50)
        triggerEntrance = true
    }

    Box(
        modifier = modifier.size(140.dp),
        contentAlignment = Alignment.Center
    ) {
        // Pulse ring 2 (outermost)
        Box(
            modifier = Modifier
                .fillMaxSize()
                .scale(pulseScale2 * progress.value)
                .background(primaryColor.copy(alpha = pulseAlpha2 * 0.15f), CircleShape)
                .border(1.dp, primaryColor.copy(alpha = pulseAlpha2 * 0.4f), CircleShape)
        )

        // Pulse ring 1 (middle)
        Box(
            modifier = Modifier
                .fillMaxSize(0.85f)
                .scale(pulseScale1 * progress.value)
                .background(primaryColor.copy(alpha = pulseAlpha1 * 0.25f), CircleShape)
                .border(1.5.dp, primaryColor.copy(alpha = pulseAlpha1 * 0.6f), CircleShape)
        )

        // Inner glowing core
        Box(
            modifier = Modifier
                .fillMaxSize(0.6f)
                .scale(progress.value)
                .shadowLightGlow(primaryColor)
                .clip(CircleShape)
                .background(primaryColor.copy(alpha = 0.1f))
                .border(2.dp, primaryColor.copy(alpha = 0.7f), CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Canvas(modifier = Modifier.fillMaxSize()) {
                val w = size.width
                val h = size.height
                val t = trimProgress.value

                // Draw decorative ambient grid dots in background
                val gridAlpha = 0.12f
                for (dx in listOf(0.18f, 0.5f, 0.82f)) {
                    for (dy in listOf(0.18f, 0.5f, 0.82f)) {
                        drawCircle(
                            color = primaryColor.copy(alpha = gridAlpha),
                            radius = 2.dp.toPx(),
                            center = Offset(w * dx, h * dy)
                        )
                    }
                }

                // Draw orbital drift particles (floaty sparks)
                val angles = listOf(45f, 135f, 215f, 305f)
                angles.forEachIndexed { index, baseAngle ->
                    val finalAngle = Math.toRadians((baseAngle + particlePhase + (index * 25)).toDouble())
                    val radiusDrift = (w * 0.42f) + (sin(Math.toRadians((particlePhase * 3.5 + index * 90).toDouble())) * h * 0.06f).toFloat()
                    val px = (w / 2f) + (cos(finalAngle) * radiusDrift).toFloat()
                    val py = (h / 2f) + (sin(finalAngle) * radiusDrift).toFloat()
                    
                    drawCircle(
                        color = primaryColor,
                        radius = (1.5f + (index % 2) * 1f).dp.toPx(),
                        center = Offset(px, py),
                        alpha = 0.5f + (cos(finalAngle) * 0.4f).toFloat()
                    )
                }

                when (riskLevel) {
                    "LOW" -> {
                        // Drawing Safe Checkmark line write animation
                        val stroke = Stroke(width = 4.5.dp.toPx(), cap = StrokeCap.Round, join = StrokeJoin.Round)
                        val startPoint = Offset(w * 0.28f, h * 0.5f)
                        val midPoint = Offset(w * 0.45f, h * 0.68f)
                        val endPoint = Offset(w * 0.72f, h * 0.34f)

                        // 2-part checkmark path calculation
                        val checkPath = Path()
                        if (t > 0f) {
                            checkPath.moveTo(startPoint.x, startPoint.y)
                            if (t <= 0.35f) {
                                val ratio = t / 0.35f
                                val curX = startPoint.x + (midPoint.x - startPoint.x) * ratio
                                val curY = startPoint.y + (midPoint.y - startPoint.y) * ratio
                                checkPath.lineTo(curX, curY)
                            } else {
                                checkPath.lineTo(midPoint.x, midPoint.y)
                                val ratio = (t - 0.35f) / 0.65f
                                val curX = midPoint.x + (endPoint.x - midPoint.x) * ratio
                                val curY = midPoint.y + (endPoint.y - midPoint.y) * ratio
                                checkPath.lineTo(curX, curY)
                            }
                            drawPath(path = checkPath, color = primaryColor, style = stroke)
                        }
                    }
                    "HIGH", "CRITICAL" -> {
                        // Drawing Risk Shield Cross marker
                        val stroke = Stroke(width = 4.5.dp.toPx(), cap = StrokeCap.Round)
                        val cSize = 0.16f // size multiplier from center
                        
                        // Line 1: Top-Left to Bottom-Right
                        if (t > 0f) {
                            val line1T = (t / 0.5f).coerceAtMost(1f)
                            val start1 = Offset(w * (0.5f - cSize), h * (0.5f - cSize))
                            val end1 = Offset(w * (0.5f + cSize), h * (0.5f + cSize))
                            
                            val curX = start1.x + (end1.x - start1.x) * line1T
                            val curY = start1.y + (end1.y - start1.y) * line1T
                            
                            drawLine(
                                color = primaryColor,
                                start = start1,
                                end = Offset(curX, curY),
                                strokeWidth = stroke.width,
                                cap = stroke.cap
                            )
                        }
                        
                        // Line 2: Top-Right to Bottom-Left
                        if (t > 0.5f) {
                            val line2T = ((t - 0.5f) / 0.5f).coerceAtMost(1f)
                            val start2 = Offset(w * (0.5f + cSize), h * (0.5f - cSize))
                            val end2 = Offset(w * (0.5f - cSize), h * (0.5f + cSize))
                            
                            val curX = start2.x + (end2.x - start2.x) * line2T
                            val curY = start2.y + (end2.y - start2.y) * line2T
                            
                            drawLine(
                                color = primaryColor,
                                start = start2,
                                end = Offset(curX, curY),
                                strokeWidth = stroke.width,
                                cap = stroke.cap
                            )
                        }
                    }
                    else -> {
                        // "MEDIUM" - Hazard Triangle and flashing Exclamation Mark
                        val strokeOutline = Stroke(width = 3.dp.toPx(), cap = StrokeCap.Round, join = StrokeJoin.Round)
                        val strokeInner = Stroke(width = 4.dp.toPx(), cap = StrokeCap.Round)

                        // Outer Triangle path draw
                        val p1 = Offset(w * 0.5f, h * 0.24f)
                        val p2 = Offset(w * 0.23f, h * 0.74f)
                        val p3 = Offset(w * 0.77f, h * 0.74f)

                        val trianglePath = Path()
                        if (t > 0f) {
                            trianglePath.moveTo(p1.x, p1.y)
                            if (t <= 0.33f) {
                                val ratio = t / 0.33f
                                trianglePath.lineTo(p1.x + (p2.x - p1.x) * ratio, p1.y + (p2.y - p1.y) * ratio)
                            } else if (t <= 0.66f) {
                                trianglePath.lineTo(p2.x, p2.y)
                                val ratio = (t - 0.33f) / 0.33f
                                trianglePath.lineTo(p2.x + (p3.x - p2.x) * ratio, p2.y + (p3.y - p2.y) * ratio)
                            } else {
                                trianglePath.lineTo(p2.x, p2.y)
                                trianglePath.lineTo(p3.x, p3.y)
                                val ratio = (t - 0.66f) / 0.34f
                                trianglePath.lineTo(p3.x + (p1.x - p3.x) * ratio, p3.y + (p1.y - p3.y) * ratio)
                            }
                            drawPath(path = trianglePath, color = primaryColor, style = strokeOutline)
                        }

                        // Inside exclamation line & dot
                        if (t > 0.8f) {
                            val internalT = (t - 0.8f) / 0.2f
                            
                            // Line portion
                            val lineStart = Offset(w * 0.5f, h * 0.44f)
                            val lineEnd = Offset(w * 0.5f, h * 0.61f)
                            drawLine(
                                color = primaryColor,
                                start = lineStart,
                                end = Offset(lineStart.x, lineStart.y + (lineEnd.y - lineStart.y) * internalT),
                                strokeWidth = strokeInner.width,
                                cap = strokeInner.cap
                            )
                            
                            // Dot Portion
                            if (internalT >= 0.8f) {
                                drawCircle(
                                    color = primaryColor,
                                    radius = 2.dp.toPx(),
                                    center = Offset(w * 0.5f, h * 0.69f)
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

/**
 * Custom extension to apply a very subtle, modern light neon glow shadow
 * when rendering custom vector composites. Keep it clean and elegant.
 */
fun Modifier.shadowLightGlow(color: Color): Modifier = this.drawBehind {
    val sizePx = size
    val paint = Paint().apply {
        this.color = color.copy(alpha = 0.25f)
        this.asFrameworkPaint().apply {
            maskFilter = android.graphics.BlurMaskFilter(24f, android.graphics.BlurMaskFilter.Blur.NORMAL)
        }
    }
    drawContext.canvas.drawCircle(
        center = Offset(sizePx.width / 2f, sizePx.height / 2f),
        radius = (sizePx.width / 2f) - 4f,
        paint = paint
    )
}
