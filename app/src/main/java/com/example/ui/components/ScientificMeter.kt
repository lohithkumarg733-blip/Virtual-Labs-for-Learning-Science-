package com.example.ui.components

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

@Composable
fun ScientificMeter(
    title: String,
    value: Float,
    minValue: Float = 0f,
    maxValue: Float = 10f,
    unit: String = "V",
    needleColor: Color = Color(0xFFEF4444),
    modifier: Modifier = Modifier
) {
    val clampedVal = value.coerceIn(minValue, maxValue)
    val fraction = if (maxValue > minValue) (clampedVal - minValue) / (maxValue - minValue) else 0f
    
    // Needle sweeps from -140 degrees to -40 degrees (total 100 degree sweep in upper half)
    val startAngleDeg = 150f
    val sweepAngleDeg = 240f
    val targetAngleDeg = startAngleDeg + (fraction * sweepAngleDeg)
    val animatedAngleDeg by animateFloatAsState(
        targetValue = targetAngleDeg,
        animationSpec = tween(durationMillis = 200),
        label = "needle_angle"
    )

    Box(
        modifier = modifier
            .background(Color(0xFF111E2E), shape = RoundedCornerShape(12.dp))
            .border(1.5.dp, Color(0xFF2A4365), shape = RoundedCornerShape(12.dp))
            .padding(8.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(
                text = title,
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF90CDF4),
                letterSpacing = 0.5.sp
            )

            Spacer(modifier = Modifier.height(4.dp))

            Canvas(modifier = Modifier.size(110.dp, 75.dp)) {
                val cx = size.width / 2f
                val cy = size.height * 0.85f
                val radius = size.width * 0.42f

                // Draw arc track
                drawArc(
                    brush = Brush.sweepGradient(
                        colors = listOf(Color(0xFF00E5FF), Color(0xFFFBBF24), Color(0xFFEF4444)),
                        center = Offset(cx, cy)
                    ),
                    startAngle = 150f,
                    sweepAngle = 240f,
                    useCenter = false,
                    topLeft = Offset(cx - radius, cy - radius),
                    size = androidx.compose.ui.geometry.Size(radius * 2f, radius * 2f),
                    style = Stroke(width = 4.dp.toPx(), cap = StrokeCap.Round)
                )

                // Tick marks
                val numTicks = 6
                for (i in 0..numTicks) {
                    val tickFraction = i.toFloat() / numTicks
                    val tickAngleRad = (startAngleDeg + tickFraction * sweepAngleDeg) * (PI / 180.0)
                    val r1 = radius - 8.dp.toPx()
                    val r2 = radius + 2.dp.toPx()

                    val x1 = cx + (r1 * cos(tickAngleRad)).toFloat()
                    val y1 = cy + (r1 * sin(tickAngleRad)).toFloat()
                    val x2 = cx + (r2 * cos(tickAngleRad)).toFloat()
                    val y2 = cy + (r2 * sin(tickAngleRad)).toFloat()

                    drawLine(
                        color = Color(0xFFA0AEC0),
                        start = Offset(x1, y1),
                        end = Offset(x2, y2),
                        strokeWidth = if (i % 2 == 0) 2.dp.toPx() else 1.dp.toPx()
                    )
                }

                // Needle
                val needleRad = animatedAngleDeg * (PI / 180.0)
                val needleLen = radius - 4.dp.toPx()
                val nx = cx + (needleLen * cos(needleRad)).toFloat()
                val ny = cy + (needleLen * sin(needleRad)).toFloat()

                drawLine(
                    color = needleColor,
                    start = Offset(cx, cy),
                    end = Offset(nx, ny),
                    strokeWidth = 2.5.dp.toPx(),
                    cap = StrokeCap.Round
                )

                // Pivot Cap
                drawCircle(color = Color.White, radius = 4.dp.toPx(), center = Offset(cx, cy))
                drawCircle(color = needleColor, radius = 2.dp.toPx(), center = Offset(cx, cy))
            }

            // Digital LCD readout
            Box(
                modifier = Modifier
                    .background(Color(0xFF0A121A), RoundedCornerShape(4.dp))
                    .border(1.dp, Color(0xFF1E3A8A), RoundedCornerShape(4.dp))
                    .padding(horizontal = 8.dp, vertical = 2.dp)
            ) {
                Text(
                    text = String.format(java.util.Locale.US, "%.2f %s", clampedVal, unit),
                    fontSize = 12.sp,
                    fontFamily = FontFamily.Monospace,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF00F0FF)
                )
            }
        }
    }
}
