package com.example.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.gestures.detectHorizontalDragGestures
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.CompareArrows
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.clipRect
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import com.example.data.model.BeforeAfterSpec
import com.example.ui.theme.*
import kotlin.math.roundToInt

@Composable
fun BeforeAfterSlider(
    spec: BeforeAfterSpec,
    isArabic: Boolean,
    modifier: Modifier = Modifier
) {
    var splitFraction by remember(spec) { mutableFloatStateOf(0.5f) }
    var containerWidthPx by remember { mutableIntStateOf(1) }
    val density = LocalDensity.current
    val isRtl = LocalLayoutDirection.current == LayoutDirection.Rtl

    MedicalSolidCard(modifier = modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = if (isArabic) "مقارنة قبل وبعد الإجراء" else "Before / After Comparison",
                style = MaterialTheme.typography.titleMedium,
                color = TextPrimary
            )
            MetricPill(
                text = if (isArabic) "اسحب للمقارنة" else "DRAG SLIDER",
                accentColor = CyanPrimary
            )
        }
        Spacer(modifier = Modifier.height(6.dp))
        Text(
            text = spec.localizedCaption(isArabic),
            style = MaterialTheme.typography.bodySmall,
            color = TextSecondary
        )
        Spacer(modifier = Modifier.height(10.dp))

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .aspectRatio(16f / 10f)
                .clip(RoundedCornerShape(12.dp))
                .background(SlateDeep)
                .border(1.dp, CardBorder, RoundedCornerShape(12.dp))
                .onSizeChanged { containerWidthPx = it.width.coerceAtLeast(1) }
                .pointerInput(isRtl) {
                    detectHorizontalDragGestures { change, dragAmount ->
                        change.consume()
                        val signedDelta = if (isRtl) -dragAmount else dragAmount
                        val delta = signedDelta / containerWidthPx.toFloat()
                        splitFraction = (splitFraction + delta).coerceIn(0.08f, 0.92f)
                    }
                }
                .testTag("before_after_slider")
        ) {
            Canvas(modifier = Modifier.fillMaxSize()) {
                drawClinicalComparisonScene(isAfter = true, caseVariant = spec.caseVariant)
            }

            Canvas(modifier = Modifier.fillMaxSize()) {
                val rightEdge = if (isRtl) size.width else size.width * splitFraction
                val leftEdge = if (isRtl) size.width * (1f - splitFraction) else 0f
                clipRect(left = leftEdge, right = rightEdge) {
                    drawClinicalComparisonScene(isAfter = false, caseVariant = spec.caseVariant)
                }
            }

            Box(
                modifier = Modifier
                    .align(Alignment.TopStart)
                    .padding(10.dp)
                    .clip(RoundedCornerShape(8.dp))
                    .background(SlateDeep)
                    .border(1.dp, CardBorder, RoundedCornerShape(8.dp))
                    .padding(horizontal = 8.dp, vertical = 4.dp)
            ) {
                Text(
                    text = if (isArabic) "قبل: ${spec.localizedBefore(true)}" else "PRE: ${spec.localizedBefore(false)}",
                    style = MaterialTheme.typography.labelSmall,
                    color = AmberWarn
                )
            }
            Box(
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .padding(10.dp)
                    .clip(RoundedCornerShape(8.dp))
                    .background(SlateDeep)
                    .border(1.dp, CardBorder, RoundedCornerShape(8.dp))
                    .padding(horizontal = 8.dp, vertical = 4.dp)
            ) {
                Text(
                    text = if (isArabic) "بعد: ${spec.localizedAfter(true)}" else "POST: ${spec.localizedAfter(false)}",
                    style = MaterialTheme.typography.labelSmall,
                    color = EmeraldSafe
                )
            }

            val dividerX = (containerWidthPx * splitFraction).roundToInt()
            Box(
                modifier = Modifier
                    .offset { IntOffset(dividerX - with(density) { 1.dp.roundToPx() }, 0) }
                    .fillMaxHeight()
                    .width(2.dp)
                    .background(CyanPrimary)
            )
            Box(
                modifier = Modifier
                    .align(Alignment.CenterStart)
                    .offset { IntOffset(dividerX - with(density) { 18.dp.roundToPx() }, 0) }
                    .size(36.dp)
                    .clip(CircleShape)
                    .background(CyanPrimary)
                    .border(2.dp, SlateDeep, CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Rounded.CompareArrows,
                    contentDescription = "Drag comparison slider",
                    tint = SlateDeep,
                    modifier = Modifier.size(20.dp)
                )
            }
        }
    }
}

private fun androidx.compose.ui.graphics.drawscope.DrawScope.drawClinicalComparisonScene(
    isAfter: Boolean,
    caseVariant: String
) {
    val w = size.width
    val h = size.height

    drawRect(color = if (isAfter) Color(0xFF0C1E33) else Color(0xFF1A182B))

    val boneTop = if (isAfter) h * 0.42f else h * 0.48f
    val boneBottom = h * 0.88f
    val boneLeft = w * 0.10f
    val boneRight = w * 0.90f

    drawRoundRect(
        color = if (isAfter) Color(0xFF1E3A5F) else Color(0xFF2D253E),
        topLeft = Offset(boneLeft, boneTop),
        size = Size(boneRight - boneLeft, boneBottom - boneTop),
        cornerRadius = CornerRadius(22f, 22f)
    )

    if (caseVariant == "SINUS_LIFT") {
        val sinusY = if (isAfter) h * 0.25f else h * 0.40f
        val path = Path().apply {
            moveTo(w * 0.20f, h * 0.20f)
            quadraticTo(w * 0.50f, sinusY, w * 0.80f, h * 0.20f)
        }
        drawPath(path, color = AmberWarn, style = Stroke(width = 3.5f))
        if (isAfter) {
            for (gx in -3..3) {
                drawCircle(
                    color = EmeraldSafe,
                    radius = 4.5f,
                    center = Offset(w * 0.5f + gx * 16f, h * 0.34f + (kotlin.math.abs(gx) % 2) * 8f)
                )
            }
        }
    } else {
        drawLine(
            color = AmberWarn,
            start = Offset(boneLeft + 16f, boneBottom - h * 0.11f),
            end = Offset(boneRight - 16f, boneBottom - h * 0.13f),
            strokeWidth = 8f
        )
    }

    drawRoundRect(
        color = Color(0xFF472535),
        topLeft = Offset(boneLeft, boneTop - h * 0.08f),
        size = Size(boneRight - boneLeft, h * 0.09f),
        cornerRadius = CornerRadius(16f, 16f)
    )

    val cx = w * 0.50f
    if (isAfter) {
        val fixW = w * 0.085f
        val fixH = h * 0.30f
        drawRoundRect(
            color = Color(0xFF94A3B8),
            topLeft = Offset(cx - fixW / 2f, boneTop + 4f),
            size = Size(fixW, fixH),
            cornerRadius = CornerRadius(10f, 10f)
        )
        for (i in 1..5) {
            val ty = boneTop + 10f + i * (fixH / 6.5f)
            drawLine(
                color = SlateDeep,
                start = Offset(cx - fixW / 2f, ty),
                end = Offset(cx + fixW / 2f, ty + 3f),
                strokeWidth = 2.5f
            )
        }
        val crownPath = Path().apply {
            moveTo(cx - fixW * 0.7f, boneTop - 4f)
            lineTo(cx - fixW * 1.1f, boneTop - h * 0.22f)
            quadraticTo(cx, boneTop - h * 0.27f, cx + fixW * 1.1f, boneTop - h * 0.22f)
            lineTo(cx + fixW * 0.7f, boneTop - 4f)
            close()
        }
        drawPath(crownPath, color = Color(0xFFE2E8F0))
        drawPath(crownPath, color = EmeraldSafe, style = Stroke(width = 2.5f))
    } else {
        drawLine(
            color = CrimsonRedFlag,
            start = Offset(cx - w * 0.08f, boneTop - h * 0.05f),
            end = Offset(cx + w * 0.08f, boneTop + h * 0.05f),
            strokeWidth = 3f
        )
        drawLine(
            color = CrimsonRedFlag,
            start = Offset(cx + w * 0.08f, boneTop - h * 0.05f),
            end = Offset(cx - w * 0.08f, boneTop + h * 0.05f),
            strokeWidth = 3f
        )
    }
}
