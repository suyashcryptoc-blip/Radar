package com.radar.speedalert.ui.components

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Canvas
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Paint
import androidx.compose.ui.graphics.PaintingStyle
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.drawIntoCanvas
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.radar.speedalert.R
import com.radar.speedalert.ui.theme.SpeedometerGreen
import com.radar.speedalert.ui.theme.SpeedometerRed
import com.radar.speedalert.ui.theme.SpeedometerYellow
import kotlin.math.cos
import kotlin.math.sin

@Composable
fun Speedometer(
    speed: Float,
    modifier: Modifier = Modifier,
    maxSpeed: Float = 200f
) {
    val animatedSpeed by animateFloatAsState(targetValue = speed, label = "Speed animation")

    Box(
        modifier = modifier.background(
            color = MaterialTheme.colorScheme.surfaceVariant,
            shape = androidx.compose.foundation.shape.CircleShape
        ),
        contentAlignment = Alignment.Center
    ) {
        androidx.compose.foundation.Canvas(
            modifier = Modifier.fillMaxSize()
        ) {
            drawSpeedometer(
                speed = animatedSpeed,
                maxSpeed = maxSpeed,
                size = this.size
            )
        }

        Text(
            text = "%.1f".format(animatedSpeed),
            fontSize = 48.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onSurface
        )
    }
}

private fun DrawScope.drawSpeedometer(
    speed: Float,
    maxSpeed: Float,
    size: androidx.compose.ui.geometry.Size
) {
    val centerX = size.width / 2
    val centerY = size.height / 2
    val radius = minOf(centerX, centerY) * 0.8f

    // Draw background circle
    drawCircle(
        color = Color.DarkGray.copy(alpha = 0.1f),
        radius = radius,
        center = Offset(centerX, centerY)
    )

    // Draw speed zones
    drawSpeedZone(centerX, centerY, radius, 0f, 60f, SpeedometerGreen)
    drawSpeedZone(centerX, centerY, radius, 60f, 120f, SpeedometerYellow)
    drawSpeedZone(centerX, centerY, radius, 120f, 180f, SpeedometerRed)

    // Draw needle
    val speedPercentage = (speed / maxSpeed).coerceIn(0f, 1f)
    val needleAngle = 45f + (speedPercentage * 270f) // 45 to 315 degrees
    val needleRadians = Math.toRadians(needleAngle.toDouble())

    val needleEndX = centerX + radius * 0.7f * cos(needleRadians).toFloat()
    val needleEndY = centerY + radius * 0.7f * sin(needleRadians).toFloat()

    drawLine(
        color = Color.White,
        start = Offset(centerX, centerY),
        end = Offset(needleEndX, needleEndY),
        strokeWidth = 4f
    )

    // Draw center circle
    drawCircle(
        color = Color.White,
        radius = 8f,
        center = Offset(centerX, centerY)
    )
}

private fun DrawScope.drawSpeedZone(
    centerX: Float,
    centerY: Float,
    radius: Float,
    startSpeed: Float,
    endSpeed: Float,
    color: Color
) {
    val maxSpeed = 180f
    val startAngle = 45f + (startSpeed / maxSpeed) * 270f
    val sweepAngle = ((endSpeed - startSpeed) / maxSpeed) * 270f

    drawArc(
        color = color.copy(alpha = 0.3f),
        startAngle = startAngle,
        sweepAngle = sweepAngle,
        useCenter = true,
        topLeft = Offset(centerX - radius, centerY - radius),
        size = androidx.compose.ui.geometry.Size(radius * 2, radius * 2)
    )
}
