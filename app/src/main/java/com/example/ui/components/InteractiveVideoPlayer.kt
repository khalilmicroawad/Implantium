package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.OpenInNew
import androidx.compose.material.icons.rounded.Pause
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Replay
import androidx.compose.material3.*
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
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.model.ChapterTimestamp
import com.example.data.model.DiagramType
import com.example.ui.theme.*
import kotlinx.coroutines.delay

@Composable
fun InteractiveVideoPlayer(
    chapters: List<ChapterTimestamp>,
    diagramType: DiagramType,
    videoUrl: String,
    isArabic: Boolean,
    modifier: Modifier = Modifier
) {
    val totalDurationSec = remember(chapters) {
        ((chapters.lastOrNull()?.seconds ?: 120) + 45).coerceAtLeast(120)
    }
    var hasLoadedPlayer by remember(chapters) { mutableStateOf(false) }
    var currentSeconds by remember(chapters) { mutableIntStateOf(0) }
    var isPlaying by remember { mutableStateOf(false) }
    val uriHandler = LocalUriHandler.current

    val activeChapterIndex = remember(currentSeconds, chapters) {
        val idx = chapters.indexOfLast { currentSeconds >= it.seconds }
        if (idx >= 0) idx else 0
    }
    val activeChapter = chapters.getOrNull(activeChapterIndex)

    // Only runs when explicitly loaded and playing
    LaunchedEffect(hasLoadedPlayer, isPlaying, totalDurationSec) {
        if (hasLoadedPlayer && isPlaying) {
            while (isPlaying) {
                delay(1000L)
                currentSeconds = if (currentSeconds + 1 >= totalDurationSec) 0 else currentSeconds + 1
            }
        }
    }

    MedicalSolidCard(
        modifier = modifier.fillMaxWidth(),
        borderColor = CardCyanBorder
    ) {
        // 16:9 Stage (Lazy-loaded thumbnail until user taps Play)
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .aspectRatio(16f / 9f)
                .clip(RoundedCornerShape(12.dp))
                .background(SlateDeep)
                .border(1.dp, CardBorder, RoundedCornerShape(12.dp))
        ) {
            if (!hasLoadedPlayer) {
                // Lightweight Play Thumbnail (zero active animation/video overhead until tapped)
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .clickable {
                            hasLoadedPlayer = true
                            isPlaying = true
                        }
                        .padding(16.dp)
                        .testTag("player_play_thumbnail"),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Box(
                        modifier = Modifier
                            .size(58.dp)
                            .clip(CircleShape)
                            .background(CyanDarkBg)
                            .border(1.5.dp, CyanPrimary, CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.PlayArrow,
                            contentDescription = "Play surgical simulation",
                            tint = CyanPrimary,
                            modifier = Modifier.size(32.dp)
                        )
                    }
                    Spacer(modifier = Modifier.height(10.dp))
                    Text(
                        text = if (isArabic) "اضغط لتشغيل المحاكاة الجراحية التفاعلية" else "Tap to Load Surgical Simulation",
                        style = MaterialTheme.typography.titleSmall,
                        color = TextPrimary,
                        fontWeight = FontWeight.SemiBold
                    )
                    Text(
                        text = if (isArabic) "${chapters.size} فصول سريرية • ${formatSeconds(totalDurationSec)}" else "${chapters.size} Clinical Chapters • ${formatSeconds(totalDurationSec)}",
                        style = ClinicalMonoStyle,
                        color = TextSecondary
                    )
                }
            } else {
                SurgicalStageDiagram(
                    stageIndex = activeChapterIndex,
                    diagramType = diagramType,
                    modifier = Modifier.fillMaxSize()
                )

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(10.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    MetricPill(
                        text = if (isArabic) "المرحلة ${activeChapterIndex + 1}/${chapters.size.coerceAtLeast(1)}" else "STAGE ${activeChapterIndex + 1}/${chapters.size.coerceAtLeast(1)}",
                        accentColor = CyanPrimary
                    )
                    if (videoUrl.isNotBlank()) {
                        AssistChip(
                            onClick = { runCatching { uriHandler.openUri(videoUrl) } },
                            label = {
                                Text(
                                    text = if (isArabic) "فتح الفيديو" else "Open Video",
                                    style = MaterialTheme.typography.labelSmall
                                )
                            },
                            leadingIcon = {
                                Icon(
                                    imageVector = Icons.AutoMirrored.Rounded.OpenInNew,
                                    contentDescription = "Open external video",
                                    modifier = Modifier.size(14.dp)
                                )
                            },
                            colors = AssistChipDefaults.assistChipColors(
                                containerColor = SlateSurface,
                                labelColor = CyanPrimary,
                                leadingIconContentColor = CyanPrimary
                            )
                        )
                    }
                }

                if (activeChapter != null) {
                    Box(
                        modifier = Modifier
                            .align(Alignment.BottomStart)
                            .fillMaxWidth()
                            .background(SlateDeep)
                            .padding(horizontal = 12.dp, vertical = 8.dp)
                    ) {
                        Column {
                            Text(
                                text = activeChapter.localizedTitle(isArabic),
                                style = MaterialTheme.typography.titleSmall,
                                color = TextPrimary,
                                fontWeight = FontWeight.SemiBold
                            )
                            Text(
                                text = activeChapter.localizedDescription(isArabic),
                                style = MaterialTheme.typography.bodySmall,
                                color = TextSecondary,
                                maxLines = 1
                            )
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(10.dp))

        // Controls + Scrubber
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            IconButton(
                onClick = {
                    if (!hasLoadedPlayer) {
                        hasLoadedPlayer = true
                        isPlaying = true
                    } else {
                        isPlaying = !isPlaying
                    }
                },
                modifier = Modifier
                    .size(48.dp)
                    .clip(CircleShape)
                    .background(CyanDarkBg)
                    .testTag("player_play_pause")
            ) {
                Icon(
                    imageVector = if (hasLoadedPlayer && isPlaying) Icons.Rounded.Pause else Icons.Rounded.PlayArrow,
                    contentDescription = if (isPlaying) "Pause" else "Play",
                    tint = CyanPrimary
                )
            }

            Slider(
                value = currentSeconds.toFloat(),
                onValueChange = {
                    hasLoadedPlayer = true
                    currentSeconds = it.toInt()
                },
                valueRange = 0f..totalDurationSec.toFloat(),
                modifier = Modifier.weight(1f),
                colors = SliderDefaults.colors(
                    thumbColor = CyanPrimary,
                    activeTrackColor = CyanPrimary,
                    inactiveTrackColor = SlateElevated
                )
            )

            Text(
                text = "${formatSeconds(currentSeconds)}/${formatSeconds(totalDurationSec)}",
                style = ClinicalMonoStyle,
                color = TextSecondary
            )

            IconButton(
                onClick = {
                    hasLoadedPlayer = true
                    currentSeconds = 0
                    isPlaying = true
                },
                modifier = Modifier.size(48.dp)
            ) {
                Icon(
                    imageVector = Icons.Rounded.Replay,
                    contentDescription = "Replay",
                    tint = TextSecondary
                )
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        // Clickable Chapter Pills
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            chapters.forEachIndexed { index, chapter ->
                val isSelected = hasLoadedPlayer && index == activeChapterIndex
                Surface(
                    modifier = Modifier
                        .defaultMinSize(minHeight = 40.dp)
                        .clip(RoundedCornerShape(50))
                        .clickable {
                            hasLoadedPlayer = true
                            currentSeconds = chapter.seconds
                            isPlaying = true
                        }
                        .testTag("chapter_pill_$index"),
                    shape = RoundedCornerShape(50),
                    color = if (isSelected) CyanDarkBg else SlateDeep,
                    border = BorderStroke(1.dp, if (isSelected) CyanPrimary else CardBorder)
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = chapter.timeLabel,
                            style = ClinicalMonoStyle,
                            color = if (isSelected) CyanPrimary else TextMuted
                        )
                        Text(
                            text = chapter.localizedTitle(isArabic),
                            style = MaterialTheme.typography.labelLarge,
                            color = if (isSelected) TextPrimary else TextSecondary
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun SurgicalStageDiagram(
    stageIndex: Int,
    diagramType: DiagramType,
    modifier: Modifier = Modifier
) {
    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height

        // Diagnostic grid
        val stepX = w / 16f
        val stepY = h / 9f
        for (i in 1..15) {
            drawLine(
                color = Color(0xFF17253B),
                start = Offset(i * stepX, 0f),
                end = Offset(i * stepX, h),
                strokeWidth = 1f
            )
        }
        for (j in 1..8) {
            drawLine(
                color = Color(0xFF17253B),
                start = Offset(0f, j * stepY),
                end = Offset(w, j * stepY),
                strokeWidth = 1f
            )
        }

        val boneTop = h * 0.36f
        val boneBottom = h * 0.84f
        val boneLeft = w * 0.14f
        val boneRight = w * 0.86f

        // Gingiva
        drawRoundRect(
            color = Color(0xFF472535),
            topLeft = Offset(boneLeft, boneTop - h * 0.07f),
            size = Size(boneRight - boneLeft, h * 0.08f),
            cornerRadius = CornerRadius(20f, 20f)
        )

        // Bone block
        drawRoundRect(
            color = Color(0xFF19304D),
            topLeft = Offset(boneLeft, boneTop),
            size = Size(boneRight - boneLeft, boneBottom - boneTop),
            cornerRadius = CornerRadius(24f, 24f)
        )
        drawRoundRect(
            color = CyanDeep,
            topLeft = Offset(boneLeft, boneTop),
            size = Size(boneRight - boneLeft, boneBottom - boneTop),
            cornerRadius = CornerRadius(24f, 24f),
            style = Stroke(width = 2.5f)
        )

        if (diagramType == DiagramType.SINUS_AND_IMMEDIATE) {
            val sinusPath = Path().apply {
                moveTo(w * 0.25f, boneTop + h * 0.05f)
                quadraticTo(w * 0.5f, boneTop + h * 0.20f - (if (stageIndex >= 2) h * 0.07f else 0f), w * 0.75f, boneTop + h * 0.05f)
            }
            drawPath(path = sinusPath, color = AmberWarn, style = Stroke(width = 3.5f))
        } else {
            val canalY = boneBottom - h * 0.10f
            drawLine(
                color = AmberWarn,
                start = Offset(boneLeft + 18f, canalY),
                end = Offset(boneRight - 18f, canalY - 8f),
                strokeWidth = 9f
            )
            drawLine(
                color = EmeraldSafe,
                start = Offset(w * 0.36f, canalY - h * 0.09f),
                end = Offset(w * 0.64f, canalY - h * 0.09f),
                strokeWidth = 2f
            )
        }

        val centerX = w * 0.50f
        if (stageIndex >= 1) {
            val channelWidth = if (stageIndex == 1) w * 0.03f else w * 0.06f
            val depth = if (stageIndex == 1) h * 0.27f else h * 0.30f
            drawRoundRect(
                color = SlateDeep,
                topLeft = Offset(centerX - channelWidth / 2f, boneTop - 4f),
                size = Size(channelWidth, depth),
                cornerRadius = CornerRadius(8f, 8f)
            )
        }

        if (stageIndex <= 1) {
            val drillWidth = if (stageIndex == 0) 6f else 12f
            val drillTop = if (stageIndex == 0) h * 0.14f else h * 0.22f
            drawRect(
                color = Color(0xFFE2E8F0),
                topLeft = Offset(centerX - drillWidth / 2f, drillTop),
                size = Size(drillWidth, h * 0.28f)
            )
            // Saline irrigation droplets
            drawCircle(color = CyanPrimary, radius = 3.5f, center = Offset(centerX - 18f, boneTop - 4f))
            drawCircle(color = CyanPrimary, radius = 3.5f, center = Offset(centerX + 18f, boneTop - 4f))
        } else {
            val fixW = w * 0.065f
            val fixH = h * 0.29f
            val fixTop = boneTop + 4f
            drawRoundRect(
                color = Color(0xFF94A3B8),
                topLeft = Offset(centerX - fixW / 2f, fixTop),
                size = Size(fixW, fixH),
                cornerRadius = CornerRadius(10f, 10f)
            )
            for (t in 1..6) {
                val ty = fixTop + t * (fixH / 7.5f)
                drawLine(
                    color = SlateDeep,
                    start = Offset(centerX - fixW / 2f - 2f, ty),
                    end = Offset(centerX + fixW / 2f + 2f, ty + 3f),
                    strokeWidth = 2.5f
                )
            }
            if (stageIndex >= 3) {
                val crownPath = Path().apply {
                    moveTo(centerX - fixW * 0.65f, boneTop - 4f)
                    lineTo(centerX - fixW * 0.9f, boneTop - h * 0.17f)
                    quadraticTo(centerX, boneTop - h * 0.22f, centerX + fixW * 0.9f, boneTop - h * 0.17f)
                    lineTo(centerX + fixW * 0.65f, boneTop - 4f)
                    close()
                }
                drawPath(path = crownPath, color = Color(0xFFE2E8F0))
                drawPath(path = crownPath, color = EmeraldSafe, style = Stroke(width = 2.5f))
            }
        }
    }
}

private fun formatSeconds(sec: Int): String {
    val m = sec / 60
    val s = sec % 60
    return "%02d:%02d".format(m, s)
}
