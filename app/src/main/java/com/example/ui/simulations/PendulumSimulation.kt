package com.example.ui.simulations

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
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableDoubleStateOf
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.setValue
import androidx.compose.runtime.withFrameNanos
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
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
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin
import kotlin.math.sqrt

@Composable
fun PendulumSimulation(
    language: AppLanguage,
    onLogObservation: (ObservationRow) -> Unit,
    modifier: Modifier = Modifier
) {
    var lengthM by remember { mutableFloatStateOf(0.8f) } // 0.2 to 1.5 m
    var selectedGravity by remember { mutableFloatStateOf(9.8f) } // 9.8 Earth, 1.6 Moon, 24.8 Jupiter
    var initialAngleDeg by remember { mutableFloatStateOf(10.0f) }

    // Simulation running state
    var isRunning by remember { mutableStateOf(true) }
    var elapsedTimeMs by remember { mutableLongStateOf(0L) }
    var phaseRad by remember { mutableDoubleStateOf(0.0) }
    var currentAngleDeg by remember { mutableFloatStateOf(10.0f) }

    // Theoretical period: T = 2 * PI * sqrt(L / g)
    val theoreticalPeriod = 2.0 * PI * sqrt(lengthM / selectedGravity.toDouble())
    val omega = 2.0 * PI / theoreticalPeriod
    val currentOmega by rememberUpdatedState(omega)
    val currentInitialAngle by rememberUpdatedState(initialAngleDeg)

    // Continuous frame-accurate ticker loop (preserves phase across L/g changes)
    LaunchedEffect(isRunning) {
        var lastFrameNanos = withFrameNanos { it }
        while (isRunning) {
            val nowNanos = withFrameNanos { it }
            val dtSec = ((nowNanos - lastFrameNanos).coerceIn(0L, 100_000_000L)) / 1_000_000_000.0
            lastFrameNanos = nowNanos
            elapsedTimeMs += (dtSec * 1000.0).toLong()
            phaseRad += currentOmega * dtSec
            currentAngleDeg = (currentInitialAngle * cos(phaseRad)).toFloat()
        }
    }

    val oscillationsCount = (phaseRad / (2.0 * PI)).toInt()

    Column(modifier = modifier.fillMaxWidth()) {
        // Digital Timer & Readout Banner
        Card(
            shape = RoundedCornerShape(14.dp),
            colors = CardDefaults.cardColors(containerColor = Color(0xFF0F172A)),
            border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFF1E293B)),
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(12.dp),
                horizontalArrangement = Arrangement.SpaceAround,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        text = Strings.pick(language, "Stopwatch Time", "ಸ್ಟಾಪ್ ವಾಚ್ ಕಾಲ", "स्टॉपवॉच समय"),
                        fontSize = 11.sp,
                        color = Color(0xFF94A3B8)
                    )
                    Text(
                        text = String.format(java.util.Locale.US, "%.2f s", elapsedTimeMs / 1000.0),
                        fontFamily = FontFamily.Monospace,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF00E5FF)
                    )
                }

                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        text = Strings.pick(language, "Oscillations", "ಆವರ್ತನಗಳು", "दोलन"),
                        fontSize = 11.sp,
                        color = Color(0xFF94A3B8)
                    )
                    Text(
                        text = "$oscillationsCount",
                        fontFamily = FontFamily.Monospace,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFFFBBF24)
                    )
                }

                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        text = Strings.pick(language, "Period (T)", "ಆವರ್ತನಾ ಕಾಲ (T)", "आवर्त काल (T)"),
                        fontSize = 11.sp,
                        color = Color(0xFF94A3B8)
                    )
                    Text(
                        text = String.format(java.util.Locale.US, "%.2f s", theoreticalPeriod),
                        fontFamily = FontFamily.Monospace,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF34D399)
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(10.dp))

        // 2D Oscillating Pendulum Canvas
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

                        val pivotX = w / 2f
                        val pivotY = 24.dp.toPx()

                        // Rigid Stand Support Bar
                        drawLine(
                            color = Color(0xFF64748B),
                            start = Offset(pivotX - 60.dp.toPx(), pivotY),
                            end = Offset(pivotX + 60.dp.toPx(), pivotY),
                            strokeWidth = 6.dp.toPx(),
                            cap = StrokeCap.Round
                        )
                        // Stand Pivot clamp
                        drawCircle(
                            color = Color(0xFF38BDF8),
                            radius = 6.dp.toPx(),
                            center = Offset(pivotX, pivotY)
                        )

                        // String length scaling
                        val visualLengthPx = (80.dp.toPx() + (lengthM / 1.5f) * 70.dp.toPx()).coerceAtMost(h - 45.dp.toPx())
                        val angleRad = currentAngleDeg * (PI / 180.0)

                        val bobX = (pivotX + visualLengthPx * sin(angleRad)).toFloat()
                        val bobY = (pivotY + visualLengthPx * cos(angleRad)).toFloat()

                        // Trajectory Guide arc (sweeping from -initialAngleDeg to +initialAngleDeg)
                        val arcRadius = visualLengthPx
                        drawArc(
                            color = Color(0x4438BDF8),
                            startAngle = 90f - initialAngleDeg,
                            sweepAngle = initialAngleDeg * 2f,
                            useCenter = false,
                            topLeft = Offset(pivotX - arcRadius, pivotY - arcRadius),
                            size = Size(arcRadius * 2f, arcRadius * 2f),
                            style = Stroke(
                                width = 1.5.dp.toPx(),
                                pathEffect = androidx.compose.ui.graphics.PathEffect.dashPathEffect(floatArrayOf(6f, 6f))
                            )
                        )

                        drawLine(
                            color = Color(0x3364748B),
                            start = Offset(pivotX, pivotY),
                            end = Offset(pivotX, pivotY + visualLengthPx),
                            strokeWidth = 1.dp.toPx(),
                            pathEffect = androidx.compose.ui.graphics.PathEffect.dashPathEffect(floatArrayOf(8f, 8f))
                        )

                        // Pendulum String
                        drawLine(
                            color = Color(0xFFCBD5E1),
                            start = Offset(pivotX, pivotY),
                            end = Offset(bobX, bobY),
                            strokeWidth = 2.dp.toPx()
                        )

                        // Brass Bob with 3D gradient look
                        drawCircle(
                            brush = Brush.radialGradient(
                                colors = listOf(Color(0xFFFEF08A), Color(0xFFEAB308), Color(0xFF713F12)),
                                center = Offset(bobX - 4.dp.toPx(), bobY - 4.dp.toPx()),
                                radius = 16.dp.toPx()
                            ),
                            radius = 14.dp.toPx(),
                            center = Offset(bobX, bobY)
                        )
                    }

                    // Angle badge
                    Text(
                        text = String.format(java.util.Locale.US, "θ = %.1f°", currentAngleDeg),
                        fontFamily = FontFamily.Monospace,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF94A3B8),
                        modifier = Modifier
                            .align(Alignment.TopEnd)
                            .padding(8.dp)
                    )
                }

                // Controls row: Play/Pause/Reset
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    OutlinedButton(
                        onClick = { isRunning = !isRunning },
                        modifier = Modifier
                            .weight(1f)
                            .testTag("toggle_oscillation_btn"),
                        shape = RoundedCornerShape(8.dp)
                    ) {
                        Icon(
                            imageVector = if (isRunning) Icons.Default.Pause else Icons.Default.PlayArrow,
                            contentDescription = "Play/Pause"
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = if (isRunning) {
                                if (language == AppLanguage.KN) "ವಿರಾಮ" else "Pause"
                            } else {
                                if (language == AppLanguage.KN) "ಮುಂದುವರಿಸಿ" else "Resume"
                            },
                            fontSize = 12.sp
                        )
                    }

                    OutlinedButton(
                        onClick = {
                            elapsedTimeMs = 0L
                            phaseRad = 0.0
                            currentAngleDeg = initialAngleDeg
                        },
                        modifier = Modifier
                            .weight(1f)
                            .testTag("reset_timer_btn"),
                        shape = RoundedCornerShape(8.dp)
                    ) {
                        Icon(Icons.Default.Refresh, contentDescription = "Reset")
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(if (language == AppLanguage.KN) "ಮರುಹೊಂದಿಸಿ" else "Reset", fontSize = 12.sp)
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(10.dp))

        // Adjusters
        Card(
            shape = RoundedCornerShape(14.dp),
            colors = CardDefaults.cardColors(containerColor = Color(0xFF0F172A)),
            border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFF1E293B)),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(12.dp)) {
                // Length Slider
                Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = Strings.pick(language, "Pendulum Length (L):", "ಲೋಲಕದ ಉದ್ದ (Length L):", "लोलक की लंबाई (Length L):"),
                        fontSize = 12.sp,
                        color = Color(0xFFE2E8F0),
                        modifier = Modifier.weight(1f)
                    )
                    Text(
                        text = String.format(java.util.Locale.US, "%.2f m", lengthM),
                        fontFamily = FontFamily.Monospace,
                        fontWeight = FontWeight.Bold,
                        fontSize = 12.sp,
                        color = Color(0xFF00E5FF)
                    )
                }
                Slider(
                    value = lengthM,
                    onValueChange = { lengthM = it },
                    valueRange = 0.2f..1.5f,
                    modifier = Modifier.testTag("length_slider"),
                    colors = SliderDefaults.colors(
                        thumbColor = Color(0xFF00E5FF),
                        activeTrackColor = Color(0xFF007A87)
                    )
                )

                // Initial Angle Slider (small-angle regime)
                Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = if (language == AppLanguage.KN) "ಆರಂಭಿಕ ಕೋನ (Amplitude θ):" else "Release Angle (θ):",
                        fontSize = 12.sp,
                        color = Color(0xFFE2E8F0),
                        modifier = Modifier.weight(1f)
                    )
                    Text(
                        text = String.format(java.util.Locale.US, "%.0f°", initialAngleDeg),
                        fontFamily = FontFamily.Monospace,
                        fontWeight = FontWeight.Bold,
                        fontSize = 12.sp,
                        color = Color(0xFFFBBF24)
                    )
                }
                Slider(
                    value = initialAngleDeg,
                    onValueChange = {
                        initialAngleDeg = it
                        if (!isRunning) {
                            currentAngleDeg = (it * cos(phaseRad)).toFloat()
                        }
                    },
                    valueRange = 5f..20f,
                    steps = 14,
                    modifier = Modifier.testTag("angle_slider"),
                    colors = SliderDefaults.colors(
                        thumbColor = Color(0xFFFBBF24),
                        activeTrackColor = Color(0xFFD97706)
                    )
                )

                // Gravity Selector Chips
                Text(
                    text = Strings.pick(language, "Gravitational Field (g):", "ಗುರುತ್ವಾಕರ್ಷಣ ಪರಿಸರ (Environment):", "गुरुत्वाकर्षण क्षेत्र (g):"),
                    fontSize = 11.sp,
                    color = Color(0xFF94A3B8)
                )
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    listOf(
                        listOf(9.8f, "Earth (9.8 m/s²)", "ಭೂಮಿ (9.8)", "पृथ्वी (9.8)"),
                        listOf(1.6f, "Moon (1.6 m/s²)", "ಚಂದ್ರ (1.6)", "चंद्रमा (1.6)"),
                        listOf(24.8f, "Jupiter (24.8 m/s²)", "ಗುರು (24.8)", "बृहस्पति (24.8)")
                    ).forEach { item ->
                        val gVal = item[0] as Float
                        val isSel = selectedGravity == gVal
                        FilterChip(
                            selected = isSel,
                            onClick = { selectedGravity = gVal },
                            label = { Text(Strings.pick(language, item[1] as String, item[2] as String, item[3] as String), fontSize = 11.sp) },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = Color(0xFF007A87),
                                selectedLabelColor = Color.White
                            )
                        )
                    }
                }

                Spacer(modifier = Modifier.height(10.dp))

                // Log observation button
                Button(
                    onClick = {
                        val tVal = theoreticalPeriod
                        val tSq = tVal * tVal
                        onLogObservation(
                            ObservationRow(
                                trialNumber = 0,
                                val1 = lengthM.toDouble(),
                                val2 = tSq,
                                val3 = tVal,
                                label1 = "Length (L)",
                                label2 = "Period² (T²)",
                                label3 = "Period (T)"
                            )
                        )
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("log_pendulum_btn"),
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
    }
}
