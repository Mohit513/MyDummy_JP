package com.example.baserepo.ui.components

import android.graphics.Canvas
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun DashedDivider(
    modifier: Modifier = Modifier,
    color: Color = Color.Gray,
    dashWidth: Float = 12f,
    dashGap: Float = 8f,
    strokeWidth: Float = 4f
) {
    Canvas(modifier = modifier.height(1.dp)) {
        var startX = 0f
        val totalWidth = size.width

        while (startX < totalWidth) {
            drawLine(
                color = color,
                start = Offset(startX, 0f),
                end = Offset(startX + dashWidth, 0f),
                strokeWidth = strokeWidth
            )
            startX += dashWidth + dashGap
        }
    }
}