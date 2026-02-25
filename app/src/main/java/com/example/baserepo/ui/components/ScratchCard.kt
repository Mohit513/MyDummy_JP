package com.example.baserepo.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.graphics.BlendMode
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.CompositingStrategy
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.clipRect
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.res.imageResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.IntSize
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.baserepo.R

@Composable
fun ScratchCardUI() {

    var scratchPath by remember { mutableStateOf(Path()) }
    val image = ImageBitmap.imageResource(
        id = R.drawable.scratch_card_png
    )
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(12.dp)
            .height(200.dp)
            .clip(RoundedCornerShape(16.dp))
    ) {

        // Bottom Reward
        Box(
            modifier = Modifier
                .matchParentSize()
                .background(Color.White),
            contentAlignment = Alignment.Center
        ) {
            Text(
                "🎉 You Won $100",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold
            )
        }

        //  TOP SCRATCH CANVAS (DRAW + CLEAR SAME PLACE)
        Canvas(
            modifier = Modifier
                .matchParentSize()
                .graphicsLayer {
                    compositingStrategy = CompositingStrategy.Offscreen
                }
                .pointerInput(Unit) {
                    detectDragGestures { change, _ ->
                        val newPath = Path().apply {
                            addPath(scratchPath)
                            addOval(
                                Rect(
                                    center = change.position,
                                    radius = 36f
                                )
                            )
                        }
                        scratchPath = newPath
                    }
                }
        ) {

            /*  DRAW FANCY CARD (SCRATCH LAYER) */

            drawImage(
                image = image,
                dstSize = IntSize(
                    width = size.width.toInt(),
                    height = size.height.toInt()
                )
            )

            /* 2️⃣ CLEAR ONLY INNER AREA (Border Safe) */
            val inset = 48f
            clipRect(
                left = inset,
                top = inset,
                right = size.width - inset,
                bottom = size.height - inset
            ) {
                drawPath(
                    path = scratchPath,
                    color = Color.Transparent,
                    style = Stroke(width = 70f),
                    blendMode = BlendMode.Clear
                )
            }
        }

    }
}