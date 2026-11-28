package com.example.ui.components

import android.graphics.BlurMaskFilter
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.sizeIn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.composed
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.draw.scale
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Paint
import androidx.compose.ui.graphics.drawscope.drawIntoCanvas
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.model.QuestionCategory
import com.example.ui.theme.LocalNeuColors
import java.util.Locale

fun formatCountdownSeconds(totalSeconds: Int): String {
    val safe = totalSeconds.coerceAtLeast(0)
    val mins = safe / 60
    val secs = safe % 60
    return String.format(Locale.US, "%02d:%02d", mins, secs)
}

fun formatDurationIndonesian(seconds: Int): String {
    val safe = seconds.coerceAtLeast(0)
    val mins = safe / 60
    val secs = safe % 60
    return if (mins > 0) "${mins}m ${secs}d" else "${secs} detik"
}

/**
 * Modifier Soft Neumorphism (Extruded / Timbul) dengan dua bayangan arah berlawanan
 * serta highlight rim tipis untuk kesan clay UI modern.
 */
fun Modifier.softNeumorphic(
    cornerRadius: Dp = 20.dp,
    shadowElevation: Dp = 6.dp,
    blurRadius: Dp = 12.dp,
    surfaceColor: Color? = null
): Modifier = composed {
    val neu = LocalNeuColors.current
    val fill = surfaceColor ?: neu.surface
    val lightShadow = neu.lightShadow
    val darkShadow = neu.darkShadow

    this
        .drawBehind {
            val offsetPx = shadowElevation.toPx()
            val blurPx = blurRadius.toPx().coerceAtLeast(1f)
            val cornerPx = cornerRadius.toPx()

            drawIntoCanvas { canvas ->
                val lightPaint = Paint().apply {
                    asFrameworkPaint().apply {
                        isAntiAlias = true
                        color = lightShadow.toArgb()
                        maskFilter = BlurMaskFilter(blurPx, BlurMaskFilter.Blur.NORMAL)
                    }
                }
                val darkPaint = Paint().apply {
                    asFrameworkPaint().apply {
                        isAntiAlias = true
                        color = darkShadow.toArgb()
                        maskFilter = BlurMaskFilter(blurPx, BlurMaskFilter.Blur.NORMAL)
                    }
                }

                canvas.drawRoundRect(
                    left = -offsetPx * 0.65f,
                    top = -offsetPx * 0.65f,
                    right = size.width - offsetPx * 0.25f,
                    bottom = size.height - offsetPx * 0.25f,
                    radiusX = cornerPx,
                    radiusY = cornerPx,
                    paint = lightPaint
                )
                canvas.drawRoundRect(
                    left = offsetPx * 0.35f,
                    top = offsetPx * 0.35f,
                    right = size.width + offsetPx * 0.75f,
                    bottom = size.height + offsetPx * 0.75f,
                    radiusX = cornerPx,
                    radiusY = cornerPx,
                    paint = darkPaint
                )
            }
        }
        .clip(RoundedCornerShape(cornerRadius))
        .background(fill)
        .border(
            width = 1.dp,
            brush = Brush.linearGradient(
                colors = listOf(
                    lightShadow.copy(alpha = 0.85f),
                    darkShadow.copy(alpha = 0.28f)
                )
            ),
            shape = RoundedCornerShape(cornerRadius)
        )
}

@Composable
fun NeumorphicCard(
    modifier: Modifier = Modifier,
    cornerRadius: Dp = 20.dp,
    shadowElevation: Dp = 6.dp,
    surfaceColor: Color? = null,
    contentPadding: PaddingValues = PaddingValues(16.dp),
    content: @Composable BoxScope.() -> Unit
) {
    Box(
        modifier = modifier
            .softNeumorphic(
                cornerRadius = cornerRadius,
                shadowElevation = shadowElevation,
                surfaceColor = surfaceColor
            )
            .padding(contentPadding),
        content = content
    )
}

@Composable
fun NeumorphicInsetBox(
    modifier: Modifier = Modifier,
    cornerRadius: Dp = 16.dp,
    backgroundColor: Color? = null,
    borderColor: Color? = null,
    contentPadding: PaddingValues = PaddingValues(12.dp),
    content: @Composable BoxScope.() -> Unit
) {
    val neu = LocalNeuColors.current
    val bg = backgroundColor ?: neu.background
    val rim = borderColor ?: neu.insetShadow

    Box(
        modifier = modifier
            .clip(RoundedCornerShape(cornerRadius))
            .background(bg)
            .drawBehind {
                val cornerPx = cornerRadius.toPx()
                drawRoundRect(
                    brush = Brush.verticalGradient(
                        colors = listOf(
                            neu.darkShadow.copy(alpha = 0.35f),
                            Color.Transparent,
                            neu.lightShadow.copy(alpha = 0.55f)
                        )
                    ),
                    cornerRadius = CornerRadius(cornerPx, cornerPx)
                )
            }
            .border(
                width = 1.dp,
                color = rim.copy(alpha = 0.7f),
                shape = RoundedCornerShape(cornerRadius)
            )
            .padding(contentPadding),
        content = content
    )
}

@Composable
fun NeumorphicSurfaceButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    cornerRadius: Dp = 16.dp,
    containerColor: Color? = null,
    contentPadding: PaddingValues = PaddingValues(horizontal = 18.dp, vertical = 12.dp),
    content: @Composable () -> Unit
) {
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()
    val scale by animateFloatAsState(
        targetValue = if (isPressed && enabled) 0.97f else 1f,
        animationSpec = spring(),
        label = "neu_btn_scale"
    )
    val neu = LocalNeuColors.current
    val bg = containerColor ?: neu.elevated

    Box(
        modifier = modifier
            .scale(scale)
            .sizeIn(minWidth = 48.dp, minHeight = 48.dp)
            .softNeumorphic(
                cornerRadius = cornerRadius,
                shadowElevation = if (isPressed) 2.dp else 5.dp,
                surfaceColor = if (enabled) bg else bg.copy(alpha = 0.5f)
            )
            .clickable(
                interactionSource = interactionSource,
                indication = androidx.compose.material3.ripple(),
                enabled = enabled,
                role = Role.Button,
                onClick = onClick
            )
            .padding(contentPadding),
        contentAlignment = Alignment.Center
    ) {
        content()
    }
}

@Composable
fun CategoryBadge(
    category: QuestionCategory,
    modifier: Modifier = Modifier
) {
    val neu = LocalNeuColors.current
    val (bg, fg) = when (category) {
        QuestionCategory.TWK -> neu.twkSoft to neu.twkAccent
        QuestionCategory.TIU -> neu.tiuSoft to neu.tiuAccent
        QuestionCategory.TKP -> neu.tkpSoft to neu.tkpAccent
    }
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(10.dp),
        color = bg
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Text(
                text = category.code,
                style = MaterialTheme.typography.labelMedium,
                fontWeight = FontWeight.Bold,
                color = fg
            )
        }
    }
}
