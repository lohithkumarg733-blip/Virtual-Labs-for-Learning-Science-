package com.example.ui.simulations

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.AppLanguage
import com.example.model.ObservationRow
import com.example.model.Strings

data class PhSample(
    val id: Int,
    val nameEn: String,
    val nameKn: String,
    val truePh: Float,
    val color: Color,
    val nameHi: String = nameEn
)

@Composable
fun PhScaleSimulation(
    language: AppLanguage,
    onLogObservation: (ObservationRow) -> Unit,
    modifier: Modifier = Modifier
) {
    val samples = listOf(
        PhSample(1, "Hydrochloric Acid (0.1M)", "ಹೈಡ್ರೋಕ್ಲೋರಿಕ್ ಆಮ್ಲ (HCl)", 1.2f, Color(0xFFEF4444), "हाइड्रोक्लोरिक अम्ल (HCl)"),
        PhSample(2, "Lemon Juice", "ನಿಂಬೆ ರಸ", 2.4f, Color(0xFFF97316), "नींबू का रस"),
        PhSample(3, "Tomato Juice", "ಟೊಮೆಟೊ ರಸ", 4.1f, Color(0xFFFBBF24), "टमाटर का रस"),
        PhSample(4, "Pure Water (Neutral)", "ಶುದ್ಧ ನೀರು (ತಟಸ್ಥ)", 7.0f, Color(0xFF22C55E), "शुद्ध जल (उदासीन)"),
        PhSample(5, "Baking Soda Solution", "ಅಡುಗೆ ಸೋಡಾ ದ್ರಾವಣ", 8.4f, Color(0xFF06B6D4), "बेकिंग सोडा विलयन"),
        PhSample(6, "Milk of Magnesia", "ಮಿಲ್ಕ್ ಆಫ್ ಮೆಗ್ನೀಷಿಯಾ", 10.5f, Color(0xFF3B82F6), "मिल्क ऑफ मैग्नीशिया"),
        PhSample(7, "Sodium Hydroxide (0.1M)", "ಸೋಡಿಯಂ ಹೈಡ್ರಾಕ್ಸೈಡ್ (NaOH)", 13.0f, Color(0xFF8B5CF6), "सोडियम हाइड्रॉक्साइड (NaOH)")
    )

    var selectedSample by remember { mutableStateOf(samples[0]) }
    var isDipped by remember { mutableStateOf(false) }

    val activeColor by animateColorAsState(
        targetValue = if (isDipped) selectedSample.color else Color(0xFFFDE68A),
        label = "paper_color"
    )

    Column(modifier = modifier.fillMaxWidth()) {
        // Solution Selector Chips Row
        Text(
            text = Strings.pick(language, "Select Test Solution:", "ಪರೀಕ್ಷಿಸಬೇಕಾದ ದ್ರಾವಣವನ್ನು ಆಯ್ಕೆಮಾಡಿ:", "परीक्षण विलयन चुनें:"),
            fontSize = 12.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFFCBD5E1),
            modifier = Modifier.padding(bottom = 6.dp)
        )

        LazyRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            items(samples) { sample ->
                val isSel = sample.id == selectedSample.id
                Box(
                    modifier = Modifier
                        .background(
                            if (isSel) Color(0xFF007A87) else Color(0xFF1E293B),
                            RoundedCornerShape(8.dp)
                        )
                        .border(
                            1.dp,
                            if (isSel) Color(0xFF00E5FF) else Color(0xFF334155),
                            RoundedCornerShape(8.dp)
                        )
                        .clickable {
                            selectedSample = sample
                            isDipped = false
                        }
                        .padding(horizontal = 10.dp, vertical = 6.dp)
                ) {
                    Text(
                        text = Strings.pick(language, sample.nameEn, sample.nameKn, sample.nameHi),
                        fontSize = 11.sp,
                        color = if (isSel) Color.White else Color(0xFF94A3B8),
                        fontWeight = if (isSel) FontWeight.Bold else FontWeight.Normal
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(10.dp))

        // Interactive Dip Canvas Area
        Card(
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = Color(0xFF070D18)),
            border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFF1E3A5F)),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(14.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(180.dp)
                ) {
                    Canvas(modifier = Modifier.matchParentSize()) {
                        val w = size.width
                        val h = size.height
                        val cx = w / 2f

                        // Glass beaker outline
                        val beakerW = 100.dp.toPx()
                        val beakerH = 100.dp.toPx()
                        val beakerY = h - beakerH - 10.dp.toPx()

                        // Liquid inside beaker
                        drawRect(
                            color = selectedSample.color.copy(alpha = 0.35f),
                            topLeft = Offset(cx - beakerW / 2 + 2f, beakerY + 20.dp.toPx()),
                            size = androidx.compose.ui.geometry.Size(beakerW - 4f, beakerH - 20.dp.toPx())
                        )

                        // Beaker glass lines
                        drawLine(color = Color.White, start = Offset(cx - beakerW / 2, beakerY), end = Offset(cx - beakerW / 2, beakerY + beakerH), strokeWidth = 2.dp.toPx())
                        drawLine(color = Color.White, start = Offset(cx - beakerW / 2, beakerY + beakerH), end = Offset(cx + beakerW / 2, beakerY + beakerH), strokeWidth = 2.dp.toPx())
                        drawLine(color = Color.White, start = Offset(cx + beakerW / 2, beakerY), end = Offset(cx + beakerW / 2, beakerY + beakerH), strokeWidth = 2.dp.toPx())

                        // pH Test Paper Strip
                        val stripW = 20.dp.toPx()
                        val stripH = 80.dp.toPx()
                        val stripY = if (isDipped) beakerY + 10.dp.toPx() else beakerY - 50.dp.toPx()

                        // Dry handle of strip
                        drawRect(
                            color = Color(0xFFFDE68A),
                            topLeft = Offset(cx - stripW / 2, stripY),
                            size = androidx.compose.ui.geometry.Size(stripW, stripH * 0.45f)
                        )
                        // Wet indicator reactive tip
                        drawRect(
                            color = activeColor,
                            topLeft = Offset(cx - stripW / 2, stripY + stripH * 0.45f),
                            size = androidx.compose.ui.geometry.Size(stripW, stripH * 0.55f)
                        )
                    }

                    // Label in Canvas
                    Column(
                        modifier = Modifier
                            .align(Alignment.TopStart)
                            .padding(8.dp)
                    ) {
                        Text(
                            text = Strings.pick(language, selectedSample.nameEn, selectedSample.nameKn, selectedSample.nameHi),
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFFE2E8F0)
                        )
                        if (isDipped) {
                            val categoryText = when {
                                selectedSample.truePh < 6.8f -> if (language == AppLanguage.KN) "ಆಮ್ಲೀಯ (Acidic)" else "Acidic"
                                selectedSample.truePh > 7.2f -> if (language == AppLanguage.KN) "ಕ್ಷಾರೀಯ (Basic)" else "Basic"
                                else -> if (language == AppLanguage.KN) "ತಟಸ್ಥ (Neutral)" else "Neutral"
                            }
                            Text(
                                text = String.format(java.util.Locale.US, "Measured pH: %.1f (%s)", selectedSample.truePh, categoryText),
                                fontFamily = FontFamily.Monospace,
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Bold,
                                color = selectedSample.color
                            )
                        }
                    }
                }

                // Action Dip button
                Button(
                    onClick = { isDipped = !isDipped },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (isDipped) Color(0xFF334155) else Color(0xFF0284C7)
                    ),
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier.testTag("dip_strip_btn")
                ) {
                    Text(
                        text = if (!isDipped) {
                            Strings.pick(language, "Dip pH Strip into Solution", "pH ಪಟ್ಟಿಯನ್ನು ದ್ರಾವಣದಲ್ಲಿ ಅದ್ದಿ", "pH पट्टी को विलयन में डुबोएं")
                        } else {
                            Strings.pick(language, "Remove Strip", "ಪಟ್ಟಿಯನ್ನು ಹೊರತೆಗೆಯಿರಿ", "पट्टी बाहर निकालें")
                        },
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(10.dp))

        // Log observation button (requires dipping the pH strip first)
        Button(
            onClick = {
                val pOhValue = (14.0f - selectedSample.truePh).toDouble()
                onLogObservation(
                    ObservationRow(
                        trialNumber = 0,
                        val1 = selectedSample.id.toDouble(),
                        val2 = selectedSample.truePh.toDouble(),
                        val3 = pOhValue,
                        label1 = "Sample ID",
                        label2 = "Measured pH",
                        label3 = "pOH (14 - pH)"
                    )
                )
            },
            enabled = isDipped,
            modifier = Modifier
                .fillMaxWidth()
                .testTag("log_ph_btn"),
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
                text = if (isDipped) {
                    Strings.get("log_reading", language)
                } else if (language == AppLanguage.KN) {
                    "ದಾಖಲಿಸಲು ಮೊದಲು pH ಪಟ್ಟಿಯನ್ನು ಅದ್ದಿ"
                } else {
                    "Dip pH strip first to log"
                },
                fontWeight = FontWeight.Bold,
                fontSize = 13.sp
            )
        }
    }
}
