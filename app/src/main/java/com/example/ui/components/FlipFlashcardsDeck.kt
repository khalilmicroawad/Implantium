package com.example.ui.components

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Flip
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.model.InstrumentFlashcard
import com.example.ui.theme.*

@Composable
fun FlipFlashcardsDeck(
    cards: List<InstrumentFlashcard>,
    isArabic: Boolean,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = if (isArabic) "بطاقات المثاقب والأدوات الجراحية (3D)" else "3D Instrument & Drill Flashcards",
                    style = MaterialTheme.typography.titleMedium,
                    color = TextPrimary
                )
                Text(
                    text = if (isArabic) "اسحب أفقياً • اضغط على البطاقة لقلبها وعرض العزم والسرعة" else "Swipe horizontally • Tap any card to flip 3D",
                    style = MaterialTheme.typography.bodySmall,
                    color = TextSecondary
                )
            }
            MetricPill(
                text = if (isArabic) "${cards.size} بطاقات" else "${cards.size} CARDS",
                accentColor = CyanPrimary
            )
        }
        Spacer(modifier = Modifier.height(10.dp))

        LazyRow(
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            contentPadding = PaddingValues(end = 8.dp)
        ) {
            itemsIndexed(cards, key = { _, item -> item.id }) { idx, card ->
                FlipFlashcardItem(
                    card = card,
                    isArabic = isArabic,
                    modifier = Modifier.testTag("flashcard_$idx")
                )
            }
        }
    }
}

@Composable
private fun FlipFlashcardItem(
    card: InstrumentFlashcard,
    isArabic: Boolean,
    modifier: Modifier = Modifier
) {
    var flipped by remember { mutableStateOf(false) }
    val rotation by animateFloatAsState(
        targetValue = if (flipped) 180f else 0f,
        animationSpec = tween(durationMillis = 200),
        label = "cardFlip"
    )
    val density = LocalDensity.current.density
    val bandColor = Color(card.colorBandHex)

    Surface(
        modifier = modifier
            .width(272.dp)
            .height(236.dp)
            .graphicsLayer {
                rotationY = rotation
                cameraDistance = 14f * density
            }
            .clip(RoundedCornerShape(16.dp))
            .clickable { flipped = !flipped },
        shape = RoundedCornerShape(16.dp),
        color = CardSolidBg,
        border = BorderStroke(1.dp, if (flipped) CyanPrimary else CardBorder)
    ) {
        if (rotation <= 90f) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp),
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    MetricPill(text = card.diameterLabel, accentColor = bandColor)
                    Icon(
                        imageVector = Icons.Rounded.Flip,
                        contentDescription = "Flip card",
                        tint = TextMuted,
                        modifier = Modifier.size(18.dp)
                    )
                }

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(80.dp)
                        .clip(RoundedCornerShape(10.dp))
                        .background(SlateDeep),
                    contentAlignment = Alignment.Center
                ) {
                    Canvas(modifier = Modifier.fillMaxSize().padding(14.dp)) {
                        val w = size.width
                        val h = size.height
                        val cy = h / 2f
                        drawRoundRect(
                            color = Color(0xFF94A3B8),
                            topLeft = Offset(w * 0.08f, cy - 6f),
                            size = Size(w * 0.35f, 12f),
                            cornerRadius = CornerRadius(4f, 4f)
                        )
                        drawRect(
                            color = bandColor,
                            topLeft = Offset(w * 0.32f, cy - 8f),
                            size = Size(w * 0.07f, 16f)
                        )
                        drawRoundRect(
                            color = Color(0xFFE2E8F0),
                            topLeft = Offset(w * 0.43f, cy - 5f),
                            size = Size(w * 0.46f, 10f),
                            cornerRadius = CornerRadius(4f, 4f)
                        )
                        for (m in 1..4) {
                            val mx = w * (0.48f + m * 0.09f)
                            drawLine(
                                color = SlateDeep,
                                start = Offset(mx, cy - 5f),
                                end = Offset(mx, cy + 5f),
                                strokeWidth = 3f
                            )
                        }
                    }
                }

                Column {
                    Text(
                        text = card.category(isArabic),
                        style = MaterialTheme.typography.labelSmall,
                        color = bandColor
                    )
                    Text(
                        text = card.name(isArabic),
                        style = MaterialTheme.typography.titleMedium,
                        color = TextPrimary,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = if (isArabic) "اضغط لعرض RPM والعزم والتبريد" else "Tap to reveal RPM, torque & irrigation",
                        style = MaterialTheme.typography.bodySmall,
                        color = TextMuted
                    )
                }
            }
        } else {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .graphicsLayer { rotationY = 180f }
                    .padding(16.dp),
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = card.name(isArabic),
                        style = MaterialTheme.typography.titleSmall,
                        color = CyanPrimary,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.weight(1f)
                    )
                    MetricPill(text = card.rpmRule, accentColor = EmeraldSafe)
                }

                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text(
                        text = if (isArabic) "العزم: ${card.torqueRule(true)}" else "TORQUE: ${card.torqueRule(false)}",
                        style = MaterialTheme.typography.bodySmall,
                        color = AmberWarn,
                        fontWeight = FontWeight.SemiBold
                    )
                    Text(
                        text = if (isArabic) "التبريد: ${card.irrigationRule(true)}" else "IRRIGATION: ${card.irrigationRule(false)}",
                        style = MaterialTheme.typography.bodySmall,
                        color = CyanPrimary
                    )
                }

                Text(
                    text = card.clinicalUsage(isArabic),
                    style = MaterialTheme.typography.bodySmall,
                    color = TextPrimary,
                    maxLines = 4
                )

                Text(
                    text = if (isArabic) "اضغط للعودة" else "Tap to flip back",
                    style = MaterialTheme.typography.labelSmall,
                    color = TextMuted
                )
            }
        }
    }
}
