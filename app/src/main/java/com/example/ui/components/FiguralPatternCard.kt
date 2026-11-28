package com.example.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.nativeCanvas
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.ui.theme.LocalNeuColors
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

@Composable
fun FiguralPatternCard(
    figuralKey: String,
    modifier: Modifier = Modifier
) {
    val neu = LocalNeuColors.current
    val primary = MaterialTheme.colorScheme.primary
    val secondary = MaterialTheme.colorScheme.secondary
    val onSurface = MaterialTheme.colorScheme.onSurface
    val onSurfaceVariant = MaterialTheme.colorScheme.onSurfaceVariant
    val outline = MaterialTheme.colorScheme.outline
    val boxFill = neu.elevated

    NeumorphicInsetBox(
        modifier = modifier.fillMaxWidth(),
        cornerRadius = 16.dp,
        contentPadding = PaddingValues(12.dp)
    ) {
        Column(modifier = Modifier.fillMaxWidth()) {
            Text(
                text = "Diagram Penalaran Figural",
                style = MaterialTheme.typography.labelMedium,
                fontWeight = FontWeight.Bold,
                color = primary
            )
            Spacer(modifier = Modifier.height(8.dp))
            Canvas(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(112.dp)
            ) {
                when (figuralKey) {
                    "FIG_ROTATE_1" -> drawRotateSequence(primary, secondary, onSurface, outline, boxFill)
                    "FIG_DOT_MATRIX_2" -> drawDotMatrixSequence(primary, onSurface, outline, boxFill)
                    "FIG_MIRROR_3" -> drawMirrorDiagram(primary, secondary, outline, boxFill)
                    "FIG_ANALOGY_4" -> drawPolygonAnalogy(primary, secondary, onSurface, outline, boxFill)
                    "FIG_ODD_ONE_5" -> drawOddOneOut(primary, secondary, onSurfaceVariant, outline, boxFill)
                    "FIG_SERIES_6" -> drawCornerShiftSeries(primary, secondary, outline, boxFill)
                    "FIG_ROTATE_7" -> drawLShapeRotateSeries(primary, outline, boxFill)
                    "FIG_MATRIX_8" -> drawMatrix3x3(primary, secondary, outline, boxFill)
                    "FIG_ANALOGY_9" -> drawSwapAnalogy(primary, secondary, onSurface, outline, boxFill)
                    "FIG_ODD_10" -> drawAsymmetricSplitOdd(primary, secondary, onSurfaceVariant, outline, boxFill)
                    "FIG_MIRROR_11" -> drawHorizontalMirror(primary, secondary, outline, boxFill)
                    "FIG_SERIES_12" -> drawPolygonDotsSeries(primary, secondary, outline, boxFill)
                    "FIG_ANALOGY_13" -> drawRotateOutlineAnalogy(primary, secondary, onSurface, outline, boxFill)
                    "FIG_ODD_14" -> drawPolygonOuterDotsOdd(primary, secondary, onSurfaceVariant, outline, boxFill)
                    "FIG_SERIES_15" -> drawDualRotateSeries(primary, secondary, outline, boxFill)
                    "FIG_MATRIX_16" -> drawSuperpositionMatrix3x3(primary, secondary, outline, boxFill)
                    "FIG_MIRROR_17" -> drawTrapezoidVerticalMirror(primary, secondary, outline, boxFill)
                }
            }
        }
    }
}

private fun DrawScope.drawBoxFrame(x: Float, y: Float, boxSize: Float, outline: Color, boxFill: Color) {
    drawRoundRect(
        color = boxFill,
        topLeft = Offset(x, y),
        size = Size(boxSize, boxSize),
        cornerRadius = androidx.compose.ui.geometry.CornerRadius(14f, 14f)
    )
    drawRoundRect(
        color = outline,
        topLeft = Offset(x, y),
        size = Size(boxSize, boxSize),
        cornerRadius = androidx.compose.ui.geometry.CornerRadius(14f, 14f),
        style = Stroke(width = 2.5f)
    )
}

private fun DrawScope.drawRotateSequence(
    primary: Color,
    secondary: Color,
    onSurface: Color,
    outline: Color,
    boxFill: Color
) {
    val boxSize = (size.height * 0.72f).coerceAtMost(size.width / 4.8f)
    val gap = (size.width - boxSize * 4f) / 3f
    val topY = (size.height - boxSize) / 2f

    val angles = listOf(-90f, 0f, 90f) // Up, Right, Down
    for (i in 0 until 4) {
        val bx = i * (boxSize + gap)
        drawBoxFrame(bx, topY, boxSize, outline, boxFill)
        val cx = bx + boxSize / 2f
        val cy = topY + boxSize / 2f

        if (i < 3) {
            val rad = angles[i] * PI.toFloat() / 180f
            val r = boxSize * 0.30f
            val tip = Offset(cx + cos(rad) * r, cy + sin(rad) * r)
            val tail = Offset(cx - cos(rad) * r * 0.6f, cy - sin(rad) * r * 0.6f)
            drawLine(primary, tail, tip, strokeWidth = 5f)
            // Arrowhead
            val leftAng = rad + 2.5f
            val rightAng = rad - 2.5f
            val headLen = boxSize * 0.16f
            drawLine(primary, tip, Offset(tip.x + cos(leftAng) * headLen, tip.y + sin(leftAng) * headLen), strokeWidth = 5f)
            drawLine(primary, tip, Offset(tip.x + cos(rightAng) * headLen, tip.y + sin(rightAng) * headLen), strokeWidth = 5f)

            if (i % 2 == 0) {
                drawCircle(color = onSurface, radius = boxSize * 0.10f, center = Offset(cx, cy))
            } else {
                drawCircle(color = boxFill, radius = boxSize * 0.10f, center = Offset(cx, cy))
                drawCircle(color = onSurface, radius = boxSize * 0.10f, center = Offset(cx, cy), style = Stroke(3f))
            }
        } else {
            drawContext.canvas.nativeCanvas.drawText(
                "?",
                cx - 10f,
                cy + 12f,
                android.graphics.Paint().apply {
                    color = primary.toArgb()
                    textSize = boxSize * 0.45f
                    isFakeBoldText = true
                }
            )
        }
    }
}

private fun DrawScope.drawDotMatrixSequence(primary: Color, onSurface: Color, outline: Color, boxFill: Color) {
    val boxSize = (size.height * 0.72f).coerceAtMost(size.width / 4.8f)
    val gap = (size.width - boxSize * 4f) / 3f
    val topY = (size.height - boxSize) / 2f

    val dotLayouts = listOf(
        listOf(1 to 1),
        listOf(0 to 0, 1 to 1, 2 to 2),
        listOf(0 to 0, 2 to 0, 1 to 1, 0 to 2, 2 to 2)
    )

    for (i in 0 until 4) {
        val bx = i * (boxSize + gap)
        drawBoxFrame(bx, topY, boxSize, outline, boxFill)
        if (i < 3) {
            val step = boxSize / 4f
            dotLayouts[i].forEach { (gx, gy) ->
                val dx = bx + step * (gx + 1)
                val dy = topY + step * (gy + 1)
                drawCircle(color = primary, radius = boxSize * 0.08f, center = Offset(dx, dy))
            }
        } else {
            drawContext.canvas.nativeCanvas.drawText(
                "?",
                bx + boxSize / 2f - 10f,
                topY + boxSize / 2f + 12f,
                android.graphics.Paint().apply {
                    color = primary.toArgb()
                    textSize = boxSize * 0.45f
                    isFakeBoldText = true
                }
            )
        }
    }
}

private fun DrawScope.drawMirrorDiagram(primary: Color, secondary: Color, outline: Color, boxFill: Color) {
    val boxSize = (size.height * 0.80f).coerceAtMost(size.width * 0.36f)
    val centerX = size.width / 2f
    val topY = (size.height - boxSize) / 2f

    // Left object box
    val leftBoxX = centerX - boxSize - 28f
    drawBoxFrame(leftBoxX, topY, boxSize, outline, boxFill)
    val pad = boxSize * 0.20f
    val tri = Path().apply {
        moveTo(leftBoxX + pad, topY + pad)
        lineTo(leftBoxX + pad, topY + boxSize - pad)
        lineTo(leftBoxX + boxSize - pad, topY + boxSize - pad)
        close()
    }
    drawPath(tri, color = primary.copy(alpha = 0.25f))
    drawPath(tri, color = primary, style = Stroke(width = 4f))
    drawCircle(
        color = secondary,
        radius = boxSize * 0.09f,
        center = Offset(leftBoxX + boxSize * 0.24f, topY + boxSize * 0.22f)
    )

    // Vertical mirror axis
    drawLine(
        color = outline,
        start = Offset(centerX, 8f),
        end = Offset(centerX, size.height - 8f),
        strokeWidth = 4f,
        pathEffect = PathEffect.dashPathEffect(floatArrayOf(12f, 8f), 0f)
    )

    // Right target box
    val rightBoxX = centerX + 28f
    drawBoxFrame(rightBoxX, topY, boxSize, outline, boxFill)
    drawContext.canvas.nativeCanvas.drawText(
        "?",
        rightBoxX + boxSize / 2f - 10f,
        topY + boxSize / 2f + 12f,
        android.graphics.Paint().apply {
            color = primary.toArgb()
            textSize = boxSize * 0.45f
            isFakeBoldText = true
        }
    )
}

private fun DrawScope.drawPolygonAnalogy(
    primary: Color,
    secondary: Color,
    onSurface: Color,
    outline: Color,
    boxFill: Color
) {
    val boxSize = (size.height * 0.70f).coerceAtMost(size.width / 5.2f)
    val gap = (size.width - boxSize * 4f) / 4f
    val topY = (size.height - boxSize) / 2f

    fun drawPolygon(cx: Float, cy: Float, radius: Float, sides: Int, color: Color) {
        val path = Path()
        for (k in 0 until sides) {
            val angle = (-PI / 2 + 2 * PI * k / sides).toFloat()
            val px = cx + cos(angle) * radius
            val py = cy + sin(angle) * radius
            if (k == 0) path.moveTo(px, py) else path.lineTo(px, py)
        }
        path.close()
        drawPath(path, color = color, style = Stroke(width = 3.5f))
    }

    val x0 = gap * 0.4f
    val x1 = x0 + boxSize + gap * 0.6f
    val x2 = x1 + boxSize + gap * 1.2f
    val x3 = x2 + boxSize + gap * 0.6f
    val xs = listOf(x0, x1, x2, x3)

    xs.forEachIndexed { idx, bx ->
        drawBoxFrame(bx, topY, boxSize, outline, boxFill)
        val cx = bx + boxSize / 2f
        val cy = topY + boxSize / 2f
        val r = boxSize * 0.34f
        when (idx) {
            0 -> {
                drawPolygon(cx, cy, r, 3, primary)
                drawLine(secondary, Offset(cx, cy - r * 0.4f), Offset(cx, cy + r * 0.4f), strokeWidth = 3f)
            }
            1 -> {
                drawPolygon(cx, cy, r, 4, primary)
                drawLine(secondary, Offset(cx - r * 0.3f, cy - r * 0.3f), Offset(cx + r * 0.3f, cy + r * 0.3f), strokeWidth = 3f)
                drawLine(secondary, Offset(cx + r * 0.3f, cy - r * 0.3f), Offset(cx - r * 0.3f, cy + r * 0.3f), strokeWidth = 3f)
            }
            2 -> {
                drawPolygon(cx, cy, r, 5, primary)
                drawLine(secondary, Offset(cx - r * 0.3f, cy), Offset(cx + r * 0.3f, cy), strokeWidth = 3f)
                drawLine(secondary, Offset(cx, cy - r * 0.3f), Offset(cx, cy + r * 0.3f), strokeWidth = 3f)
            }
            3 -> {
                drawContext.canvas.nativeCanvas.drawText(
                    "?",
                    cx - 10f,
                    cy + 12f,
                    android.graphics.Paint().apply {
                        color = primary.toArgb()
                        textSize = boxSize * 0.45f
                        isFakeBoldText = true
                    }
                )
            }
        }
    }

    // ":" separator between pairs
    val midX = (x1 + boxSize + x2) / 2f
    drawCircle(onSurface, radius = 4f, center = Offset(midX, topY + boxSize * 0.38f))
    drawCircle(onSurface, radius = 4f, center = Offset(midX, topY + boxSize * 0.62f))
}

private fun DrawScope.drawOddOneOut(
    primary: Color,
    secondary: Color,
    onSurfaceVariant: Color,
    outline: Color,
    boxFill: Color
) {
    val boxSize = (size.height * 0.68f).coerceAtMost(size.width / 5.8f)
    val gap = (size.width - boxSize * 5f) / 4f
    val topY = (size.height - boxSize) / 2f

    val specs = listOf(3 to 3, 4 to 4, 6 to 6, 5 to 3, 4 to 4)
    specs.forEachIndexed { idx, (sides, dots) ->
        val bx = idx * (boxSize + gap)
        drawBoxFrame(bx, topY, boxSize, outline, boxFill)
        val cx = bx + boxSize / 2f
        val cy = topY + boxSize / 2f
        val r = boxSize * 0.34f

        val path = Path()
        for (k in 0 until sides) {
            val angle = (if (idx == 4) 0.0 else -PI / 2 + PI / 4 * (if (sides == 4) 1 else 0)) + 2 * PI * k / sides
            val px = cx + cos(angle).toFloat() * r
            val py = cy + sin(angle).toFloat() * r
            if (k == 0) path.moveTo(px, py) else path.lineTo(px, py)
        }
        path.close()
        drawPath(path, color = primary, style = Stroke(width = 3f))

        // Draw dots inside
        for (d in 0 until dots) {
            val ang = (2 * PI * d / dots).toFloat()
            val dr = r * 0.42f
            drawCircle(
                color = secondary,
                radius = 4f,
                center = Offset(cx + cos(ang) * dr, cy + sin(ang) * dr)
            )
        }

        drawContext.canvas.nativeCanvas.drawText(
            "(${idx + 1})",
            cx - 12f,
            topY + boxSize + 20f,
            android.graphics.Paint().apply {
                color = onSurfaceVariant.toArgb()
                textSize = 22f
                isFakeBoldText = true
            }
        )
    }
}

private fun DrawScope.drawCornerShiftSeries(primary: Color, secondary: Color, outline: Color, boxFill: Color) {
    val boxSize = (size.height * 0.72f).coerceAtMost(size.width / 4.8f)
    val gap = (size.width - boxSize * 4f) / 3f
    val topY = (size.height - boxSize) / 2f

    // Steps 0, 1, 2: dot at TopLeft, TopRight, BottomRight; diagonal alternates / and \
    val dotPositions = listOf(0 to 0, 1 to 0, 1 to 1)
    for (i in 0 until 4) {
        val bx = i * (boxSize + gap)
        drawBoxFrame(bx, topY, boxSize, outline, boxFill)
        if (i < 3) {
            val pad = boxSize * 0.2f
            if (i % 2 == 0) {
                // "/" diagonal
                drawLine(
                    primary,
                    Offset(bx + pad, topY + boxSize - pad),
                    Offset(bx + boxSize - pad, topY + pad),
                    strokeWidth = 3.5f
                )
            } else {
                // "\" diagonal
                drawLine(
                    primary,
                    Offset(bx + pad, topY + pad),
                    Offset(bx + boxSize - pad, topY + boxSize - pad),
                    strokeWidth = 3.5f
                )
            }
            val (dx, dy) = dotPositions[i]
            val cx = if (dx == 0) bx + pad else bx + boxSize - pad
            val cy = if (dy == 0) topY + pad else topY + boxSize - pad
            drawCircle(color = secondary, radius = boxSize * 0.09f, center = Offset(cx, cy))
        } else {
            drawContext.canvas.nativeCanvas.drawText(
                "?",
                bx + boxSize / 2f - 10f,
                topY + boxSize / 2f + 12f,
                android.graphics.Paint().apply {
                    color = primary.toArgb()
                    textSize = boxSize * 0.45f
                    isFakeBoldText = true
                }
            )
        }
    }
}

private fun DrawScope.drawLShapeRotateSeries(primary: Color, outline: Color, boxFill: Color) {
    val boxSize = (size.height * 0.72f).coerceAtMost(size.width / 4.8f)
    val gap = (size.width - boxSize * 4f) / 3f
    val topY = (size.height - boxSize) / 2f

    for (i in 0 until 4) {
        val bx = i * (boxSize + gap)
        drawBoxFrame(bx, topY, boxSize, outline, boxFill)
        val pad = boxSize * 0.24f
        val left = bx + pad
        val right = bx + boxSize - pad
        val top = topY + pad
        val bottom = topY + boxSize - pad

        when (i) {
            0 -> { // └ (Kiri Bawah)
                drawLine(primary, Offset(left, top), Offset(left, bottom), strokeWidth = 5f)
                drawLine(primary, Offset(left, bottom), Offset(right, bottom), strokeWidth = 5f)
            }
            1 -> { // ┘ (Kanan Bawah)
                drawLine(primary, Offset(right, top), Offset(right, bottom), strokeWidth = 5f)
                drawLine(primary, Offset(left, bottom), Offset(right, bottom), strokeWidth = 5f)
            }
            2 -> { // ┐ (Kanan Atas)
                drawLine(primary, Offset(left, top), Offset(right, top), strokeWidth = 5f)
                drawLine(primary, Offset(right, top), Offset(right, bottom), strokeWidth = 5f)
            }
            else -> {
                drawContext.canvas.nativeCanvas.drawText(
                    "?",
                    bx + boxSize / 2f - 10f,
                    topY + boxSize / 2f + 12f,
                    android.graphics.Paint().apply {
                        color = primary.toArgb()
                        textSize = boxSize * 0.45f
                        isFakeBoldText = true
                    }
                )
            }
        }
    }
}

private fun DrawScope.drawMatrix3x3(primary: Color, secondary: Color, outline: Color, boxFill: Color) {
    val gridSize = size.height * 0.94f
    val cell = gridSize / 3f
    val startX = (size.width - gridSize) / 2f
    val startY = (size.height - gridSize) / 2f

    // Shapes: 0=Circle, 1=Triangle, 2=Square
    // Styles: 0=Solid, 1=Outline, 2=LightFill
    val matrix = listOf(
        listOf(0 to 0, 1 to 1, 2 to 2),
        listOf(1 to 2, 2 to 0, 0 to 1),
        listOf(2 to 0, 1 to 2, null)
    )

    for (r in 0 until 3) {
        for (c in 0 until 3) {
            val x = startX + c * cell
            val y = startY + r * cell
            drawRect(
                color = boxFill,
                topLeft = Offset(x, y),
                size = Size(cell, cell)
            )
            drawRect(
                color = outline,
                topLeft = Offset(x, y),
                size = Size(cell, cell),
                style = Stroke(width = 2f)
            )

            val spec = matrix[r][c]
            val cx = x + cell / 2f
            val cy = y + cell / 2f
            val rad = cell * 0.30f

            if (spec == null) {
                drawContext.canvas.nativeCanvas.drawText(
                    "?",
                    cx - 7f,
                    cy + 9f,
                    android.graphics.Paint().apply {
                        color = primary.toArgb()
                        textSize = cell * 0.55f
                        isFakeBoldText = true
                    }
                )
            } else {
                val (shape, style) = spec
                val fillColor = when (style) {
                    0 -> primary
                    2 -> secondary.copy(alpha = 0.35f)
                    else -> Color.Transparent
                }
                when (shape) {
                    0 -> {
                        if (fillColor != Color.Transparent) {
                            drawCircle(color = fillColor, radius = rad, center = Offset(cx, cy))
                        }
                        drawCircle(color = primary, radius = rad, center = Offset(cx, cy), style = Stroke(2.5f))
                    }
                    1 -> {
                        val path = Path().apply {
                            moveTo(cx, cy - rad)
                            lineTo(cx - rad, cy + rad * 0.85f)
                            lineTo(cx + rad, cy + rad * 0.85f)
                            close()
                        }
                        if (fillColor != Color.Transparent) drawPath(path, color = fillColor)
                        drawPath(path, color = primary, style = Stroke(2.5f))
                    }
                    else -> {
                        val tl = Offset(cx - rad, cy - rad)
                        val sz = Size(rad * 2f, rad * 2f)
                        if (fillColor != Color.Transparent) drawRect(color = fillColor, topLeft = tl, size = sz)
                        drawRect(color = primary, topLeft = tl, size = sz, style = Stroke(2.5f))
                    }
                }
            }
        }
    }
}

private fun DrawScope.drawSwapAnalogy(
    primary: Color,
    secondary: Color,
    onSurface: Color,
    outline: Color,
    boxFill: Color
) {
    val boxSize = (size.height * 0.70f).coerceAtMost(size.width / 5.2f)
    val gap = (size.width - boxSize * 4f) / 4f
    val topY = (size.height - boxSize) / 2f

    val x0 = gap * 0.4f
    val x1 = x0 + boxSize + gap * 0.6f
    val x2 = x1 + boxSize + gap * 1.2f
    val x3 = x2 + boxSize + gap * 0.6f
    val xs = listOf(x0, x1, x2, x3)

    xs.forEachIndexed { idx, bx ->
        drawBoxFrame(bx, topY, boxSize, outline, boxFill)
        val cx = bx + boxSize / 2f
        val cy = topY + boxSize / 2f
        val outerR = boxSize * 0.34f
        val innerR = boxSize * 0.14f

        when (idx) {
            0 -> {
                drawRect(
                    color = primary,
                    topLeft = Offset(cx - outerR, cy - outerR),
                    size = Size(outerR * 2f, outerR * 2f),
                    style = Stroke(3.5f)
                )
                drawCircle(color = secondary, radius = innerR, center = Offset(cx, cy), style = Stroke(3f))
            }
            1 -> {
                drawCircle(color = primary, radius = outerR, center = Offset(cx, cy), style = Stroke(3.5f))
                drawRect(
                    color = secondary,
                    topLeft = Offset(cx - innerR, cy - innerR),
                    size = Size(innerR * 2f, innerR * 2f)
                )
            }
            2 -> {
                val tri = Path().apply {
                    moveTo(cx, cy - outerR)
                    lineTo(cx - outerR, cy + outerR * 0.85f)
                    lineTo(cx + outerR, cy + outerR * 0.85f)
                    close()
                }
                drawPath(tri, color = primary, style = Stroke(3.5f))
                val diamond = Path().apply {
                    moveTo(cx, cy - innerR + 4f)
                    lineTo(cx + innerR, cy + 4f)
                    lineTo(cx, cy + innerR + 4f)
                    lineTo(cx - innerR, cy + 4f)
                    close()
                }
                drawPath(diamond, color = secondary, style = Stroke(3f))
            }
            else -> {
                drawContext.canvas.nativeCanvas.drawText(
                    "?",
                    cx - 10f,
                    cy + 12f,
                    android.graphics.Paint().apply {
                        color = primary.toArgb()
                        textSize = boxSize * 0.45f
                        isFakeBoldText = true
                    }
                )
            }
        }
    }

    val midX = (x1 + boxSize + x2) / 2f
    drawCircle(onSurface, radius = 4f, center = Offset(midX, topY + boxSize * 0.38f))
    drawCircle(onSurface, radius = 4f, center = Offset(midX, topY + boxSize * 0.62f))
}

private fun DrawScope.drawAsymmetricSplitOdd(
    primary: Color,
    secondary: Color,
    onSurfaceVariant: Color,
    outline: Color,
    boxFill: Color
) {
    val boxSize = (size.height * 0.68f).coerceAtMost(size.width / 5.8f)
    val gap = (size.width - boxSize * 5f) / 4f
    val topY = (size.height - boxSize) / 2f

    for (idx in 0 until 5) {
        val bx = idx * (boxSize + gap)
        drawBoxFrame(bx, topY, boxSize, outline, boxFill)
        val cx = bx + boxSize / 2f
        val cy = topY + boxSize / 2f
        val r = boxSize * 0.34f

        when (idx) {
            0 -> {
                drawCircle(primary, radius = r, center = Offset(cx, cy), style = Stroke(3f))
                drawLine(secondary, Offset(cx, cy - r), Offset(cx, cy + r), strokeWidth = 3f)
            }
            1 -> {
                drawRect(primary, Offset(cx - r, cy - r), Size(r * 2f, r * 2f), style = Stroke(3f))
                drawLine(secondary, Offset(cx - r, cy - r), Offset(cx + r, cy + r), strokeWidth = 3f)
            }
            2 -> {
                // Asymmetric split (not passing through center)
                drawCircle(primary, radius = r, center = Offset(cx, cy), style = Stroke(3f))
                drawLine(secondary, Offset(cx + r * 0.45f, cy - r * 0.88f), Offset(cx + r * 0.45f, cy + r * 0.88f), strokeWidth = 3f)
            }
            3 -> {
                val tri = Path().apply {
                    moveTo(cx, cy - r)
                    lineTo(cx - r, cy + r * 0.85f)
                    lineTo(cx + r, cy + r * 0.85f)
                    close()
                }
                drawPath(tri, color = primary, style = Stroke(3f))
                drawLine(secondary, Offset(cx, cy - r), Offset(cx, cy + r * 0.85f), strokeWidth = 3f)
            }
            else -> {
                drawRect(primary, Offset(cx - r, cy - r), Size(r * 2f, r * 2f), style = Stroke(3f))
                drawLine(secondary, Offset(cx - r, cy), Offset(cx + r, cy), strokeWidth = 3f)
            }
        }

        drawContext.canvas.nativeCanvas.drawText(
            "(${idx + 1})",
            cx - 12f,
            topY + boxSize + 20f,
            android.graphics.Paint().apply {
                color = onSurfaceVariant.toArgb()
                textSize = 22f
                isFakeBoldText = true
            }
        )
    }
}

private fun DrawScope.drawHorizontalMirror(primary: Color, secondary: Color, outline: Color, boxFill: Color) {
    val boxSize = (size.height * 0.40f).coerceAtMost(size.width * 0.36f)
    val centerX = size.width / 2f
    val centerY = size.height / 2f

    // Top box
    val topBoxY = centerY - boxSize - 10f
    val boxX = centerX - boxSize / 2f
    drawBoxFrame(boxX, topBoxY, boxSize, outline, boxFill)

    // Arrow pointing up-right inside top box + dot on top-left
    val pad = boxSize * 0.24f
    val start = Offset(boxX + pad, topBoxY + boxSize - pad)
    val tip = Offset(boxX + boxSize - pad, topBoxY + pad)
    drawLine(primary, start, tip, strokeWidth = 4f)
    drawLine(primary, tip, Offset(tip.x - boxSize * 0.16f, tip.y), strokeWidth = 4f)
    drawLine(primary, tip, Offset(tip.x, tip.y + boxSize * 0.16f), strokeWidth = 4f)
    drawCircle(secondary, radius = boxSize * 0.09f, center = Offset(boxX + pad, topBoxY + pad))

    // Horizontal mirror axis
    drawLine(
        color = outline,
        start = Offset(centerX - boxSize * 0.8f, centerY),
        end = Offset(centerX + boxSize * 0.8f, centerY),
        strokeWidth = 3.5f,
        pathEffect = PathEffect.dashPathEffect(floatArrayOf(10f, 6f), 0f)
    )

    // Bottom target box
    val bottomBoxY = centerY + 10f
    drawBoxFrame(boxX, bottomBoxY, boxSize, outline, boxFill)
    drawContext.canvas.nativeCanvas.drawText(
        "?",
        centerX - 8f,
        bottomBoxY + boxSize / 2f + 10f,
        android.graphics.Paint().apply {
            color = primary.toArgb()
            textSize = boxSize * 0.50f
            isFakeBoldText = true
        }
    )
}

private fun DrawScope.drawPolygonDotsSeries(primary: Color, secondary: Color, outline: Color, boxFill: Color) {
    val boxSize = (size.height * 0.72f).coerceAtMost(size.width / 4.8f)
    val gap = (size.width - boxSize * 4f) / 3f
    val topY = (size.height - boxSize) / 2f

    val specs = listOf(3 to 1, 4 to 2, 5 to 3)
    for (i in 0 until 4) {
        val bx = i * (boxSize + gap)
        drawBoxFrame(bx, topY, boxSize, outline, boxFill)
        val cx = bx + boxSize / 2f
        val cy = topY + boxSize / 2f
        if (i < 3) {
            val (sides, dots) = specs[i]
            val r = boxSize * 0.34f
            val path = Path()
            for (k in 0 until sides) {
                val angle = (-PI / 2 + (if (sides == 4) PI / 4 else 0.0) + 2 * PI * k / sides).toFloat()
                val px = cx + cos(angle) * r
                val py = cy + sin(angle) * r
                if (k == 0) path.moveTo(px, py) else path.lineTo(px, py)
            }
            path.close()
            drawPath(path, color = primary, style = Stroke(3.2f))

            for (d in 0 until dots) {
                val offset = (d - (dots - 1) / 2f) * (boxSize * 0.14f)
                drawCircle(color = secondary, radius = 4f, center = Offset(cx + offset, cy))
            }
        } else {
            drawContext.canvas.nativeCanvas.drawText(
                "?",
                cx - 10f,
                cy + 12f,
                android.graphics.Paint().apply {
                    color = primary.toArgb()
                    textSize = boxSize * 0.45f
                    isFakeBoldText = true
                }
            )
        }
    }
}

private fun DrawScope.drawRotateOutlineAnalogy(
    primary: Color,
    secondary: Color,
    onSurface: Color,
    outline: Color,
    boxFill: Color
) {
    val boxSize = (size.height * 0.70f).coerceAtMost(size.width / 5.2f)
    val gap = (size.width - boxSize * 4f) / 4f
    val topY = (size.height - boxSize) / 2f

    val x0 = gap * 0.4f
    val x1 = x0 + boxSize + gap * 0.6f
    val x2 = x1 + boxSize + gap * 1.2f
    val x3 = x2 + boxSize + gap * 0.6f
    val xs = listOf(x0, x1, x2, x3)

    fun drawSmallStar(sx: Float, sy: Float, sr: Float) {
        val star = Path().apply {
            moveTo(sx, sy - sr)
            lineTo(sx + sr * 0.35f, sy - sr * 0.35f)
            lineTo(sx + sr, sy)
            lineTo(sx + sr * 0.35f, sy + sr * 0.35f)
            lineTo(sx, sy + sr)
            lineTo(sx - sr * 0.35f, sy + sr * 0.35f)
            lineTo(sx - sr, sy)
            lineTo(sx - sr * 0.35f, sy - sr * 0.35f)
            close()
        }
        drawPath(star, color = secondary)
    }

    xs.forEachIndexed { idx, bx ->
        drawBoxFrame(bx, topY, boxSize, outline, boxFill)
        val cx = bx + boxSize / 2f
        val cy = topY + boxSize / 2f
        val r = boxSize * 0.28f

        when (idx) {
            0 -> {
                // Filled up arrow + star on left
                val arrow = Path().apply {
                    moveTo(cx, cy - r)
                    lineTo(cx + r * 0.75f, cy + r * 0.6f)
                    lineTo(cx - r * 0.75f, cy + r * 0.6f)
                    close()
                }
                drawPath(arrow, color = primary)
                drawSmallStar(bx + boxSize * 0.18f, cy, boxSize * 0.10f)
            }
            1 -> {
                // Outline right arrow + star on top
                val arrow = Path().apply {
                    moveTo(cx + r, cy)
                    lineTo(cx - r * 0.6f, cy - r * 0.75f)
                    lineTo(cx - r * 0.6f, cy + r * 0.75f)
                    close()
                }
                drawPath(arrow, color = primary, style = Stroke(3f))
                drawSmallStar(cx, topY + boxSize * 0.18f, boxSize * 0.10f)
            }
            2 -> {
                // Filled inverted-L (┌) facing bottom-right + dot on top
                val pad = boxSize * 0.28f
                val t = boxSize * 0.14f
                val lPath = Path().apply {
                    moveTo(bx + pad, topY + pad + boxSize * 0.06f)
                    lineTo(bx + boxSize - pad, topY + pad + boxSize * 0.06f)
                    lineTo(bx + boxSize - pad, topY + pad + boxSize * 0.06f + t)
                    lineTo(bx + pad + t, topY + pad + boxSize * 0.06f + t)
                    lineTo(bx + pad + t, topY + boxSize - pad + boxSize * 0.04f)
                    lineTo(bx + pad, topY + boxSize - pad + boxSize * 0.04f)
                    close()
                }
                drawPath(lPath, color = primary)
                drawCircle(secondary, radius = boxSize * 0.08f, center = Offset(cx, topY + boxSize * 0.16f))
            }
            else -> {
                drawContext.canvas.nativeCanvas.drawText(
                    "?",
                    cx - 10f,
                    cy + 12f,
                    android.graphics.Paint().apply {
                        color = primary.toArgb()
                        textSize = boxSize * 0.45f
                        isFakeBoldText = true
                    }
                )
            }
        }
    }

    val midX = (x1 + boxSize + x2) / 2f
    drawCircle(onSurface, radius = 4f, center = Offset(midX, topY + boxSize * 0.38f))
    drawCircle(onSurface, radius = 4f, center = Offset(midX, topY + boxSize * 0.62f))
}

private fun DrawScope.drawPolygonOuterDotsOdd(
    primary: Color,
    secondary: Color,
    onSurfaceVariant: Color,
    outline: Color,
    boxFill: Color
) {
    val boxSize = (size.height * 0.68f).coerceAtMost(size.width / 5.8f)
    val gap = (size.width - boxSize * 5f) / 4f
    val topY = (size.height - boxSize) / 2f

    // (sides, outerDots) - index 3 has triangle (3) with 4 dots
    val specs = listOf(3 to 3, 4 to 4, 5 to 5, 3 to 4, 6 to 6)
    specs.forEachIndexed { idx, (sides, dots) ->
        val bx = idx * (boxSize + gap)
        drawBoxFrame(bx, topY, boxSize, outline, boxFill)
        val cx = bx + boxSize / 2f
        val cy = topY + boxSize / 2f
        val r = boxSize * 0.25f

        val path = Path()
        for (k in 0 until sides) {
            val angle = (-PI / 2 + (if (sides == 4) PI / 4 else 0.0) + 2 * PI * k / sides).toFloat()
            val px = cx + cos(angle) * r
            val py = cy + sin(angle) * r
            if (k == 0) path.moveTo(px, py) else path.lineTo(px, py)
        }
        path.close()
        drawPath(path, color = primary, style = Stroke(3f))

        val outerR = boxSize * 0.38f
        for (d in 0 until dots) {
            val ang = (-PI / 2 + 2 * PI * d / dots).toFloat()
            drawCircle(
                color = secondary,
                radius = 3.5f,
                center = Offset(cx + cos(ang) * outerR, cy + sin(ang) * outerR)
            )
        }

        drawContext.canvas.nativeCanvas.drawText(
            "(${idx + 1})",
            cx - 12f,
            topY + boxSize + 20f,
            android.graphics.Paint().apply {
                color = onSurfaceVariant.toArgb()
                textSize = 22f
                isFakeBoldText = true
            }
        )
    }
}

private fun DrawScope.drawDualRotateSeries(primary: Color, secondary: Color, outline: Color, boxFill: Color) {
    val boxSize = (size.height * 0.72f).coerceAtMost(size.width / 4.8f)
    val gap = (size.width - boxSize * 4f) / 3f
    val topY = (size.height - boxSize) / 2f

    // Needle angles: Up (-90), Right (0), Down (90)
    // Corner dot CCW: TopRight (1,0), TopLeft (0,0), BottomLeft (0,1)
    val needleAngles = listOf(-90f, 0f, 90f)
    val dotCorners = listOf(1 to 0, 0 to 0, 0 to 1)

    for (i in 0 until 4) {
        val bx = i * (boxSize + gap)
        drawBoxFrame(bx, topY, boxSize, outline, boxFill)
        val cx = bx + boxSize / 2f
        val cy = topY + boxSize / 2f

        if (i < 3) {
            val rad = needleAngles[i] * PI.toFloat() / 180f
            val r = boxSize * 0.28f
            val tip = Offset(cx + cos(rad) * r, cy + sin(rad) * r)
            drawLine(primary, Offset(cx, cy), tip, strokeWidth = 4.5f)
            drawCircle(primary, radius = 4.5f, center = Offset(cx, cy))

            val pad = boxSize * 0.2f
            val sqSize = boxSize * 0.16f
            val (dx, dy) = dotCorners[i]
            val sx = if (dx == 0) bx + pad - sqSize / 2f else bx + boxSize - pad - sqSize / 2f
            val sy = if (dy == 0) topY + pad - sqSize / 2f else topY + boxSize - pad - sqSize / 2f
            drawRect(color = secondary, topLeft = Offset(sx, sy), size = Size(sqSize, sqSize))
        } else {
            drawContext.canvas.nativeCanvas.drawText(
                "?",
                cx - 10f,
                cy + 12f,
                android.graphics.Paint().apply {
                    color = primary.toArgb()
                    textSize = boxSize * 0.45f
                    isFakeBoldText = true
                }
            )
        }
    }
}

private fun DrawScope.drawSuperpositionMatrix3x3(primary: Color, secondary: Color, outline: Color, boxFill: Color) {
    val gridSize = size.height * 0.94f
    val cell = gridSize / 3f
    val startX = (size.width - gridSize) / 2f
    val startY = (size.height - gridSize) / 2f

    for (r in 0 until 3) {
        for (c in 0 until 3) {
            val x = startX + c * cell
            val y = startY + r * cell
            drawRect(
                color = boxFill,
                topLeft = Offset(x, y),
                size = Size(cell, cell)
            )
            drawRect(
                color = outline,
                topLeft = Offset(x, y),
                size = Size(cell, cell),
                style = Stroke(width = 2f)
            )

            val cx = x + cell / 2f
            val cy = y + cell / 2f
            val rad = cell * 0.28f

            when (r to c) {
                0 to 0 -> drawLine(primary, Offset(cx - rad, cy), Offset(cx + rad, cy), strokeWidth = 3f)
                0 to 1 -> drawLine(secondary, Offset(cx, cy - rad), Offset(cx, cy + rad), strokeWidth = 3f)
                0 to 2 -> {
                    drawLine(primary, Offset(cx - rad, cy), Offset(cx + rad, cy), strokeWidth = 3f)
                    drawLine(secondary, Offset(cx, cy - rad), Offset(cx, cy + rad), strokeWidth = 3f)
                }
                1 to 0 -> drawCircle(primary, radius = rad, center = Offset(cx, cy), style = Stroke(2.5f))
                1 to 1 -> drawLine(secondary, Offset(cx - rad, cy + rad), Offset(cx + rad, cy - rad), strokeWidth = 3f)
                1 to 2 -> {
                    drawCircle(primary, radius = rad, center = Offset(cx, cy), style = Stroke(2.5f))
                    drawLine(secondary, Offset(cx - rad * 0.7f, cy + rad * 0.7f), Offset(cx + rad * 0.7f, cy - rad * 0.7f), strokeWidth = 3f)
                }
                2 to 0 -> drawRect(primary, Offset(cx - rad, cy - rad), Size(rad * 2f, rad * 2f), style = Stroke(2.5f))
                2 to 1 -> {
                    drawLine(secondary, Offset(cx - rad, cy - rad), Offset(cx + rad, cy + rad), strokeWidth = 3f)
                    drawLine(secondary, Offset(cx + rad, cy - rad), Offset(cx - rad, cy + rad), strokeWidth = 3f)
                }
                else -> {
                    drawContext.canvas.nativeCanvas.drawText(
                        "?",
                        cx - 7f,
                        cy + 9f,
                        android.graphics.Paint().apply {
                            color = primary.toArgb()
                            textSize = cell * 0.55f
                            isFakeBoldText = true
                        }
                    )
                }
            }
        }
    }
}

private fun DrawScope.drawTrapezoidVerticalMirror(primary: Color, secondary: Color, outline: Color, boxFill: Color) {
    val boxSize = (size.height * 0.80f).coerceAtMost(size.width * 0.36f)
    val centerX = size.width / 2f
    val topY = (size.height - boxSize) / 2f

    // Left object box: right trapezoid with vertical edge on left, slanted edge on right + dot top-right
    val leftBoxX = centerX - boxSize - 28f
    drawBoxFrame(leftBoxX, topY, boxSize, outline, boxFill)
    val pad = boxSize * 0.22f
    val trap = Path().apply {
        moveTo(leftBoxX + pad, topY + pad)
        lineTo(leftBoxX + boxSize - pad * 1.4f, topY + pad)
        lineTo(leftBoxX + boxSize - pad, topY + boxSize - pad)
        lineTo(leftBoxX + pad, topY + boxSize - pad)
        close()
    }
    drawPath(trap, color = primary.copy(alpha = 0.22f))
    drawPath(trap, color = primary, style = Stroke(width = 3.5f))
    drawCircle(
        color = secondary,
        radius = boxSize * 0.09f,
        center = Offset(leftBoxX + boxSize - pad * 0.9f, topY + pad)
    )

    // Vertical mirror axis
    drawLine(
        color = outline,
        start = Offset(centerX, 8f),
        end = Offset(centerX, size.height - 8f),
        strokeWidth = 4f,
        pathEffect = PathEffect.dashPathEffect(floatArrayOf(12f, 8f), 0f)
    )

    // Right target box
    val rightBoxX = centerX + 28f
    drawBoxFrame(rightBoxX, topY, boxSize, outline, boxFill)
    drawContext.canvas.nativeCanvas.drawText(
        "?",
        rightBoxX + boxSize / 2f - 10f,
        topY + boxSize / 2f + 12f,
        android.graphics.Paint().apply {
            color = primary.toArgb()
            textSize = boxSize * 0.45f
            isFakeBoldText = true
        }
    )
}
