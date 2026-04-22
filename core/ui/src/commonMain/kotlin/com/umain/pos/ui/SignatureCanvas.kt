package com.umain.pos.ui

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.unit.dp
import com.umain.pos.designsystem.PosColors
import com.umain.pos.designsystem.PosRadius

/** In-memory signature capture. Emits `hasStrokes` up so the Confirm button can enable. */
@Composable
fun SignatureCanvas(
    onStrokesChanged: (hasStrokes: Boolean) -> Unit,
    modifier: Modifier = Modifier,
) {
    val paths = remember { mutableStateListOf<Path>() }
    var current by remember { mutableStateOf<Path?>(null) }

    Box(
        modifier =
            modifier
                .clip(RoundedCornerShape(PosRadius.md))
                .background(PosColors.bgSurface)
                .padding(1.dp),
    ) {
        Canvas(
            modifier =
                Modifier
                    .fillMaxSize()
                    .pointerInput(Unit) {
                        detectDragGestures(
                            onDragStart = { offset ->
                                current = Path().apply { moveTo(offset.x, offset.y) }
                            },
                            onDrag = { change, _ ->
                                current = current?.apply { lineTo(change.position.x, change.position.y) }
                            },
                            onDragEnd = {
                                current?.let {
                                    paths += it
                                    onStrokesChanged(true)
                                }
                                current = null
                            },
                        )
                    },
        ) {
            // Dashed border
            drawRoundRect(
                color = PosColors.onSurfaceMuted,
                size = size,
                cornerRadius =
                    androidx.compose.ui.geometry
                        .CornerRadius(24f, 24f),
                style = Stroke(width = 2f, pathEffect = PathEffect.dashPathEffect(floatArrayOf(12f, 12f))),
            )
            paths.forEach { p ->
                drawPath(p, color = PosColors.onSurface, style = Stroke(width = 4f))
            }
            current?.let { p ->
                drawPath(p, color = PosColors.onSurface, style = Stroke(width = 4f))
            }
        }

        // Erase button
        Box(
            modifier =
                Modifier
                    .align(Alignment.BottomStart)
                    .padding(12.dp)
                    .size(32.dp),
            contentAlignment = Alignment.Center,
        ) {
            Icon(
                Icons.Default.Clear,
                contentDescription = "Clear signature",
                tint = PosColors.onSurfaceMuted,
                modifier =
                    Modifier
                        .size(20.dp)
                        .pointerInput(Unit) {
                            detectDragGestures(onDragStart = {
                                paths.clear()
                                current = null
                                onStrokesChanged(false)
                            }) { _, _ -> }
                        },
            )
        }
    }
}
