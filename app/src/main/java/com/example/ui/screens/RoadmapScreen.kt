package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.KeyboardArrowRight
import androidx.compose.material.icons.rounded.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.local.SupabaseSyncState
import com.example.data.model.Lesson
import com.example.data.model.RoadmapLevel
import com.example.ui.components.MedicalSolidCard
import com.example.ui.components.MetricPill
import com.example.ui.components.StaticProgressRing
import com.example.ui.theme.*
import com.example.ui.viewmodel.ImplantUiState

@Composable
fun RoadmapScreen(
    state: ImplantUiState,
    onOpenLesson: (String) -> Unit,
    onToggleFreeStudy: (Boolean) -> Unit,
    onRefreshSync: () -> Unit,
    modifier: Modifier = Modifier
) {
    val isAr = state.isArabic
    val completedCount = state.lessonProgress.values.count { it.isCompleted }
    val totalLessons = state.lessons.size.coerceAtLeast(1)
    val overallProgress = completedCount.toFloat() / totalLessons.toFloat()

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp),
        contentPadding = PaddingValues(top = 12.dp, bottom = 24.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(18.dp),
                color = CardSolidBg,
                border = BorderStroke(1.dp, CardCyanBorder)
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            MetricPill(
                                text = if (isAr) "منهج Misch المعتمد" else "MISCH-ALIGNED CURRICULUM",
                                accentColor = CyanPrimary
                            )
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                text = if (isAr) "خارطة زراعة الأسنان (6 مستويات)" else "6-Level Implant Roadmap",
                                style = MaterialTheme.typography.headlineSmall,
                                color = TextPrimary
                            )
                            Text(
                                text = if (isAr) {
                                    "أتممت $completedCount من $totalLessons دروس • ${state.totalMasteryPoints} XP"
                                } else {
                                    "$completedCount/$totalLessons lessons mastered • ${state.totalMasteryPoints} XP"
                                },
                                style = MaterialTheme.typography.bodySmall,
                                color = TextSecondary
                            )
                        }
                        Spacer(modifier = Modifier.width(10.dp))
                        StaticProgressRing(
                            progress = overallProgress,
                            size = 60.dp,
                            activeColor = CyanPrimary,
                            centerLabel = "${(overallProgress * 100).toInt()}%"
                        )
                    }

                    // Compact Blueprint Preview Strip
                    Image(
                        painter = painterResource(id = R.drawable.img_clinical_hero),
                        contentDescription = "Clinical dental implant blueprint",
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(86.dp)
                            .clip(RoundedCornerShape(12.dp))
                            .border(1.dp, CardBorder, RoundedCornerShape(12.dp))
                    )

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        val (syncLabel, syncColor) = when (val sync = state.syncState) {
                            is SupabaseSyncState.Syncing -> (if (isAr) "جاري المزامنة مع Supabase..." else "Syncing Supabase...") to CyanPrimary
                            is SupabaseSyncState.Synced -> (if (isAr) "متزامن مع السحابة (${sync.rowsLoaded} سجل)" else "Supabase Synced (${sync.rowsLoaded} rows)") to EmeraldSafe
                            is SupabaseSyncState.FallbackSeed -> {
                                val text = when {
                                    sync.missingKey -> if (isAr) "البيانات المحلية (مفتاح Supabase غير مضاف)" else "Local Seed Fallback (Set API Key)"
                                    sync.errorMessage != null -> if (isAr) "البيانات المحلية (وضع عدم الاتصال)" else "Local Seed Fallback (Offline)"
                                    else -> if (isAr) "البيانات المحلية (الجداول فارغة)" else "Local Seed Fallback (Empty Tables)"
                                }
                                text to AmberWarn
                            }
                            is SupabaseSyncState.Idle -> (if (isAr) "جاهز للمزامنة" else "Sync Ready") to TextSecondary
                        }
                        MetricPill(text = syncLabel, accentColor = syncColor)
                        IconButton(
                            onClick = onRefreshSync,
                            modifier = Modifier.size(40.dp).testTag("roadmap_sync_refresh")
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Sync,
                                contentDescription = "Refresh Supabase sync",
                                tint = CyanPrimary,
                                modifier = Modifier.size(20.dp)
                            )
                        }
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = if (isAr) "وضع المرجع الحر (فتح جميع المستويات)" else "Free Reference Mode (Unlock All)",
                            style = MaterialTheme.typography.labelLarge,
                            color = TextSecondary
                        )
                        Switch(
                            checked = state.freeStudyMode,
                            onCheckedChange = onToggleFreeStudy,
                            modifier = Modifier.testTag("free_study_switch"),
                            colors = SwitchDefaults.colors(
                                checkedThumbColor = SlateDeep,
                                checkedTrackColor = CyanPrimary,
                                uncheckedTrackColor = SlateElevated
                            )
                        )
                    }
                }
            }
        }

        itemsIndexed(state.levels, key = { _, lvl -> lvl.levelNumber }) { idx, level ->
            val levelLessons = state.lessons.filter { it.levelNumber == level.levelNumber }
            val unlocked = state.isLevelUnlocked(level.levelNumber)
            val progress = state.levelProgressFraction(level.levelNumber)
            val isLast = idx == state.levels.lastIndex

            SkillTreeLevelNode(
                level = level,
                lessons = levelLessons,
                unlocked = unlocked,
                progress = progress,
                isLast = isLast,
                isArabic = isAr,
                completedLessonIds = state.lessonProgress.filterValues { it.isCompleted }.keys,
                onOpenLesson = onOpenLesson
            )
        }
    }
}

@Composable
private fun SkillTreeLevelNode(
    level: RoadmapLevel,
    lessons: List<Lesson>,
    unlocked: Boolean,
    progress: Float,
    isLast: Boolean,
    isArabic: Boolean,
    completedLessonIds: Set<String>,
    onOpenLesson: (String) -> Unit
) {
    val nodeAccent = when {
        progress >= 1f -> EmeraldSafe
        unlocked -> CyanPrimary
        else -> TextMuted
    }

    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.width(56.dp)
        ) {
            Box(contentAlignment = Alignment.Center) {
                StaticProgressRing(
                    progress = if (unlocked) progress else 0f,
                    size = 52.dp,
                    strokeWidth = 4.dp,
                    activeColor = nodeAccent,
                    centerLabel = "L${level.levelNumber}"
                )
                if (!unlocked) {
                    Box(
                        modifier = Modifier
                            .align(Alignment.BottomEnd)
                            .size(20.dp)
                            .clip(CircleShape)
                            .background(SlateSurface)
                            .border(1.dp, TextMuted, CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Lock,
                            contentDescription = "Locked level",
                            tint = TextMuted,
                            modifier = Modifier.size(12.dp)
                        )
                    }
                }
            }
            if (!isLast) {
                Box(
                    modifier = Modifier
                        .width(2.5.dp)
                        .height(106.dp)
                        .background(if (unlocked) nodeAccent else CardBorder)
                )
            }
        }

        MedicalSolidCard(
            modifier = Modifier.weight(1f),
            borderColor = if (unlocked) CardBorder else SlateSurface
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = if (isArabic) "المستوى ${level.levelNumber}" else "LEVEL ${level.levelNumber}",
                    style = MaterialTheme.typography.labelMedium,
                    color = nodeAccent
                )
                val badgeText = when {
                    progress >= 1f -> if (isArabic) "مكتمل" else "MASTERED"
                    unlocked -> if (isArabic) "مفتوح" else "UNLOCKED"
                    else -> if (isArabic) "مقفل • أكمل L${level.levelNumber - 1}" else "LOCKED • L${level.levelNumber - 1}"
                }
                MetricPill(text = badgeText, accentColor = nodeAccent)
            }
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = level.title(isArabic),
                style = MaterialTheme.typography.titleMedium,
                color = TextPrimary,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = level.subtitle(isArabic),
                style = MaterialTheme.typography.bodySmall,
                color = TextSecondary
            )

            Spacer(modifier = Modifier.height(10.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                level.keyTopics(isArabic).take(3).forEach { topic ->
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(8.dp))
                            .background(SlateDeep)
                            .border(1.dp, CardBorder, RoundedCornerShape(8.dp))
                            .padding(horizontal = 8.dp, vertical = 4.dp)
                    ) {
                        Text(
                            text = topic,
                            style = MaterialTheme.typography.labelSmall,
                            color = TextSecondary,
                            maxLines = 1
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            lessons.forEach { lesson ->
                val isDone = completedLessonIds.contains(lesson.id)
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 3.dp)
                        .defaultMinSize(minHeight = 52.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .clickable(enabled = unlocked) { onOpenLesson(lesson.id) }
                        .testTag("lesson_card_${lesson.id}"),
                    shape = RoundedCornerShape(12.dp),
                    color = SlateDeep,
                    border = BorderStroke(
                        1.dp,
                        when {
                            isDone -> EmeraldSafe
                            unlocked -> CardCyanBorder
                            else -> CardBorder
                        }
                    )
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Icon(
                            imageVector = when {
                                !unlocked -> Icons.Rounded.Lock
                                isDone -> Icons.Rounded.CheckCircle
                                else -> Icons.Rounded.PlayCircle
                            },
                            contentDescription = if (isDone) "Completed" else "Open lesson",
                            tint = when {
                                !unlocked -> TextMuted
                                isDone -> EmeraldSafe
                                else -> CyanPrimary
                            },
                            modifier = Modifier.size(22.dp)
                        )
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = lesson.localizedTitle(isArabic),
                                style = MaterialTheme.typography.titleSmall,
                                color = if (unlocked) TextPrimary else TextMuted,
                                fontWeight = FontWeight.SemiBold
                            )
                            Text(
                                text = if (isArabic) {
                                    "${lesson.estimatedMinutes} د • ${lesson.hotspots.size} معالم • ${lesson.quizQuestions.size} أسئلة"
                                } else {
                                    "${lesson.estimatedMinutes} min • ${lesson.hotspots.size} hotspots • ${lesson.quizQuestions.size} quiz"
                                },
                                style = MaterialTheme.typography.labelSmall,
                                color = TextSecondary
                            )
                        }
                        if (lesson.isCustom) {
                            MetricPill(text = "CMS", accentColor = AmberWarn)
                        }
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.KeyboardArrowRight,
                            contentDescription = "Enter lesson",
                            tint = if (unlocked) CyanPrimary else TextMuted
                        )
                    }
                }
            }
        }
    }
}
