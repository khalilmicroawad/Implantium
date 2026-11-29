package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.model.InstrumentFlashcard
import com.example.data.model.Lesson
import com.example.data.seed.ClinicalSeedData
import com.example.ui.components.*
import com.example.ui.theme.*

@Composable
fun LessonViewerScreen(
    lesson: Lesson,
    allFlashcards: List<InstrumentFlashcard>,
    isArabic: Boolean,
    isCompleted: Boolean,
    onBack: () -> Unit,
    onOpenPocketProtocol: (Lesson) -> Unit,
    onSubmitQuiz: (Lesson, Int) -> Unit,
    modifier: Modifier = Modifier
) {
    BackHandler { onBack() }

    val selectedAnswers = remember(lesson.id) { mutableStateMapOf<String, Int>() }
    var quizSubmitted by remember(lesson.id) { mutableStateOf(false) }

    val flashcards = remember(lesson.id, lesson.instrumentCardIds, allFlashcards) {
        val source = allFlashcards.ifEmpty { ClinicalSeedData.instrumentFlashcards }
        val matched = source.filter { it.lessonId == lesson.id || it.id in lesson.instrumentCardIds }
        matched.ifEmpty { source }
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(SlateDeep)
    ) {
        Surface(
            color = SlateMid,
            border = BorderStroke(1.dp, CardBorder)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 8.dp, vertical = 6.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                IconButton(
                    onClick = onBack,
                    modifier = Modifier
                        .size(48.dp)
                        .testTag("lesson_back_button")
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                        contentDescription = "Back to roadmap",
                        tint = TextPrimary
                    )
                }
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = if (isArabic) "المستوى ${lesson.levelNumber} • ${lesson.estimatedMinutes} دقيقة" else "LEVEL ${lesson.levelNumber} • ${lesson.estimatedMinutes} MIN",
                        style = MaterialTheme.typography.labelSmall,
                        color = CyanPrimary
                    )
                    Text(
                        text = lesson.localizedTitle(isArabic),
                        style = MaterialTheme.typography.titleMedium,
                        color = TextPrimary,
                        maxLines = 1
                    )
                }
                FilledTonalButton(
                    onClick = { onOpenPocketProtocol(lesson) },
                    modifier = Modifier
                        .defaultMinSize(minHeight = 40.dp)
                        .testTag("open_pocket_protocol"),
                    colors = ButtonDefaults.filledTonalButtonColors(
                        containerColor = CyanDarkBg,
                        contentColor = CyanPrimary
                    )
                ) {
                    Icon(
                        imageVector = Icons.Rounded.MedicalInformation,
                        contentDescription = "Pocket protocol",
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = if (isArabic) "البروتوكول" else "Protocol",
                        style = MaterialTheme.typography.labelLarge
                    )
                }
            }
        }

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 16.dp),
            contentPadding = PaddingValues(top = 14.dp, bottom = 32.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                MedicalSolidCard {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        MetricPill(
                            text = if (isArabic) "ملخص سريري (CLINICAL BRIEFING)" else "CLINICAL BRIEFING",
                            accentColor = CyanPrimary
                        )
                        if (isCompleted) {
                            MetricPill(
                                text = if (isArabic) "مكتمل" else "COMPLETED",
                                accentColor = EmeraldSafe
                            )
                        }
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = lesson.localizedSummary(isArabic),
                        style = MaterialTheme.typography.bodyLarge,
                        color = TextPrimary
                    )
                }
            }

            item {
                InteractiveVideoPlayer(
                    chapters = lesson.chapters,
                    diagramType = lesson.diagramType,
                    videoUrl = lesson.videoUrl,
                    isArabic = isArabic
                )
            }

            if (lesson.hotspots.isNotEmpty()) {
                item {
                    HotspotExplorer(
                        hotspots = lesson.hotspots,
                        diagramType = lesson.diagramType,
                        customImageUrl = lesson.customImageUrl,
                        isArabic = isArabic
                    )
                }
            }

            item {
                BeforeAfterSlider(
                    spec = lesson.beforeAfter,
                    isArabic = isArabic
                )
            }

            item {
                FlipFlashcardsDeck(
                    cards = flashcards,
                    isArabic = isArabic
                )
            }

            item {
                MedicalSolidCard {
                    Text(
                        text = if (isArabic) "لآلئ سريرية (Clinical Pearls)" else "Clinical Pearls",
                        style = MaterialTheme.typography.titleMedium,
                        color = EmeraldSafe,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    lesson.localizedPearls(isArabic).forEach { pearl ->
                        Row(
                            modifier = Modifier.padding(vertical = 4.dp),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.CheckCircleOutline,
                                contentDescription = null,
                                tint = EmeraldSafe,
                                modifier = Modifier.size(18.dp).padding(top = 2.dp)
                            )
                            Text(
                                text = pearl,
                                style = MaterialTheme.typography.bodyMedium,
                                color = TextPrimary
                            )
                        }
                    }
                }
            }

            if (lesson.localizedRedFlag(isArabic).isNotBlank()) {
                item {
                    RedFlagBox(text = lesson.localizedRedFlag(isArabic), isArabic = isArabic)
                }
            }

            if (lesson.quizQuestions.isNotEmpty()) {
                item {
                    MedicalSolidCard(borderColor = CardCyanBorder) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = if (isArabic) "التقييم السريري السريع" else "Clinical Knowledge Check",
                                style = MaterialTheme.typography.titleMedium,
                                color = TextPrimary
                            )
                            MetricPill(text = "+100 XP", accentColor = EmeraldSafe)
                        }
                        Spacer(modifier = Modifier.height(10.dp))

                        lesson.quizQuestions.forEachIndexed { qIdx, q ->
                            val picked = selectedAnswers[q.id]
                            Text(
                                text = "${qIdx + 1}. ${q.localizedQuestion(isArabic)}",
                                style = MaterialTheme.typography.titleSmall,
                                color = TextPrimary,
                                fontWeight = FontWeight.SemiBold
                            )
                            Spacer(modifier = Modifier.height(6.dp))

                            q.localizedOptions(isArabic).forEachIndexed { optIdx, optText ->
                                val isPicked = picked == optIdx
                                val isCorrect = optIdx == q.correctIndex
                                val bgColor = when {
                                    quizSubmitted && isCorrect -> EmeraldDarkBg
                                    quizSubmitted && isPicked && !isCorrect -> CrimsonDarkBg
                                    isPicked -> CyanDarkBg
                                    else -> SlateDeep
                                }
                                val borderColor = when {
                                    quizSubmitted && isCorrect -> EmeraldSafe
                                    quizSubmitted && isPicked && !isCorrect -> CrimsonRedFlag
                                    isPicked -> CyanPrimary
                                    else -> CardBorder
                                }

                                Surface(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(vertical = 4.dp)
                                        .defaultMinSize(minHeight = 48.dp)
                                        .clip(RoundedCornerShape(12.dp))
                                        .clickable(enabled = !quizSubmitted) {
                                            selectedAnswers[q.id] = optIdx
                                        }
                                        .testTag("quiz_q${qIdx}_opt$optIdx"),
                                    shape = RoundedCornerShape(12.dp),
                                    color = bgColor,
                                    border = BorderStroke(1.dp, borderColor)
                                ) {
                                    Row(
                                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                                    ) {
                                        Icon(
                                            imageVector = when {
                                                quizSubmitted && isCorrect -> Icons.Rounded.CheckCircle
                                                quizSubmitted && isPicked && !isCorrect -> Icons.Rounded.Cancel
                                                isPicked -> Icons.Rounded.RadioButtonChecked
                                                else -> Icons.Rounded.RadioButtonUnchecked
                                            },
                                            contentDescription = null,
                                            tint = when {
                                                quizSubmitted && isCorrect -> EmeraldSafe
                                                quizSubmitted && isPicked && !isCorrect -> CrimsonRedFlag
                                                isPicked -> CyanPrimary
                                                else -> TextMuted
                                            },
                                            modifier = Modifier.size(20.dp)
                                        )
                                        Text(
                                            text = optText,
                                            style = MaterialTheme.typography.bodyMedium,
                                            color = TextPrimary
                                        )
                                    }
                                }
                            }

                            if (quizSubmitted) {
                                Text(
                                    text = q.localizedExplanation(isArabic),
                                    style = MaterialTheme.typography.bodySmall,
                                    color = EmeraldSafe,
                                    modifier = Modifier.padding(top = 4.dp, bottom = 10.dp)
                                )
                            } else {
                                Spacer(modifier = Modifier.height(10.dp))
                            }
                        }

                        val allAnswered = selectedAnswers.size == lesson.quizQuestions.size
                        val score = lesson.quizQuestions.count { q -> selectedAnswers[q.id] == q.correctIndex }

                        if (!quizSubmitted) {
                            Button(
                                onClick = {
                                    quizSubmitted = true
                                    onSubmitQuiz(lesson, score)
                                },
                                enabled = allAnswered,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(48.dp)
                                    .testTag("submit_quiz_button"),
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = CyanPrimary,
                                    contentColor = SlateDeep
                                )
                            ) {
                                Text(
                                    text = if (isArabic) "تحقق من الإجابات وأكمل الدرس" else "Verify Answers & Complete Lesson",
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        } else {
                            Surface(
                                modifier = Modifier.fillMaxWidth(),
                                shape = RoundedCornerShape(12.dp),
                                color = EmeraldDarkBg,
                                border = BorderStroke(1.dp, EmeraldSafe)
                            ) {
                                Row(
                                    modifier = Modifier.padding(12.dp),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(
                                        text = if (isArabic) "النتيجة: $score / ${lesson.quizQuestions.size} • تم الحفظ" else "Score: $score / ${lesson.quizQuestions.size} • Saved",
                                        style = MaterialTheme.typography.titleSmall,
                                        color = EmeraldSafe
                                    )
                                    TextButton(onClick = { onOpenPocketProtocol(lesson) }) {
                                        Text(
                                            text = if (isArabic) "بروتوكول الجيب" else "Pocket Protocol",
                                            color = CyanPrimary
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
