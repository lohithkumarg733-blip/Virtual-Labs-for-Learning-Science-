package com.example.ui.simulations

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Stop
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.AppLanguage
import com.example.model.ObservationRow
import com.example.model.Strings
import kotlinx.coroutines.delay
import kotlin.math.roundToInt

@Composable
fun PhotosynthesisSimulation(
    language: AppLanguage,
    onLogObservation: (ObservationRow) -> Unit,
    modifier: Modifier = Modifier
) {
    var lampDistanceCm by remember { mutableFloatStateOf(20.0f) } // 10 to 80 cm
    var timerRunning by remember { mutableStateOf(false) }
    var secondsLeft by remember { mutableIntStateOf(60) }
    var countedBubbles by remember { mutableIntStateOf(0) }

    // Rate: bubbles per minute = 60 * (20 / d)^2
    val bubbleRatePerMin = (60.0f * (20.0f / lampDistanceCm) * (20.0f / lampDistanceCm)).coerceIn(4f, 120f)
    val msPerBubble = (60000f / bubbleRatePerMin).toLong()
    val currentMsPerBubble by rememberUpdatedState(msPerBubble)

    // Smooth rising oxygen bubble animation driven by Compose transition
    val infiniteTransition = rememberInfiniteTransition(label = "oxygen_bubbles")
    val bubbleAnimT by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(
                durationMillis = (60000f / bubbleRatePerMin).toInt().coerceIn(450, 2500),
                easing = LinearEasing
            ),
            repeatMode = RepeatMode.Restart
        ),
        label = "bubble_anim"
    )

    // 60-second timer and accumulator-based bubble generator (preserves phase across slider moves)
    LaunchedEffect(timerRunning) {
        var msAccumulatedForSecond = 0L
        var msAccumulatedForBubble = 0L
        val tickMs = 50L
        while (timerRunning && secondsLeft > 0) {
            delay(tickMs)
            msAccumulatedForSecond += tickMs
            msAccumulatedForBubble += tickMs
            if (msAccumulatedForSecond >= 1000L) {
                msAccumulatedForSecond -= 1000L
                secondsLeft -= 1
            }
            val interval = currentMsPerBubble.coerceAtLeast(tickMs)
            while (msAccumulatedForBubble >= interval) {
                msAccumulatedForBubble -= interval
                countedBubbles += 1
            }
        }
        if (secondsLeft == 0) {
            timerRunning = false
        }
    }

    Column(modifier = modifier.fillMaxWidth()) {
        // Readout Stats
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Card(
                shape = RoundedCornerShape(12.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFF0F172A)),
                border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFF1E293B)),
                modifier = Modifier.weight(1f)
            ) {
                Column(modifier = Modifier.padding(10.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        text = Strings.pick(language, "60s Timer", "೬೦ಸೆ. ಟೈಮರ್", "60 सेकंड टाइमर"),
                        fontSize = 11.sp,
                        color = Color(0xFF94A3B8)
                    )
                    Text(
                        text = "${secondsLeft}s",
                        fontFamily = FontFamily.Monospace,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = if (secondsLeft <= 10) Color(0xFFEF4444) else Color(0xFF38BDF8)
                    )
                }
            }

            Card(
                shape = RoundedCornerShape(12.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFF0F172A)),
                border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFF1E293B)),
                modifier = Modifier.weight(1f)
            ) {
                Column(modifier = Modifier.padding(10.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        text = Strings.pick(language, "O₂ Bubble Count", "ಗುಳ್ಳೆಗಳ ಎಣಿಕೆ (O₂)", "O₂ बुलबुलों की संख्या"),
                        fontSize = 11.sp,
                        color = Color(0xFF94A3B8)
                    )
                    Text(
                        text = "$countedBubbles",
                        fontFamily = FontFamily.Monospace,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF34D399)
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(10.dp))

        // 2D Beaker & Elodea Plant Canvas
        Card(
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = Color(0xFF070D18)),
            border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFF1E3A5F)),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(12.dp)) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(200.dp)
                ) {
                    Canvas(modifier = Modifier.matchParentSize()) {
                        val w = size.width
                        val h = size.height

                        // Beaker on the right side
                        val beakerW = 110.dp.toPx()
                        val beakerH = 130.dp.toPx()
                        val beakerX = w * 0.65f
                        val beakerY = h - beakerH - 15.dp.toPx()

                        // Water fill
                        drawRect(
                            color = Color(0x3300E5FF),
                            topLeft = Offset(beakerX - beakerW / 2 + 3f, beakerY + 15.dp.toPx()),
                            size = androidx.compose.ui.geometry.Size(beakerW - 6f, beakerH - 15.dp.toPx())
                        )

                        // Beaker glass lines
                        drawLine(color = Color.White, start = Offset(beakerX - beakerW / 2, beakerY), end = Offset(beakerX - beakerW / 2, beakerY + beakerH), strokeWidth = 2.dp.toPx())
                        drawLine(color = Color.White, start = Offset(beakerX - beakerW / 2, beakerY + beakerH), end = Offset(beakerX + beakerW / 2, beakerY + beakerH), strokeWidth = 2.dp.toPx())
                        drawLine(color = Color.White, start = Offset(beakerX + beakerW / 2, beakerY), end = Offset(beakerX + beakerW / 2, beakerY + beakerH), strokeWidth = 2.dp.toPx())

                        // Inverted funnel outline
                        val funnelTopY = beakerY + 50.dp.toPx()
                        val funnelBottomY = beakerY + beakerH - 10.dp.toPx()
                        val funnelBaseW = 80.dp.toPx()

                        val funnelPath = Path().apply {
                            moveTo(beakerX, funnelTopY - 20.dp.toPx())
                            lineTo(beakerX, funnelTopY)
                            lineTo(beakerX - funnelBaseW / 2, funnelBottomY)
                            lineTo(beakerX + funnelBaseW / 2, funnelBottomY)
                            lineTo(beakerX, funnelTopY)
                            close()
                        }
                        drawPath(funnelPath, color = Color(0x22FFFFFF))
                        drawPath(funnelPath, color = Color(0x88FFFFFF), style = Stroke(width = 1.5.dp.toPx()))

                        // Submerged Green Elodea Plant Twig
                        val plantBottom = funnelBottomY - 5.dp.toPx()
                        drawLine(color = Color(0xFF15803D), start = Offset(beakerX, plantBottom), end = Offset(beakerX, plantBottom - 25.dp.toPx()), strokeWidth = 4.dp.toPx())
                        drawCircle(color = Color(0xFF22C55E), radius = 6.dp.toPx(), center = Offset(beakerX - 8.dp.toPx(), plantBottom - 10.dp.toPx()))
                        drawCircle(color = Color(0xFF22C55E), radius = 6.dp.toPx(), center = Offset(beakerX + 8.dp.toPx(), plantBottom - 18.dp.toPx()))

                        // Inverted test tube over funnel stem
                        val tubeW = 16.dp.toPx()
                        val tubeTop = beakerY + 10.dp.toPx()
                        val tubeBottom = funnelTopY
                        drawLine(color = Color.White, start = Offset(beakerX - tubeW / 2, tubeTop), end = Offset(beakerX - tubeW / 2, tubeBottom), strokeWidth = 1.5.dp.toPx())
                        drawLine(color = Color.White, start = Offset(beakerX + tubeW / 2, tubeTop), end = Offset(beakerX + tubeW / 2, tubeBottom), strokeWidth = 1.5.dp.toPx())
                        drawArc(color = Color.White, startAngle = 180f, sweepAngle = 180f, useCenter = false, topLeft = Offset(beakerX - tubeW / 2, tubeTop - 4.dp.toPx()), size = androidx.compose.ui.geometry.Size(tubeW, 8.dp.toPx()), style = Stroke(1.5.dp.toPx()))

                        // Rising oxygen bubbles animation
                        val animT = bubbleAnimT
                        val b1Y = plantBottom - 25.dp.toPx() - (animT * 40.dp.toPx())
                        val b2Y = plantBottom - 15.dp.toPx() - (((animT + 0.5f) % 1f) * 40.dp.toPx())
                        drawCircle(color = Color.White, radius = 2.5.dp.toPx(), center = Offset(beakerX, b1Y))
                        drawCircle(color = Color.White, radius = 2.0.dp.toPx(), center = Offset(beakerX + 1f, b2Y))

                        // 2. Light Lamp on the left side
                        // Distance scales position
                        val lampX = (beakerX - 40.dp.toPx() - (lampDistanceCm / 80f) * (w * 0.45f)).coerceAtLeast(20.dp.toPx())
                        val lampY = beakerY + 40.dp.toPx()

                        // Lamp bulb & cone of light
                        val lightAlpha = (20f / lampDistanceCm).coerceIn(0.2f, 0.9f)
                        drawCircle(color = Color(0xFFFFD54F), radius = 14.dp.toPx(), center = Offset(lampX, lampY))
                        drawCircle(color = Color(0xFFFFFBEB), radius = 8.dp.toPx(), center = Offset(lampX, lampY))

                        // Light cone path
                        val conePath = Path().apply {
                            moveTo(lampX, lampY)
                            lineTo(beakerX - beakerW / 2, beakerY)
                            lineTo(beakerX - beakerW / 2, beakerY + beakerH)
                            close()
                        }
                        drawPath(conePath, color = Color(0xFFFFD54F).copy(alpha = lightAlpha * 0.35f))
                    }

                    // Distance indicator label
                    Text(
                        text = String.format(java.util.Locale.US, "Distance d = %.0f cm", lampDistanceCm),
                        fontFamily = FontFamily.Monospace,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFFFBBF24),
                        modifier = Modifier
                            .align(Alignment.TopStart)
                            .padding(8.dp)
                    )
                }

                // Distance Slider
                Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = Strings.pick(language, "Lamp Distance (d):", "ಲ್ಯಾಂಪ್ ನ ದೂರ (Lamp Distance):", "लैंप की दूरी (Lamp Distance):"),
                        fontSize = 12.sp,
                        color = Color(0xFFE2E8F0),
                        modifier = Modifier.weight(1f)
                    )
                    Text(
                        text = String.format(java.util.Locale.US, "%.0f cm", lampDistanceCm),
                        fontFamily = FontFamily.Monospace,
                        fontWeight = FontWeight.Bold,
                        fontSize = 12.sp,
                        color = Color(0xFFFBBF24)
                    )
                }
                Slider(
                    value = lampDistanceCm,
                    onValueChange = { lampDistanceCm = it },
                    valueRange = 10f..80f,
                    steps = 14,
                    modifier = Modifier.testTag("distance_slider"),
                    colors = SliderDefaults.colors(
                        thumbColor = Color(0xFFFBBF24),
                        activeTrackColor = Color(0xFFD97706)
                    )
                )

                // Timer buttons
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    OutlinedButton(
                        onClick = {
                            if (!timerRunning && secondsLeft == 0) {
                                secondsLeft = 60
                                countedBubbles = 0
                            }
                            timerRunning = !timerRunning
                        },
                        modifier = Modifier
                            .weight(1f)
                            .testTag("toggle_bubble_timer"),
                        shape = RoundedCornerShape(8.dp)
                    ) {
                        Icon(if (timerRunning) Icons.Default.Stop else Icons.Default.PlayArrow, contentDescription = "Timer")
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = if (timerRunning) {
                                if (language == AppLanguage.KN) "೬೦ಸೆ ನಿಲ್ಲಿಸಿ" else "Stop 60s"
                            } else {
                                if (language == AppLanguage.KN) "೬೦ಸೆ ಪ್ರಾರಂಭಿಸಿ" else "Start 60s"
                            },
                            fontSize = 11.sp
                        )
                    }

                    OutlinedButton(
                        onClick = {
                            timerRunning = false
                            secondsLeft = 60
                            countedBubbles = 0
                        },
                        modifier = Modifier
                            .weight(1f)
                            .testTag("reset_bubble_timer"),
                        shape = RoundedCornerShape(8.dp)
                    ) {
                        Icon(Icons.Default.Refresh, contentDescription = "Reset")
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(if (language == AppLanguage.KN) "ಮರುಹೊಂದಿಸಿ" else "Reset", fontSize = 11.sp)
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(10.dp))

        // Log observation button (normalizes partial timer runs to bubbles/min)
        Button(
            onClick = {
                val elapsedSeconds = 60 - secondsLeft
                val rate = when {
                    elapsedSeconds > 0 && countedBubbles > 0 ->
                        (countedBubbles * 60.0 / elapsedSeconds).roundToInt()
                    else -> bubbleRatePerMin.roundToInt()
                }
                onLogObservation(
                    ObservationRow(
                        trialNumber = 0,
                        val1 = lampDistanceCm.toDouble(),
                        val2 = rate.toDouble(),
                        val3 = (1.0 / (lampDistanceCm * lampDistanceCm)) * 10000.0,
                        label1 = "Distance (cm)",
                        label2 = "Bubbles/min",
                        label3 = "Intensity (10⁴/d²)"
                    )
                )
            },
            modifier = Modifier
                .fillMaxWidth()
                .testTag("log_photosynthesis_btn"),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF007A87)),
            shape = RoundedCornerShape(10.dp)
        ) {
            Icon(Icons.Default.Add, contentDescription = "Log Data")
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = Strings.get("log_reading", language),
                fontWeight = FontWeight.Bold,
                fontSize = 13.sp
            )
        }
    }
}
