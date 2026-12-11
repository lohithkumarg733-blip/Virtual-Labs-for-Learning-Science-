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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Power
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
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
import com.example.ui.components.ScientificMeter

@Composable
fun OhmsLawSimulation(
    language: AppLanguage,
    onLogObservation: (ObservationRow) -> Unit,
    modifier: Modifier = Modifier
) {
    var supplyVoltage by remember { mutableFloatStateOf(6.0f) } // 0 to 12V
    var rheostatResistance by remember { mutableFloatStateOf(10.0f) } // 1 to 50 ohms
    var isSwitchClosed by remember { mutableStateOf(true) }

    val testWireResistance = 10.0f // Standard 10 ohm nichrome wire
    val totalResistance = rheostatResistance + testWireResistance

    // Circuit calculations
    val currentAmp = if (isSwitchClosed) supplyVoltage / totalResistance else 0f
    val measuredVoltage = if (isSwitchClosed) currentAmp * testWireResistance else 0f
    val powerWatts = currentAmp * measuredVoltage

    // Electron flow animation
    val infiniteTransition = rememberInfiniteTransition(label = "electrons")
    val phase by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(
                durationMillis = if (currentAmp > 0f) (1200 / (currentAmp.coerceAtLeast(0.1f))).toInt().coerceIn(250, 3000) else 10000,
                easing = LinearEasing
            ),
            repeatMode = RepeatMode.Restart
        ),
        label = "phase"
    )

    Column(modifier = modifier.fillMaxWidth()) {
        // Meters Row
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            ScientificMeter(
                title = Strings.pick(language, "Voltmeter (V)", "ವೋಲ್ಟ್ ಮೀಟರ್ (V)", "वोल्टमीटर (V)"),
                value = measuredVoltage,
                minValue = 0f,
                maxValue = 12f,
                unit = "V",
                needleColor = Color(0xFF38BDF8),
                modifier = Modifier.weight(1f)
            )

            ScientificMeter(
                title = Strings.pick(language, "Ammeter (I)", "ಅಮ್ಮೀಟರ್ (I)", "अमीटर (I)"),
                value = currentAmp,
                minValue = 0f,
                maxValue = 1.5f,
                unit = "A",
                needleColor = Color(0xFFF59E0B),
                modifier = Modifier.weight(1f)
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        // 2D Circuit Schematic Canvas
        Card(
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = Color(0xFF0F172A)),
            border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFF1E293B)),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(12.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = Strings.pick(language, "Electric Circuit Schematic", "ವಿದ್ಯುತ್ ಮಂಡಲ (Interactive Circuit)", "विद्युत परिपथ (Interactive Circuit)"),
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFFE2E8F0)
                    )
                    Spacer(modifier = Modifier.weight(1f))
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            text = if (language == AppLanguage.KN) {
                                if (isSwitchClosed) "ಮಂಡಲ ಮುಚ್ಚಿದೆ (ON)" else "ಮಂಡಲ ತೆರೆದಿದೆ (OFF)"
                            } else {
                                if (isSwitchClosed) "CIRCUIT CLOSED (ON)" else "CIRCUIT OPEN (OFF)"
                            },
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold,
                            color = if (isSwitchClosed) Color(0xFF10B981) else Color(0xFFEF4444)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Switch(
                            checked = isSwitchClosed,
                            onCheckedChange = { isSwitchClosed = it },
                            modifier = Modifier.testTag("circuit_switch"),
                            colors = SwitchDefaults.colors(
                                checkedThumbColor = Color(0xFF10B981),
                                checkedTrackColor = Color(0xFF064E3B)
                            )
                        )
                    }
                }

                Spacer(modifier = Modifier.height(8.dp))

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(180.dp)
                        .background(Color(0xFF070D18), RoundedCornerShape(10.dp))
                        .border(1.dp, Color(0xFF1E3A5F), RoundedCornerShape(10.dp))
                ) {
                    Canvas(modifier = Modifier.matchParentSize()) {
                        val w = size.width
                        val h = size.height

                        val padX = w * 0.12f
                        val padY = h * 0.15f
                        val rectW = w - 2 * padX
                        val rectH = h - 2 * padY

                        val wireColor = if (isSwitchClosed) Color(0xFF38BDF8) else Color(0xFF475569)

                        // Outer Loop Wires
                        drawRect(
                            color = wireColor,
                            topLeft = Offset(padX, padY),
                            size = Size(rectW, rectH),
                            style = Stroke(width = 3.dp.toPx())
                        )

                        // 1. Battery Supply (Left vertical wire midpoint)
                        val batX = padX
                        val batY = padY + rectH * 0.5f
                        drawRect(
                            color = Color(0xFF070D18),
                            topLeft = Offset(batX - 10.dp.toPx(), batY - 20.dp.toPx()),
                            size = Size(20.dp.toPx(), 40.dp.toPx())
                        )
                        drawLine(
                            color = Color(0xFFFBBF24),
                            start = Offset(batX - 14.dp.toPx(), batY - 10.dp.toPx()),
                            end = Offset(batX + 14.dp.toPx(), batY - 10.dp.toPx()),
                            strokeWidth = 3.5.dp.toPx()
                        )
                        drawLine(
                            color = Color(0xFFFBBF24),
                            start = Offset(batX - 7.dp.toPx(), batY + 10.dp.toPx()),
                            end = Offset(batX + 7.dp.toPx(), batY + 10.dp.toPx()),
                            strokeWidth = 3.5.dp.toPx()
                        )

                        // 2. Rheostat (Top horizontal branch)
                        val rheoX = padX + rectW * 0.5f
                        val rheoY = padY
                        drawRect(
                            color = Color(0xFF070D18),
                            topLeft = Offset(rheoX - 25.dp.toPx(), rheoY - 10.dp.toPx()),
                            size = Size(50.dp.toPx(), 20.dp.toPx())
                        )
                        drawRoundRect(
                            color = Color(0xFFD97706),
                            topLeft = Offset(rheoX - 22.dp.toPx(), rheoY - 7.dp.toPx()),
                            size = Size(44.dp.toPx(), 14.dp.toPx()),
                            cornerRadius = androidx.compose.ui.geometry.CornerRadius(4f, 4f)
                        )
                        // Arrow for variable rheostat wiper
                        drawLine(
                            color = Color.White,
                            start = Offset(rheoX, rheoY + 14.dp.toPx()),
                            end = Offset(rheoX - 10.dp.toPx(), rheoY - 14.dp.toPx()),
                            strokeWidth = 2.dp.toPx()
                        )

                        // 3. Test Resistor Wire & Voltmeter parallel (Right vertical branch)
                        val resX = padX + rectW
                        val resY = padY + rectH * 0.5f
                        drawRect(
                            color = Color(0xFF070D18),
                            topLeft = Offset(resX - 8.dp.toPx(), resY - 25.dp.toPx()),
                            size = Size(16.dp.toPx(), 50.dp.toPx())
                        )
                        // Resistor coil zig-zag
                        drawLine(color = Color(0xFFE11D48), start = Offset(resX, resY - 25.dp.toPx()), end = Offset(resX - 6.dp.toPx(), resY - 15.dp.toPx()), strokeWidth = 2.5.dp.toPx())
                        drawLine(color = Color(0xFFE11D48), start = Offset(resX - 6.dp.toPx(), resY - 15.dp.toPx()), end = Offset(resX + 6.dp.toPx(), resY), strokeWidth = 2.5.dp.toPx())
                        drawLine(color = Color(0xFFE11D48), start = Offset(resX + 6.dp.toPx(), resY), end = Offset(resX - 6.dp.toPx(), resY + 15.dp.toPx()), strokeWidth = 2.5.dp.toPx())
                        drawLine(color = Color(0xFFE11D48), start = Offset(resX - 6.dp.toPx(), resY + 15.dp.toPx()), end = Offset(resX, resY + 25.dp.toPx()), strokeWidth = 2.5.dp.toPx())

                        // 4. Series Ammeter Indicator (Bottom horizontal branch)
                        // Kept as an ideal ammeter (0 Ω) so totalResistance = rheostat + 10 Ω wire matches the math.
                        val ammeterX = padX + rectW * 0.5f
                        val ammeterY = padY + rectH
                        drawRect(
                            color = Color(0xFF070D18),
                            topLeft = Offset(ammeterX - 15.dp.toPx(), ammeterY - 15.dp.toPx()),
                            size = Size(30.dp.toPx(), 30.dp.toPx())
                        )
                        val glowAlpha = if (isSwitchClosed && currentAmp > 0.01f) (powerWatts / 5f).coerceIn(0.1f, 0.85f) else 0f
                        if (glowAlpha > 0f) {
                            drawCircle(
                                color = Color(0xFFF59E0B).copy(alpha = glowAlpha * 0.45f),
                                radius = 20.dp.toPx(),
                                center = Offset(ammeterX, ammeterY)
                            )
                        }
                        drawCircle(
                            color = if (isSwitchClosed && currentAmp > 0.01f) Color(0xFFF59E0B) else Color(0xFF334155),
                            radius = 11.dp.toPx(),
                            center = Offset(ammeterX, ammeterY),
                            style = Stroke(width = 2.dp.toPx())
                        )
                        // 'A' symbol inside ammeter circle
                        val aTop = Offset(ammeterX, ammeterY - 5.dp.toPx())
                        val aLeft = Offset(ammeterX - 4.dp.toPx(), ammeterY + 5.dp.toPx())
                        val aRight = Offset(ammeterX + 4.dp.toPx(), ammeterY + 5.dp.toPx())
                        val aColor = if (isSwitchClosed && currentAmp > 0.01f) Color(0xFFFDE68A) else Color(0xFF64748B)
                        drawLine(color = aColor, start = aTop, end = aLeft, strokeWidth = 1.8.dp.toPx())
                        drawLine(color = aColor, start = aTop, end = aRight, strokeWidth = 1.8.dp.toPx())
                        drawLine(
                            color = aColor,
                            start = Offset(ammeterX - 2.5.dp.toPx(), ammeterY + 1.5.dp.toPx()),
                            end = Offset(ammeterX + 2.5.dp.toPx(), ammeterY + 1.5.dp.toPx()),
                            strokeWidth = 1.8.dp.toPx()
                        )

                        // Animated electrons when circuit is ON
                        if (isSwitchClosed && currentAmp > 0.01f) {
                            val perimeter = 2 * (rectW + rectH)
                            val numElectrons = 16
                            for (i in 0 until numElectrons) {
                                val t = ((phase + i.toFloat() / numElectrons) % 1f) * perimeter
                                val (ex, ey) = when {
                                    t < rectW -> Offset(padX + t, padY)
                                    t < rectW + rectH -> Offset(padX + rectW, padY + (t - rectW))
                                    t < 2 * rectW + rectH -> Offset(padX + rectW - (t - (rectW + rectH)), padY + rectH)
                                    else -> Offset(padX, padY + rectH - (t - (2 * rectW + rectH)))
                                }
                                drawCircle(
                                    color = Color(0xFF00E5FF),
                                    radius = 3.dp.toPx(),
                                    center = Offset(ex, ey)
                                )
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(10.dp))

                // Interactive Circuit Sliders
                Column(modifier = Modifier.fillMaxWidth()) {
                    // Voltage Slider
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = Strings.pick(language, "Power Supply Voltage:", "ಬ್ಯಾಟರಿ ವಿಭವ (Supply):", "बैटरी वोल्टेज (Supply):"),
                            fontSize = 11.sp,
                            color = Color(0xFFCBD5E1),
                            modifier = Modifier.weight(1f)
                        )
                        Text(
                            text = String.format(java.util.Locale.US, "%.1f V", supplyVoltage),
                            fontFamily = FontFamily.Monospace,
                            fontWeight = FontWeight.Bold,
                            fontSize = 12.sp,
                            color = Color(0xFF38BDF8)
                        )
                    }
                    Slider(
                        value = supplyVoltage,
                        onValueChange = { supplyVoltage = it },
                        valueRange = 0f..12f,
                        steps = 23,
                        modifier = Modifier.testTag("voltage_slider"),
                        colors = SliderDefaults.colors(
                            thumbColor = Color(0xFF38BDF8),
                            activeTrackColor = Color(0xFF0284C7)
                        )
                    )

                    // Rheostat Slider
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = Strings.pick(language, "Rheostat Resistance (R_var):", "ರಿಯೋಸ್ಟಾಟ್ ರೋಧ (Rheostat):", "रियोस्टेट प्रतिरोध (Rheostat):"),
                            fontSize = 11.sp,
                            color = Color(0xFFCBD5E1),
                            modifier = Modifier.weight(1f)
                        )
                        Text(
                            text = String.format(java.util.Locale.US, "%.1f Ω", rheostatResistance),
                            fontFamily = FontFamily.Monospace,
                            fontWeight = FontWeight.Bold,
                            fontSize = 12.sp,
                            color = Color(0xFFF59E0B)
                        )
                    }
                    Slider(
                        value = rheostatResistance,
                        onValueChange = { rheostatResistance = it },
                        valueRange = 1f..50f,
                        modifier = Modifier.testTag("rheostat_slider"),
                        colors = SliderDefaults.colors(
                            thumbColor = Color(0xFFF59E0B),
                            activeTrackColor = Color(0xFFD97706)
                        )
                    )
                }

                Spacer(modifier = Modifier.height(8.dp))

                // Log reading action button (disabled when circuit is open or V = 0 so I > 0)
                val canLog = isSwitchClosed && currentAmp > 0.001f
                Button(
                    onClick = {
                        val calcR = (measuredVoltage / currentAmp).toDouble()
                        onLogObservation(
                            ObservationRow(
                                trialNumber = 0,
                                val1 = currentAmp.toDouble(),
                                val2 = measuredVoltage.toDouble(),
                                val3 = calcR,
                                label1 = "Current (I)",
                                label2 = "Voltage (V)",
                                label3 = "Resistance (Ω)"
                            )
                        )
                    },
                    enabled = canLog,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("log_observation_btn"),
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
                        text = if (canLog) {
                            Strings.get("log_reading", language)
                        } else if (language == AppLanguage.KN) {
                            "ಓದಲು ಮಂಡಲವನ್ನು ಆನ್ ಮಾಡಿ (I > 0)"
                        } else {
                            "Close switch & set V > 0 to log"
                        },
                        fontWeight = FontWeight.Bold,
                        fontSize = 13.sp
                    )
                }
            }
        }
    }
}
