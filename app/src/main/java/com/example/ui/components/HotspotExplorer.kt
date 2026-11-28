package com.example.ui.components

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectTransformGestures
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.ZoomIn
import androidx.compose.material.icons.rounded.ZoomOut
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.IntSize
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.R
import com.example.data.model.DiagramType
import com.example.data.model.HotspotPin
import com.example.ui.theme.*
import kotlin.math.roundToInt

@Composable
fun HotspotExplorer(
    hotspots: List<HotspotPin>,
    diagramType: DiagramType,
    customImageUrl: String,
    isArabic: Boolean,
    modifier: Modifier = Modifier
) {
    var selectedPin by remember(hotspots) { mutableStateOf<HotspotPin?>(hotspots.firstOrNull()) }
    var scale by remember { mutableFloatStateOf(1f) }
    var offset by remember { mutableStateOf(Offset.Zero) }
    var boxSize by remember { mutableStateOf(IntSize.Zero) }

    MedicalSolidCard(modifier = modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = if (isArabic) "مستكشف معالم CBCT والتشريح" else "Interactive CBCT / Anatomy Explorer",
                    style = MaterialTheme.typography.titleMedium,
                    color = TextPrimary
                )
                Text(
                    text = if (isArabic) "اضغط على أي علامة لمعاينة القياسات وهوامش الأمان" else "Tap any pin or pinch to inspect safety margins",
                    style = MaterialTheme.typography.bodySmall,
                    color = TextSecondary
                )
            }
            IconButton(
                onClick = {
                    if (scale > 1.1f) {
                        scale = 1f
                        offset = Offset.Zero
                    } else {
                        scale = 1.9f
                    }
                },
                modifier = Modifier
                    .size(48.dp)
                    .clip(CircleShape)
                    .background(CyanDarkBg)
                    .testTag("hotspot_zoom_toggle")
            ) {
                Icon(
                    imageVector = if (scale > 1.1f) Icons.Rounded.ZoomOut else Icons.Rounded.ZoomIn,
                    contentDescription = if (scale > 1.1f) "Reset zoom" else "Zoom in",
                    tint = CyanPrimary
                )
            }
        }

        Spacer(modifier = Modifier.height(10.dp))

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .aspectRatio(4f / 3f)
                .clip(RoundedCornerShape(12.dp))
                .background(SlateDeep)
                .border(1.dp, CardBorder, RoundedCornerShape(12.dp))
                .onSizeChanged { boxSize = it }
                .pointerInput(Unit) {
                    detectTransformGestures { _, pan, zoom, _ ->
                        val newScale = (scale * zoom).coerceIn(1f, 2.6f)
                        scale = newScale
                        if (newScale > 1.05f) {
                            val maxX = (boxSize.width * (newScale - 1f)) / 2f
                            val maxY = (boxSize.height * (newScale - 1f)) / 2f
                            offset = Offset(
                                x = (offset.x + pan.x).coerceIn(-maxX, maxX),
                                y = (offset.y + pan.y).coerceIn(-maxY, maxY)
                            )
                        } else {
                            offset = Offset.Zero
                        }
                    }
                }
        ) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .graphicsLayer(
                        scaleX = scale,
                        scaleY = scale,
                        translationX = offset.x,
                        translationY = offset.y
                    )
            ) {
                if (customImageUrl.isNotBlank()) {
                    AsyncImage(
                        model = customImageUrl,
                        contentDescription = "Clinical diagram",
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.fillMaxSize()
                    )
                } else {
                    Image(
                        painter = painterResource(id = R.drawable.img_cbct_atlas),
                        contentDescription = "CBCT anatomical diagram",
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.fillMaxSize()
                    )
                    ClinicalOverlaySketch(
                        diagramType = diagramType,
                        modifier = Modifier.fillMaxSize()
                    )
                }

                // Static High-Contrast Hotspot Pins (no continuous infinite pulsing)
                if (boxSize.width > 0 && boxSize.height > 0) {
                    val halfPinPx = with(LocalDensity.current) { 24.dp.roundToPx() }
                    hotspots.forEachIndexed { idx, pin ->
                        val pinColor = if (pin.isCriticalZone) CrimsonRedFlag else CyanPrimary
                        val isSelected = selectedPin?.id == pin.id
                        val pinScale by animateFloatAsState(
                            targetValue = if (isSelected) 1.22f else 1f,
                            animationSpec = tween(150),
                            label = "pinSelectScale"
                        )
                        val px = (pin.xPercent * boxSize.width).roundToInt() - halfPinPx
                        val py = (pin.yPercent * boxSize.height).roundToInt() - halfPinPx

                        Box(
                            modifier = Modifier
                                .offset { IntOffset(px, py) }
                                .size(48.dp)
                                .clickable { selectedPin = pin }
                                .testTag("hotspot_pin_$idx"),
                            contentAlignment = Alignment.Center
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(20.dp)
                                    .graphicsLayer(scaleX = pinScale, scaleY = pinScale)
                                    .clip(CircleShape)
                                    .background(pinColor)
                                    .border(2.dp, Color.White, CircleShape)
                            )
                        }
                    }
                }
            }

            if (scale > 1.05f) {
                MetricPill(
                    text = String.format("%.1fx", scale),
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(8.dp)
                )
            }
        }

        // Floating Info Card (solid slate, crisp border)
        selectedPin?.let { pin ->
            Spacer(modifier = Modifier.height(10.dp))
            val accent = if (pin.isCriticalZone) CrimsonRedFlag else CyanPrimary
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                color = SlateDeep,
                border = BorderStroke(1.dp, accent)
            ) {
                Column(modifier = Modifier.padding(12.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = pin.localizedLabel(isArabic),
                            style = MaterialTheme.typography.titleSmall,
                            color = TextPrimary,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.weight(1f)
                        )
                        MetricPill(text = pin.localizedMetric(isArabic), accentColor = accent)
                        IconButton(
                            onClick = { selectedPin = null },
                            modifier = Modifier.size(36.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Close,
                                contentDescription = "Close hotspot detail",
                                tint = TextMuted,
                                modifier = Modifier.size(18.dp)
                            )
                        }
                    }
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = pin.localizedNote(isArabic),
                        style = MaterialTheme.typography.bodyMedium,
                        color = TextSecondary
                    )
                }
            }
        }
    }
}

@Composable
private fun ClinicalOverlaySketch(
    diagramType: DiagramType,
    modifier: Modifier = Modifier
) {
    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height

        for (i in 1..9) {
            val y = h * (i / 10f)
            drawLine(
                color = CyanPrimary,
                start = Offset(10f, y),
                end = Offset(if (i % 2 == 0) 24f else 16f, y),
                strokeWidth = 2f
            )
        }

        val canalPath = Path().apply {
            moveTo(w * 0.18f, h * 0.68f)
            quadraticTo(w * 0.45f, h * 0.65f, w * 0.85f, h * 0.58f)
        }
        drawPath(
            path = canalPath,
            color = if (diagramType == DiagramType.SINUS_AND_IMMEDIATE) CyanDeep else AmberWarn,
            style = Stroke(width = 3.5f)
        )

        drawLine(
            color = EmeraldSafe,
            start = Offset(w * 0.50f, h * 0.22f),
            end = Offset(w * 0.50f, h * 0.62f),
            strokeWidth = 2f
        )
    }
}
