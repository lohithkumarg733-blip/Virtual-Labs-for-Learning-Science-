package com.example.ui.simulations

import androidx.compose.animation.animateColorAsState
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
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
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
import kotlin.math.log10
import kotlin.math.sqrt

@Composable
fun TitrationSimulation(
    language: AppLanguage,
    onLogObservation: (ObservationRow) -> Unit,
    modifier: Modifier = Modifier
) {
    var naohAddedMl by remember { mutableFloatStateOf(0.0f) }
    var flowRateState by remember { mutableIntStateOf(0) } // 0: Closed, 1: Dropwise (0.2 mL/s), 2: Stream (1.0 mL/s)
    var trialCounter by remember { mutableIntStateOf(1) }

    // Smooth continuous droplet animation phase when valve is open
    val infiniteTransition = rememberInfiniteTransition(label = "titration_droplets")
    val dropletPhase by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(
                durationMillis = if (flowRateState == 2) 220 else 450,
                easing = LinearEasing
            ),
            repeatMode = RepeatMode.Restart
        ),
        label = "droplet_phase"
    )

    // Titration chemistry: 10 mL of 0.1 M HCl titrated with 0.1 M NaOH
    // Equivalence point is at exactly 10.0 mL of NaOH
    val acidVolumeMl = 10.0
    val acidMolarity = 0.1
    val baseMolarity = 0.1

    // Live continuous dripping effect
    LaunchedEffect(flowRateState) {
        while (flowRateState > 0 && naohAddedMl < 25.0f) {
            delay(100)
            val inc = when (flowRateState) {
                1 -> 0.02f // Dropwise
                2 -> 0.10f // Stream
                else -> 0f
            }
            naohAddedMl = (naohAddedMl + inc).coerceAtMost(25.0f)
        }
        if (naohAddedMl >= 25.0f) {
            flowRateState = 0
        }
    }

    // Exact strong acid / strong base charge-balance pH calculation (smooth through pH 7.00 at 10.0 mL)
    val totalVolMl = acidVolumeMl + naohAddedMl
    val netAcidExcess = (acidMolarity * acidVolumeMl - baseMolarity * naohAddedMl) / totalVolMl
    val kw = 1e-14
    val hPlus = (netAcidExcess + sqrt(netAcidExcess * netAcidExcess + 4.0 * kw)) / 2.0
    val livePh = (-log10(hPlus.coerceAtLeast(1e-14))).toFloat().coerceIn(1.0f, 13.0f)

    // Solution color in flask: Colorless (water clear) below pH 8.2, permanent light pink above pH 8.2
    val flaskColor by animateColorAsState(
        targetValue = when {
            livePh < 7.0f -> Color(0x33E2E8F0) // Acidic - crystal clear
            livePh < 8.2f -> Color(0x66FBCFE8) // Approaching end point - faint transient blush
            else -> Color(0xCCF472B6) // Basic - permanent indicator pink!
        },
        animationSpec = tween(durationMillis = 300),
        label = "flask_color"
    )

    Column(modifier = modifier.fillMaxWidth()) {
        // pH and Titrant Volume Readout Cards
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
                        text = Strings.pick(language, "NaOH Volume Added", "ಬ್ಯುರೆಟ್ NaOH ಗಾತ್ರ", "मिलाया गया NaOH आयतन"),
                        fontSize = 11.sp,
                        color = Color(0xFF94A3B8)
                    )
                    Text(
                        text = String.format(java.util.Locale.US, "%.2f mL", naohAddedMl),
                        fontFamily = FontFamily.Monospace,
                        fontSize = 17.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF38BDF8)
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
                        text = Strings.pick(language, "Solution pH", "ದ್ರಾವಣದ pH ಮೌಲ್ಯ", "विलयन का pH"),
                        fontSize = 11.sp,
                        color = Color(0xFF94A3B8)
                    )
                    Text(
                        text = String.format(java.util.Locale.US, "pH %.2f", livePh),
                        fontFamily = FontFamily.Monospace,
                        fontSize = 17.sp,
                        fontWeight = FontWeight.Bold,
                        color = if (livePh >= 8.2f) Color(0xFFF472B6) else Color(0xFF34D399)
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(10.dp))

        // 2D Burette & Flask Canvas Apparatus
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
                        .height(220.dp)
                ) {
                    Canvas(modifier = Modifier.matchParentSize()) {
                        val w = size.width
                        val h = size.height

                        val centerX = w * 0.5f

                        // 1. Stand rod on the left
                        drawLine(
                            color = Color(0xFF475569),
                            start = Offset(centerX - 50.dp.toPx(), 10.dp.toPx()),
                            end = Offset(centerX - 50.dp.toPx(), h - 10.dp.toPx()),
                            strokeWidth = 6.dp.toPx()
                        )
                        // Stand clamp
                        drawLine(
                            color = Color(0xFF64748B),
                            start = Offset(centerX - 50.dp.toPx(), 40.dp.toPx()),
                            end = Offset(centerX, 40.dp.toPx()),
                            strokeWidth = 3.dp.toPx()
                        )

                        // 2. Glass Burette Tube (Top half)
                        val buretteWidth = 18.dp.toPx()
                        val buretteTop = 15.dp.toPx()
                        val buretteBottom = 110.dp.toPx()

                        // Burette Liquid Fill Level (dropping as NaOH is added)
                        val maxBuretteVol = 25f
                        val fillFraction = (1f - (naohAddedMl / maxBuretteVol)).coerceIn(0f, 1f)
                        val liquidTop = buretteTop + (1f - fillFraction) * (buretteBottom - buretteTop)

                        // Liquid inside burette
                        drawRect(
                            color = Color(0x8838BDF8),
                            topLeft = Offset(centerX - buretteWidth / 2, liquidTop),
                            size = Size(buretteWidth, buretteBottom - liquidTop)
                        )

                        // Glass borders
                        drawLine(color = Color.White, start = Offset(centerX - buretteWidth / 2, buretteTop), end = Offset(centerX - buretteWidth / 2, buretteBottom), strokeWidth = 2.dp.toPx())
                        drawLine(color = Color.White, start = Offset(centerX + buretteWidth / 2, buretteTop), end = Offset(centerX + buretteWidth / 2, buretteBottom), strokeWidth = 2.dp.toPx())

                        // Burette graduation tick lines
                        for (i in 0..10) {
                            val ty = buretteTop + (i.toFloat() / 10f) * (buretteBottom - buretteTop)
                            drawLine(
                                color = Color(0xCCFFFFFF),
                                start = Offset(centerX + buretteWidth / 2 - 4.dp.toPx(), ty),
                                end = Offset(centerX + buretteWidth / 2, ty),
                                strokeWidth = 1.dp.toPx()
                            )
                        }

                        // Stopcock valve tap
                        val tapY = buretteBottom + 8.dp.toPx()
                        drawCircle(
                            color = if (flowRateState > 0) Color(0xFF10B981) else Color(0xFFEF4444),
                            radius = 6.dp.toPx(),
                            center = Offset(centerX, tapY)
                        )
                        drawLine(
                            color = Color.White,
                            start = Offset(centerX, buretteBottom),
                            end = Offset(centerX, tapY + 12.dp.toPx()),
                            strokeWidth = 3.dp.toPx()
                        )

                        // Falling droplets animation when valve is open
                        if (flowRateState > 0) {
                            val dropletY = tapY + 18.dp.toPx() + dropletPhase * 25.dp.toPx()
                            drawCircle(
                                color = Color(0xFF38BDF8),
                                radius = 3.dp.toPx(),
                                center = Offset(centerX, dropletY)
                            )
                        }

                        // 3. Conical Flask (Bottom half)
                        val flaskTopY = 145.dp.toPx()
                        val flaskBottomY = h - 15.dp.toPx()
                        val flaskNeckW = 20.dp.toPx()
                        val flaskBaseW = 75.dp.toPx()

                        // Flask Path
                        val flaskPath = Path().apply {
                            moveTo(centerX - flaskNeckW / 2, flaskTopY)
                            lineTo(centerX - flaskNeckW / 2, flaskTopY + 15.dp.toPx())
                            lineTo(centerX - flaskBaseW / 2, flaskBottomY)
                            lineTo(centerX + flaskBaseW / 2, flaskBottomY)
                            lineTo(centerX + flaskNeckW / 2, flaskTopY + 15.dp.toPx())
                            lineTo(centerX + flaskNeckW / 2, flaskTopY)
                            close()
                        }

                        // Fill flask with reacting solution
                        drawPath(path = flaskPath, color = flaskColor)

                        // Glass outline
                        drawPath(path = flaskPath, color = Color.White, style = Stroke(width = 2.dp.toPx(), cap = StrokeCap.Round))

                        // Swirling bubble inside flask
                        if (flowRateState > 0) {
                            drawCircle(
                                color = Color(0x66FFFFFF),
                                radius = 2.dp.toPx(),
                                center = Offset(centerX - 10.dp.toPx(), flaskBottomY - 12.dp.toPx())
                            )
                            drawCircle(
                                color = Color(0x66FFFFFF),
                                radius = 2.dp.toPx(),
                                center = Offset(centerX + 12.dp.toPx(), flaskBottomY - 18.dp.toPx())
                            )
                        }
                    }

                    // Equivalence Indicator Banner
                    if (livePh >= 8.2f) {
                        Box(
                            modifier = Modifier
                                .align(Alignment.TopEnd)
                                .background(Color(0xFF9D174D), RoundedCornerShape(8.dp))
                                .border(1.dp, Color(0xFFF472B6), RoundedCornerShape(8.dp))
                                .padding(horizontal = 8.dp, vertical = 4.dp)
                        ) {
                            Text(
                                text = Strings.pick(language, "Endpoint Reached! (Pink)", "ಅಂತಿಮ ತಟಸ್ಥ ಬಿಂದು ತಲುಪಿದೆ!", "अंतिम बिंदु प्राप्त हुआ! (गुलाबी)"),
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFFFCE7F3)
                            )
                        }
                    }
                }

                // Stopcock Flow Controls
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    OutlinedButton(
                        onClick = { flowRateState = 0 },
                        modifier = Modifier
                            .weight(1f)
                            .testTag("stopcock_stop"),
                        shape = RoundedCornerShape(8.dp),
                        colors = ButtonDefaults.outlinedButtonColors(
                            containerColor = if (flowRateState == 0) Color(0xFF7F1D1D) else Color.Transparent
                        )
                    ) {
                        Icon(Icons.Default.Stop, contentDescription = "Close Tap", modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(if (language == AppLanguage.KN) "ಮುಚ್ಚಿ" else "Close Tap", fontSize = 11.sp)
                    }

                    OutlinedButton(
                        onClick = { flowRateState = 1 },
                        modifier = Modifier
                            .weight(1f)
                            .testTag("stopcock_dropwise"),
                        shape = RoundedCornerShape(8.dp),
                        colors = ButtonDefaults.outlinedButtonColors(
                            containerColor = if (flowRateState == 1) Color(0xFF065F46) else Color.Transparent
                        )
                    ) {
                        Text(if (language == AppLanguage.KN) "ಹನಿ ಹನಿಯಾಗಿ" else "Dropwise", fontSize = 11.sp)
                    }

                    OutlinedButton(
                        onClick = { flowRateState = 2 },
                        modifier = Modifier
                            .weight(1f)
                            .testTag("stopcock_stream"),
                        shape = RoundedCornerShape(8.dp),
                        colors = ButtonDefaults.outlinedButtonColors(
                            containerColor = if (flowRateState == 2) Color(0xFF0369A1) else Color.Transparent
                        )
                    ) {
                        Text(if (language == AppLanguage.KN) "ಧಾರೆಯಾಗಿ" else "Stream", fontSize = 11.sp)
                    }

                    OutlinedButton(
                        onClick = {
                            naohAddedMl = 0f
                            flowRateState = 0
                        },
                        modifier = Modifier
                            .size(44.dp)
                            .testTag("reset_titration_btn"),
                        shape = RoundedCornerShape(8.dp)
                    ) {
                        Icon(Icons.Default.Refresh, contentDescription = "Reset", modifier = Modifier.size(18.dp))
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(10.dp))

        // Log observation button (requires NaOH > 0 mL added)
        val canLogTitration = naohAddedMl > 0.0f
        Button(
            onClick = {
                val consumed = naohAddedMl.toDouble()
                val calcHclMolarity = (baseMolarity * consumed) / acidVolumeMl
                onLogObservation(
                    ObservationRow(
                        trialNumber = 0,
                        val1 = trialCounter.toDouble(),
                        val2 = consumed,
                        val3 = calcHclMolarity,
                        label1 = "Trial #",
                        label2 = "NaOH Used (mL)",
                        label3 = "HCl Molarity (M)"
                    )
                )
                trialCounter += 1
            },
            enabled = canLogTitration,
            modifier = Modifier
                .fillMaxWidth()
                .testTag("log_titration_btn"),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFF007A87),
                disabledContainerColor = Color(0xFF1E293B),
                disabledContentColor = Color(0xFF64748B)
            ),
            shape = RoundedCornerShape(10.dp)
        ) {
            Icon(Icons.Default.Add, contentDescription = "Log Data")
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = if (canLogTitration) {
                    Strings.get("log_reading", language)
                } else if (language == AppLanguage.KN) {
                    "ದಾಖಲಿಸಲು NaOH ಸೇರಿಸಿ"
                } else {
                    "Add NaOH before logging trial"
                },
                fontWeight = FontWeight.Bold,
                fontSize = 13.sp
            )
        }
    }
}
