package com.example.intervaltimer.ui.components

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.dp
import com.example.intervaltimer.viewmodel.CurrentInterval
import kotlin.math.cos
import kotlin.math.sin

@Composable
fun CircularProgressIndicator(
    progress: Float,
    interval1Seconds: Int,
    interval2Seconds: Int,
    currentInterval: CurrentInterval,
    modifier: Modifier = Modifier,
    strokeWidth: Float = 40f
) {
    // Animate progress changes
    val animatedProgress by animateFloatAsState(
        targetValue = progress,
        animationSpec = tween(durationMillis = 16),
        label = "progress_animation"
    )
    
    val totalSeconds = interval1Seconds + interval2Seconds
    val interval1Sweep = (interval1Seconds.toFloat() / totalSeconds.toFloat()) * 360f
    val interval2Sweep = (interval2Seconds.toFloat() / totalSeconds.toFloat()) * 360f
    
    // Colors
    val interval1Color = Color(0xFF4CAF50) // Green
    val interval2Color = Color(0xFF2196F3) // Blue
    val progressColor = Color.Black
    
    Box(
        modifier = modifier,
        contentAlignment = Alignment.Center
    ) {
        Canvas(
            modifier = Modifier.size(300.dp)
        ) {
            val canvasWidth = size.width
            val canvasHeight = size.height
            val centerX = canvasWidth / 2
            val centerY = canvasHeight / 2
            val radius = (canvasWidth.coerceAtMost(canvasHeight) - strokeWidth) / 2
            
            // Start from 12 o'clock (270 degrees or -90 degrees)
            val startAngle = -90f
            
            // Draw Interval 1 sector (Green)
            drawArc(
                color = interval1Color,
                startAngle = startAngle,
                sweepAngle = interval1Sweep,
                useCenter = false,
                topLeft = Offset(centerX - radius, centerY - radius),
                size = Size(radius * 2, radius * 2),
                style = Stroke(width = strokeWidth, cap = StrokeCap.Butt)
            )
            
            // Draw Interval 2 sector (Blue)
            drawArc(
                color = interval2Color,
                startAngle = startAngle + interval1Sweep,
                sweepAngle = interval2Sweep,
                useCenter = false,
                topLeft = Offset(centerX - radius, centerY - radius),
                size = Size(radius * 2, radius * 2),
                style = Stroke(width = strokeWidth, cap = StrokeCap.Butt)
            )
            
            // Draw progress arc (Black) - covers completed portion
            // Progress goes clockwise from 12 o'clock
            val progressSweep = animatedProgress * 360f
            if (progressSweep > 0) {
                drawArc(
                    color = progressColor,
                    startAngle = startAngle,
                    sweepAngle = progressSweep,
                    useCenter = false,
                    topLeft = Offset(centerX - radius, centerY - radius),
                    size = Size(radius * 2, radius * 2),
                    style = Stroke(width = strokeWidth, cap = StrokeCap.Butt)
                )
            }
            
            // Draw separator lines at sector boundaries
            val separatorLength = strokeWidth / 2 + 5f
            
            // Line at 12 o'clock (start)
            val startRad = Math.toRadians(startAngle.toDouble())
            drawLine(
                color = Color.Black,
                start = Offset(
                    centerX + (radius - separatorLength) * cos(startRad).toFloat(),
                    centerY + (radius - separatorLength) * sin(startRad).toFloat()
                ),
                end = Offset(
                    centerX + (radius + separatorLength) * cos(startRad).toFloat(),
                    centerY + (radius + separatorLength) * sin(startRad).toFloat()
                ),
                strokeWidth = 3f
            )
            
            // Line between intervals
            val midAngle = startAngle + interval1Sweep
            val midRad = Math.toRadians(midAngle.toDouble())
            drawLine(
                color = Color.Black,
                start = Offset(
                    centerX + (radius - separatorLength) * cos(midRad).toFloat(),
                    centerY + (radius - separatorLength) * sin(midRad).toFloat()
                ),
                end = Offset(
                    centerX + (radius + separatorLength) * cos(midRad).toFloat(),
                    centerY + (radius + separatorLength) * sin(midRad).toFloat()
                ),
                strokeWidth = 3f
            )
        }
    }
}
