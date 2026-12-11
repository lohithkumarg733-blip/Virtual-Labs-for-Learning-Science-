package com.example.ui.simulations

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.horizontalScroll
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.AppLanguage
import com.example.model.ObservationRow
import com.example.model.Strings
import kotlin.math.abs

@Composable
fun MicroscopeSimulation(
    language: AppLanguage,
    onLogObservation: (ObservationRow) -> Unit,
    modifier: Modifier = Modifier
) {
    var magnificationPower by remember { mutableIntStateOf(10) } // 10x or 40x
    var focusDial by remember { mutableFloatStateOf(50.0f) } // 0 to 100, optimal focus is at 50
    var selectedStain by remember { mutableStateOf("Safranin") } // Safranin, Methylene Blue, Unstained
    var showOrganelleLabels by remember { mutableStateOf(true) }
    var observedCellCount by remember { mutableIntStateOf(1) }

    // Blur / Sharpness calculation: deviation from optimal 50
    val focusError = abs(focusDial - 50.0f)
    val isSharp = focusError < 8.0f
    val clarityFactor = (1.0f - (focusError / 50.0f)).coerceIn(0.15f, 1.0f)

    val stainBaseColor = when (selectedStain) {
        "Safranin" -> Color(0xFFE11D48)
        "Methylene Blue" -> Color(0xFF2563EB)
        else -> Color(0xFF64748B)
    }

    Column(modifier = modifier.fillMaxWidth()) {
        // Controls Row: Magnification & Stain
        Card(
            shape = RoundedCornerShape(14.dp),
            colors = CardDefaults.cardColors(containerColor = Color(0xFF0F172A)),
            border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFF1E293B)),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(10.dp)) {
                // Magnification
                Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = Strings.pick(language, "Objective Magnification:", "ವಸ್ತು ಮಸೂರ (Objective Lens):", "ऑब्जेक्टिव आवर्धन (Lens):"),
                        fontSize = 11.sp,
                        color = Color(0xFF94A3B8),
                        modifier = Modifier.weight(1f)
                    )
                    Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        listOf(10, 40).forEach { p ->
                            FilterChip(
                                selected = magnificationPower == p,
                                onClick = { magnificationPower = p },
                                label = { Text("${p}× (${p * 10}× Total)", fontSize = 11.sp) },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = Color(0xFF007A87),
                                    selectedLabelColor = Color.White
                                )
                            )
                        }
                    }
                }

                // Stain options
                Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = Strings.pick(language, "Laboratory Stain:", "ಕಲೆ (Stain):", "प्रयोगशाला अभिरंजक (Stain):"),
                        fontSize = 11.sp,
                        color = Color(0xFF94A3B8),
                        modifier = Modifier.padding(end = 8.dp)
                    )
                    Row(
                        modifier = Modifier
                            .weight(1f)
                            .horizontalScroll(rememberScrollState()),
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        listOf("Safranin", "Methylene Blue", "Unstained").forEach { stain ->
                            val stainLabel = when {
                                language != AppLanguage.KN -> stain
                                stain == "Safranin" -> "ಸ್ಯಾಫ್ರನಿನ್"
                                stain == "Methylene Blue" -> "ಮೆಥಿಲೀನ್ ಬ್ಲೂ"
                                else -> "ಬಣ್ಣರಹಿತ"
                            }
                            FilterChip(
                                selected = selectedStain == stain,
                                onClick = { selectedStain = stain },
                                label = { Text(stainLabel, fontSize = 11.sp) },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = Color(0xFF007A87),
                                    selectedLabelColor = Color.White
                                )
                            )
                        }
                    }
                }

                // Organelle Labels Toggle
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = if (language == AppLanguage.KN) "ಕೋಶ ಅಂಗಾಂಗಳ ಹೆಸರುಗಳು:" else "Show Organelle Labels:",
                        fontSize = 11.sp,
                        color = Color(0xFF94A3B8),
                        modifier = Modifier.weight(1f)
                    )
                    Switch(
                        checked = showOrganelleLabels,
                        onCheckedChange = { showOrganelleLabels = it },
                        modifier = Modifier.testTag("organelle_labels_switch"),
                        colors = SwitchDefaults.colors(
                            checkedThumbColor = Color(0xFF00E5FF),
                            checkedTrackColor = Color(0xFF007A87)
                        )
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(10.dp))

        // Circular Optical Microscope Eyepiece Canvas
        Card(
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = Color(0xFF070D18)),
            border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFF1E3A5F)),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.padding(12.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Box(
                    modifier = Modifier
                        .size(210.dp)
                        .clip(CircleShape)
                        .background(Color.Black, CircleShape)
                        .border(4.dp, Color(0xFF334155), CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Canvas(
                        modifier = Modifier
                            .size(200.dp)
                            .clip(CircleShape)
                    ) {
                        val cx = size.width / 2f
                        val cy = size.height / 2f
                        val r = size.width / 2f

                        // Background light disc
                        drawCircle(color = Color(0xFFF8FAFC), radius = r, center = Offset(cx, cy))

                        // Draw brick-like plant cells pattern
                        val rows = if (magnificationPower == 10) 6 else 3
                        val cols = if (magnificationPower == 10) 5 else 2
                        val cellW = (size.width / cols)
                        val cellH = (size.height / rows)

                        val cellAlpha = (clarityFactor * 0.85f).coerceIn(0.1f, 1f)

                        for (row in 0..rows) {
                            val offsetY = row * cellH
                            val shiftX = if (row % 2 == 1) cellW / 2f else 0f
                            for (col in -1..cols + 1) {
                                val offsetX = col * cellW + shiftX

                                // Cell wall outline
                                drawRoundRect(
                                    color = stainBaseColor.copy(alpha = cellAlpha),
                                    topLeft = Offset(offsetX, offsetY),
                                    size = androidx.compose.ui.geometry.Size(cellW - 2.dp.toPx(), cellH - 2.dp.toPx()),
                                    cornerRadius = androidx.compose.ui.geometry.CornerRadius(4.dp.toPx(), 4.dp.toPx()),
                                    style = Stroke(width = if (isSharp) 2.5.dp.toPx() else 5.dp.toPx())
                                )

                                // Cell cytoplasm tint
                                drawRoundRect(
                                    color = stainBaseColor.copy(alpha = cellAlpha * 0.15f),
                                    topLeft = Offset(offsetX + 2.dp.toPx(), offsetY + 2.dp.toPx()),
                                    size = androidx.compose.ui.geometry.Size(cellW - 6.dp.toPx(), cellH - 6.dp.toPx()),
                                    cornerRadius = androidx.compose.ui.geometry.CornerRadius(3.dp.toPx(), 3.dp.toPx())
                                )

                                // Dense Nucleus dot inside cell
                                val nucRadius = if (magnificationPower == 10) 3.5.dp.toPx() else 8.dp.toPx()
                                drawCircle(
                                    color = stainBaseColor.copy(alpha = cellAlpha * 0.95f),
                                    radius = nucRadius,
                                    center = Offset(offsetX + cellW * 0.7f, offsetY + cellH * 0.5f)
                                )
                            }
                        }

                        // Eyepiece reticle crosshair overlay
                        drawLine(color = Color(0x33000000), start = Offset(cx, 0f), end = Offset(cx, size.height), strokeWidth = 1f)
                        drawLine(color = Color(0x33000000), start = Offset(0f, cy), end = Offset(size.width, cy), strokeWidth = 1f)
                    }

                    // Organelle callouts when in sharp focus and labels enabled
                    if (isSharp && showOrganelleLabels) {
                        Box(
                            modifier = Modifier
                                .align(Alignment.TopCenter)
                                .padding(top = 12.dp)
                                .background(Color(0xCC0F172A), RoundedCornerShape(8.dp))
                                .padding(horizontal = 8.dp, vertical = 2.dp)
                        ) {
                            Text(
                                text = if (language == AppLanguage.KN) "ಕೋಶಭಿತ್ತಿ • ಕೋಶದ್ರವ್ಯ • ನ್ಯೂಕ್ಲಿಯಸ್" else "Cell Wall • Cytoplasm • Nucleus",
                                fontSize = 9.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = Color(0xFFE2E8F0)
                            )
                        }
                    }

                    // Clarity Status badge
                    if (isSharp) {
                        Box(
                            modifier = Modifier
                                .align(Alignment.BottomCenter)
                                .padding(bottom = 8.dp)
                                .background(Color(0xDD065F46), RoundedCornerShape(12.dp))
                                .padding(horizontal = 10.dp, vertical = 2.dp)
                        ) {
                            Text(
                                text = if (language == AppLanguage.KN) "ಸ್ಪಷ್ಟ ಫೋಕಸ್" else "SHARP FOCUS",
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFFA7F3D0)
                            )
                        }
                    } else {
                        Box(
                            modifier = Modifier
                                .align(Alignment.BottomCenter)
                                .padding(bottom = 8.dp)
                                .background(Color(0xDD7F1D1D), RoundedCornerShape(12.dp))
                                .padding(horizontal = 10.dp, vertical = 2.dp)
                        ) {
                            Text(
                                text = if (language == AppLanguage.KN) "ಅಸ್ಪಷ್ಟ (ನಾಬ್ ಹೊಂದಿಸಿ)" else "OUT OF FOCUS (Adjust Dial)",
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFFFECACA)
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(10.dp))

                // Fine Focus Dial Slider
                Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = Strings.pick(language, "Fine Focus Knob:", "ಫೋಕಸ್ ನಾಬ್ (Fine Focus):", "फाइन फोकस नॉब:"),
                        fontSize = 11.sp,
                        color = Color(0xFFCBD5E1),
                        modifier = Modifier.weight(1f)
                    )
                    Text(
                        text = String.format(java.util.Locale.US, "%.0f%%", focusDial),
                        fontFamily = FontFamily.Monospace,
                        fontWeight = FontWeight.Bold,
                        fontSize = 12.sp,
                        color = Color(0xFF38BDF8)
                    )
                }
                Slider(
                    value = focusDial,
                    onValueChange = { focusDial = it },
                    valueRange = 0f..100f,
                    modifier = Modifier.testTag("microscope_focus_slider"),
                    colors = SliderDefaults.colors(
                        thumbColor = Color(0xFF38BDF8),
                        activeTrackColor = Color(0xFF0284C7)
                    )
                )
            }
        }

        Spacer(modifier = Modifier.height(10.dp))

        // Log observation button
        Button(
            onClick = {
                val cellSampleLengthsUm = doubleArrayOf(248.0, 254.0, 242.0, 251.0, 246.0)
                val estimatedSizeUm = cellSampleLengthsUm[(observedCellCount - 1) % cellSampleLengthsUm.size]
                onLogObservation(
                    ObservationRow(
                        trialNumber = 0,
                        val1 = observedCellCount.toDouble(),
                        val2 = estimatedSizeUm,
                        val3 = (magnificationPower * 10).toDouble(),
                        label1 = "Cell #",
                        label2 = "Cell Size (µm)",
                        label3 = "Total Mag (×)"
                    )
                )
                observedCellCount += 1
            },
            modifier = Modifier
                .fillMaxWidth()
                .testTag("log_microscope_btn"),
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
