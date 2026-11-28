package com.example.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.PointMode
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.ObservationRow
import kotlin.math.max

@Composable
fun CoordinateGraphCanvas(
    observationRows: List<ObservationRow>,
    xLabel: String,
    yLabel: String,
    xUnit: String,
    yUnit: String,
    modifier: Modifier = Modifier
) {
    // Extract points
    val points = observationRows.map { Pair(it.val1.toFloat(), it.val2.toFloat()) }
    
    // Determine bounds
    val maxX = if (points.isNotEmpty()) max(points.maxOf { it.first } * 1.25f, 5f) else 10f
    val maxY = if (points.isNotEmpty()) max(points.maxOf { it.second } * 1.25f, 5f) else 10f

    // Linear regression: y = m*x + c
    val n = points.size
    val (slope, intercept) = if (n >= 2) {
        val sumX = points.sumOf { it.first.toDouble() }
        val sumY = points.sumOf { it.second.toDouble() }
        val sumXY = points.sumOf { (it.first * it.second).toDouble() }
        val sumX2 = points.sumOf { (it.first * it.first).toDouble() }
        val denom = (n * sumX2 - sumX * sumX)
        if (denom != 0.0) {
            val m = (n * sumXY - sumX * sumY) / denom
            val c = (sumY - m * sumX) / n
            Pair(m.toFloat(), c.toFloat())
        } else {
            Pair(0f, 0f)
        }
    } else {
        Pair(0f, 0f)
    }

    Column(modifier = modifier) {
        Card(
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = Color(0xFF0F172A)),
            border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFF1E293B)),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(14.dp)) {
                // Header badge with live slope and calculation
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "Live Coordinate Grid Plot",
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFFE2E8F0)
                        )
                        Text(
                            text = "Plotting ($xLabel vs $yLabel)",
                            fontSize = 11.sp,
                            color = Color(0xFF94A3B8)
                        )
                    }

                    if (points.size >= 2) {
                        Box(
                            modifier = Modifier
                                .background(Color(0xFF065F46), RoundedCornerShape(8.dp))
                                .border(1.dp, Color(0xFF34D399), RoundedCornerShape(8.dp))
                                .padding(horizontal = 10.dp, vertical = 4.dp)
                        ) {
                            Text(
                                text = String.format(java.util.Locale.US, "Slope (m) = %.3f", slope),
                                fontFamily = FontFamily.Monospace,
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFFA7F3D0)
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(10.dp))

                // Canvas Graph
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(260.dp)
                        .background(Color(0xFF090E17), RoundedCornerShape(10.dp))
                        .border(1.dp, Color(0xFF1E3A5F), RoundedCornerShape(10.dp))
                        .padding(bottom = 24.dp, start = 32.dp, end = 16.dp, top = 16.dp)
                ) {
                    Canvas(modifier = Modifier.fillMaxSize()) {
                        val w = size.width
                        val h = size.height

                        val originX = 0f
                        val originY = h

                        // Gridlines
                        val gridCountX = 6
                        val gridCountY = 5

                        for (i in 0..gridCountX) {
                            val gx = originX + (i.toFloat() / gridCountX) * w
                            drawLine(
                                color = Color(0xFF16253B),
                                start = Offset(gx, 0f),
                                end = Offset(gx, h),
                                strokeWidth = 1f
                            )
                        }

                        for (j in 0..gridCountY) {
                            val gy = originY - (j.toFloat() / gridCountY) * h
                            drawLine(
                                color = Color(0xFF16253B),
                                start = Offset(originX, gy),
                                end = Offset(w, gy),
                                strokeWidth = 1f
                            )
                        }

                        // Axes
                        drawLine(
                            color = Color(0xFF38BDF8),
                            start = Offset(originX, originY),
                            end = Offset(w + 10f, originY),
                            strokeWidth = 2.5f,
                            cap = StrokeCap.Round
                        )
                        drawLine(
                            color = Color(0xFF38BDF8),
                            start = Offset(originX, originY),
                            end = Offset(originX, -10f),
                            strokeWidth = 2.5f,
                            cap = StrokeCap.Round
                        )

                        // If best fit regression line exists
                        if (points.size >= 2) {
                            val startXVal = 0f
                            val startYVal = intercept.coerceAtLeast(0f)
                            val endXVal = maxX
                            val endYVal = (slope * endXVal + intercept).coerceAtLeast(0f)

                            val px1 = originX + (startXVal / maxX) * w
                            val py1 = (originY - (startYVal / maxY) * h).coerceIn(0f, h)
                            val px2 = originX + (endXVal / maxX) * w
                            val py2 = (originY - (endYVal / maxY) * h).coerceIn(0f, h)

                            drawLine(
                                color = Color(0xFFF59E0B),
                                start = Offset(px1, py1),
                                end = Offset(px2, py2),
                                strokeWidth = 2.5f,
                                pathEffect = PathEffect.dashPathEffect(floatArrayOf(12f, 8f), 0f)
                            )
                        }

                        // Plot Observation Points
                        points.forEachIndexed { idx, pt ->
                            val px = originX + (pt.first / maxX) * w
                            val py = originY - (pt.second / maxY) * h

                            if (px in 0f..w && py in 0f..h) {
                                // Outer glow circle
                                drawCircle(
                                    color = Color(0x6600E5FF),
                                    radius = 7.dp.toPx(),
                                    center = Offset(px, py)
                                )
                                // Point
                                drawCircle(
                                    color = Color(0xFF00E5FF),
                                    radius = 4.dp.toPx(),
                                    center = Offset(px, py)
                                )
                                drawCircle(
                                    color = Color.White,
                                    radius = 1.8.dp.toPx(),
                                    center = Offset(px, py)
                                )
                            }
                        }
                    }

                    // Y-axis label indicator
                    Text(
                        text = "$yLabel ($yUnit)",
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF38BDF8),
                        modifier = Modifier
                            .align(Alignment.TopStart)
                            .padding(top = 4.dp, start = 4.dp)
                    )

                    // X-axis label indicator
                    Text(
                        text = "$xLabel ($xUnit) ➔",
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF38BDF8),
                        modifier = Modifier
                            .align(Alignment.BottomEnd)
                            .padding(bottom = 2.dp, end = 4.dp)
                    )

                    // Origin
                    Text(
                        text = "(0,0)",
                        fontSize = 9.sp,
                        color = Color(0xFF64748B),
                        modifier = Modifier
                            .align(Alignment.BottomStart)
                            .padding(bottom = 2.dp, start = 2.dp)
                    )
                }

                Spacer(modifier = Modifier.height(10.dp))

                // Stats and Equation Bar
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Color(0xFF1E293B), RoundedCornerShape(8.dp))
                        .padding(horizontal = 10.dp, vertical = 6.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Total Points Plotted: ${points.size}",
                        fontSize = 11.sp,
                        color = Color(0xFFCBD5E1)
                    )
                    Spacer(modifier = Modifier.weight(1f))
                    if (points.size >= 2) {
                        Text(
                            text = String.format(java.util.Locale.US, "Best Fit: Y = %.2f X + %.2f", slope, intercept),
                            fontFamily = FontFamily.Monospace,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFFFBBF24)
                        )
                    } else {
                        Text(
                            text = "Add ≥2 data rows in Observation Table to plot line",
                            fontSize = 10.sp,
                            color = Color(0xFF94A3B8)
                        )
                    }
                }
            }
        }
    }
}
