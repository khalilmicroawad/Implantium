package com.example.data.remote

import com.example.data.model.*
import com.example.data.seed.ClinicalSeedData
import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class SupabaseLevelDto(
    @Json(name = "id") val id: String? = null,
    @Json(name = "level_number") val levelNumber: Int? = null,
    @Json(name = "title") val title: String? = null,
    @Json(name = "title_en") val titleEn: String? = null,
    @Json(name = "title_ar") val titleAr: String? = null,
    @Json(name = "subtitle") val subtitle: String? = null,
    @Json(name = "subtitle_en") val subtitleEn: String? = null,
    @Json(name = "subtitle_ar") val subtitleAr: String? = null,
    @Json(name = "key_topics") val keyTopics: List<String>? = null,
    @Json(name = "key_topics_en") val keyTopicsEn: List<String>? = null,
    @Json(name = "key_topics_ar") val keyTopicsAr: List<String>? = null
)

@JsonClass(generateAdapter = true)
data class SupabaseHotspotDto(
    @Json(name = "id") val id: String? = null,
    @Json(name = "lesson_id") val lessonId: String? = null,
    @Json(name = "x_percent") val xPercent: Float? = null,
    @Json(name = "y_percent") val yPercent: Float? = null,
    @Json(name = "label") val label: String? = null,
    @Json(name = "label_ar") val labelAr: String? = null,
    @Json(name = "clinical_note") val clinicalNote: String? = null,
    @Json(name = "clinical_note_ar") val clinicalNoteAr: String? = null,
    @Json(name = "safety_metric") val safetyMetric: String? = null,
    @Json(name = "safety_metric_ar") val safetyMetricAr: String? = null,
    @Json(name = "is_critical_zone") val isCriticalZone: Boolean? = null
)

@JsonClass(generateAdapter = true)
data class SupabaseHotspotInsertDto(
    @Json(name = "id") val id: String,
    @Json(name = "lesson_id") val lessonId: String,
    @Json(name = "x_percent") val xPercent: Float,
    @Json(name = "y_percent") val yPercent: Float,
    @Json(name = "label") val label: String,
    @Json(name = "label_ar") val labelAr: String,
    @Json(name = "clinical_note") val clinicalNote: String,
    @Json(name = "clinical_note_ar") val clinicalNoteAr: String,
    @Json(name = "safety_metric") val safetyMetric: String,
    @Json(name = "safety_metric_ar") val safetyMetricAr: String,
    @Json(name = "is_critical_zone") val isCriticalZone: Boolean
)

@JsonClass(generateAdapter = true)
data class SupabaseQuizDto(
    @Json(name = "id") val id: String? = null,
    @Json(name = "lesson_id") val lessonId: String? = null,
    @Json(name = "question") val question: String? = null,
    @Json(name = "question_ar") val questionAr: String? = null,
    @Json(name = "options") val options: List<String>? = null,
    @Json(name = "options_ar") val optionsAr: List<String>? = null,
    @Json(name = "correct_index") val correctIndex: Int? = null,
    @Json(name = "explanation") val explanation: String? = null,
    @Json(name = "explanation_ar") val explanationAr: String? = null
)

@JsonClass(generateAdapter = true)
data class SupabaseQuizInsertDto(
    @Json(name = "id") val id: String,
    @Json(name = "lesson_id") val lessonId: String,
    @Json(name = "question") val question: String,
    @Json(name = "question_ar") val questionAr: String,
    @Json(name = "options") val options: List<String>,
    @Json(name = "options_ar") val optionsAr: List<String>,
    @Json(name = "correct_index") val correctIndex: Int,
    @Json(name = "explanation") val explanation: String,
    @Json(name = "explanation_ar") val explanationAr: String
)

@JsonClass(generateAdapter = true)
data class SupabaseLessonDto(
    @Json(name = "id") val id: String? = null,
    @Json(name = "level_number") val levelNumber: Int? = null,
    @Json(name = "title") val title: String? = null,
    @Json(name = "title_ar") val titleAr: String? = null,
    @Json(name = "summary") val summary: String? = null,
    @Json(name = "summary_ar") val summaryAr: String? = null,
    @Json(name = "estimated_minutes") val estimatedMinutes: Int? = null,
    @Json(name = "video_url") val videoUrl: String? = null,
    @Json(name = "custom_image_url") val customImageUrl: String? = null,
    @Json(name = "diagram_type") val diagramType: String? = null,
    @Json(name = "chapters") val chapters: List<ChapterTimestamp>? = null,
    @Json(name = "before_after") val beforeAfter: BeforeAfterSpec? = null,
    @Json(name = "instrument_card_ids") val instrumentCardIds: List<String>? = null,
    @Json(name = "clinical_pearls") val clinicalPearls: List<String>? = null,
    @Json(name = "clinical_pearls_ar") val clinicalPearlsAr: List<String>? = null,
    @Json(name = "red_flag_warning") val redFlagWarning: String? = null,
    @Json(name = "red_flag_warning_ar") val redFlagWarningAr: String? = null,
    @Json(name = "pocket_protocol") val pocketProtocol: PocketProtocol? = null,
    @Json(name = "is_custom") val isCustom: Boolean? = null,
    @Json(name = "order_index") val orderIndex: Int? = null
)

@JsonClass(generateAdapter = true)
data class SupabaseLessonInsertDto(
    @Json(name = "id") val id: String,
    @Json(name = "level_number") val levelNumber: Int,
    @Json(name = "title") val title: String,
    @Json(name = "title_ar") val titleAr: String,
    @Json(name = "summary") val summary: String,
    @Json(name = "summary_ar") val summaryAr: String,
    @Json(name = "estimated_minutes") val estimatedMinutes: Int,
    @Json(name = "video_url") val videoUrl: String,
    @Json(name = "custom_image_url") val customImageUrl: String,
    @Json(name = "diagram_type") val diagramType: String,
    @Json(name = "chapters") val chapters: List<ChapterTimestamp>,
    @Json(name = "before_after") val beforeAfter: BeforeAfterSpec,
    @Json(name = "instrument_card_ids") val instrumentCardIds: List<String>,
    @Json(name = "clinical_pearls") val clinicalPearls: List<String>,
    @Json(name = "clinical_pearls_ar") val clinicalPearlsAr: List<String>,
    @Json(name = "red_flag_warning") val redFlagWarning: String,
    @Json(name = "red_flag_warning_ar") val redFlagWarningAr: String,
    @Json(name = "pocket_protocol") val pocketProtocol: PocketProtocol,
    @Json(name = "is_custom") val isCustom: Boolean,
    @Json(name = "order_index") val orderIndex: Int = 0
)

@JsonClass(generateAdapter = true)
data class SupabaseFlashcardDto(
    @Json(name = "id") val id: String? = null,
    @Json(name = "name") val name: String? = null,
    @Json(name = "name_en") val nameEn: String? = null,
    @Json(name = "name_ar") val nameAr: String? = null,
    @Json(name = "category") val category: String? = null,
    @Json(name = "category_en") val categoryEn: String? = null,
    @Json(name = "category_ar") val categoryAr: String? = null,
    @Json(name = "diameter_label") val diameterLabel: String? = null,
    @Json(name = "rpm_rule") val rpmRule: String? = null,
    @Json(name = "torque_rule") val torqueRule: String? = null,
    @Json(name = "torque_rule_en") val torqueRuleEn: String? = null,
    @Json(name = "torque_rule_ar") val torqueRuleAr: String? = null,
    @Json(name = "irrigation_rule") val irrigationRule: String? = null,
    @Json(name = "irrigation_rule_en") val irrigationRuleEn: String? = null,
    @Json(name = "irrigation_rule_ar") val irrigationRuleAr: String? = null,
    @Json(name = "clinical_usage") val clinicalUsage: String? = null,
    @Json(name = "clinical_usage_en") val clinicalUsageEn: String? = null,
    @Json(name = "clinical_usage_ar") val clinicalUsageAr: String? = null,
    @Json(name = "color_band_hex") val colorBandHex: Long? = null,
    @Json(name = "lesson_id") val lessonId: String? = null,
    @Json(name = "type") val type: String? = null,
    @Json(name = "card_type") val cardType: String? = null
)

@JsonClass(generateAdapter = true)
data class SupabaseCaseDto(
    @Json(name = "id") val id: String? = null,
    @Json(name = "title") val title: String? = null,
    @Json(name = "title_en") val titleEn: String? = null,
    @Json(name = "title_ar") val titleAr: String? = null,
    @Json(name = "tooth_region") val toothRegion: String? = null,
    @Json(name = "tooth_region_en") val toothRegionEn: String? = null,
    @Json(name = "tooth_region_ar") val toothRegionAr: String? = null,
    @Json(name = "patient_profile") val patientProfile: String? = null,
    @Json(name = "patient_profile_en") val patientProfileEn: String? = null,
    @Json(name = "patient_profile_ar") val patientProfileAr: String? = null,
    @Json(name = "medical_history") val medicalHistory: String? = null,
    @Json(name = "medical_history_en") val medicalHistoryEn: String? = null,
    @Json(name = "medical_history_ar") val medicalHistoryAr: String? = null,
    @Json(name = "intraoral_findings") val intraoralFindings: String? = null,
    @Json(name = "intraoral_findings_en") val intraoralFindingsEn: String? = null,
    @Json(name = "intraoral_findings_ar") val intraoralFindingsAr: String? = null,
    @Json(name = "bone_density") val boneDensity: String? = null,
    @Json(name = "available_height_mm") val availableHeightMm: Float? = null,
    @Json(name = "available_width_mm") val availableWidthMm: Float? = null,
    @Json(name = "safety_distance_to_vital_mm") val safetyDistanceToVitalMm: Float? = null,
    @Json(name = "vital_structure_name") val vitalStructureName: String? = null,
    @Json(name = "vital_structure_name_en") val vitalStructureNameEn: String? = null,
    @Json(name = "vital_structure_name_ar") val vitalStructureNameAr: String? = null,
    @Json(name = "step1_prompt") val step1Prompt: String? = null,
    @Json(name = "step1_prompt_en") val step1PromptEn: String? = null,
    @Json(name = "step1_prompt_ar") val step1PromptAr: String? = null,
    @Json(name = "step1_options") val step1Options: List<String>? = null,
    @Json(name = "step1_options_en") val step1OptionsEn: List<String>? = null,
    @Json(name = "step1_options_ar") val step1OptionsAr: List<String>? = null,
    @Json(name = "step1_correct_idx") val step1CorrectIdx: Int? = null,
    @Json(name = "step1_feedback_success") val step1FeedbackSuccess: String? = null,
    @Json(name = "step1_feedback_success_en") val step1FeedbackSuccessEn: String? = null,
    @Json(name = "step1_feedback_success_ar") val step1FeedbackSuccessAr: String? = null,
    @Json(name = "step1_feedback_error") val step1FeedbackError: String? = null,
    @Json(name = "step1_feedback_error_en") val step1FeedbackErrorEn: String? = null,
    @Json(name = "step1_feedback_error_ar") val step1FeedbackErrorAr: String? = null,
    @Json(name = "diameter_options_mm") val diameterOptionsMm: List<Float>? = null,
    @Json(name = "length_options_mm") val lengthOptionsMm: List<Float>? = null,
    @Json(name = "correct_diameter_mm") val correctDiameterMm: Float? = null,
    @Json(name = "correct_length_mm") val correctLengthMm: Float? = null,
    @Json(name = "max_safe_length_mm") val maxSafeLengthMm: Float? = null,
    @Json(name = "oversized_alert") val oversizedAlert: String? = null,
    @Json(name = "oversized_alert_en") val oversizedAlertEn: String? = null,
    @Json(name = "oversized_alert_ar") val oversizedAlertAr: String? = null,
    @Json(name = "undersized_note") val undersizedNote: String? = null,
    @Json(name = "undersized_note_en") val undersizedNoteEn: String? = null,
    @Json(name = "undersized_note_ar") val undersizedNoteAr: String? = null,
    @Json(name = "step3_prompt") val step3Prompt: String? = null,
    @Json(name = "step3_prompt_en") val step3PromptEn: String? = null,
    @Json(name = "step3_prompt_ar") val step3PromptAr: String? = null,
    @Json(name = "step3_options") val step3Options: List<String>? = null,
    @Json(name = "step3_options_en") val step3OptionsEn: List<String>? = null,
    @Json(name = "step3_options_ar") val step3OptionsAr: List<String>? = null,
    @Json(name = "step3_correct_idx") val step3CorrectIdx: Int? = null,
    @Json(name = "step3_feedback_success") val step3FeedbackSuccess: String? = null,
    @Json(name = "step3_feedback_success_en") val step3FeedbackSuccessEn: String? = null,
    @Json(name = "step3_feedback_success_ar") val step3FeedbackSuccessAr: String? = null,
    @Json(name = "step3_feedback_error") val step3FeedbackError: String? = null,
    @Json(name = "step3_feedback_error_en") val step3FeedbackErrorEn: String? = null,
    @Json(name = "step3_feedback_error_ar") val step3FeedbackErrorAr: String? = null,
    @Json(name = "mastery_points") val masteryPoints: Int? = null
)

@JsonClass(generateAdapter = true)
data class SupabaseCaseInsertDto(
    @Json(name = "id") val id: String,
    @Json(name = "title_en") val titleEn: String,
    @Json(name = "title_ar") val titleAr: String,
    @Json(name = "tooth_region_en") val toothRegionEn: String,
    @Json(name = "tooth_region_ar") val toothRegionAr: String,
    @Json(name = "patient_profile_en") val patientProfileEn: String,
    @Json(name = "patient_profile_ar") val patientProfileAr: String,
    @Json(name = "medical_history_en") val medicalHistoryEn: String,
    @Json(name = "medical_history_ar") val medicalHistoryAr: String,
    @Json(name = "intraoral_findings_en") val intraoralFindingsEn: String,
    @Json(name = "intraoral_findings_ar") val intraoralFindingsAr: String,
    @Json(name = "bone_density") val boneDensity: String,
    @Json(name = "available_height_mm") val availableHeightMm: Float,
    @Json(name = "available_width_mm") val availableWidthMm: Float,
    @Json(name = "safety_distance_to_vital_mm") val safetyDistanceToVitalMm: Float,
    @Json(name = "vital_structure_name_en") val vitalStructureNameEn: String,
    @Json(name = "vital_structure_name_ar") val vitalStructureNameAr: String,
    @Json(name = "step1_prompt_en") val step1PromptEn: String,
    @Json(name = "step1_prompt_ar") val step1PromptAr: String,
    @Json(name = "step1_options_en") val step1OptionsEn: List<String>,
    @Json(name = "step1_options_ar") val step1OptionsAr: List<String>,
    @Json(name = "step1_correct_idx") val step1CorrectIdx: Int,
    @Json(name = "step1_feedback_success_en") val step1FeedbackSuccessEn: String,
    @Json(name = "step1_feedback_success_ar") val step1FeedbackSuccessAr: String,
    @Json(name = "step1_feedback_error_en") val step1FeedbackErrorEn: String,
    @Json(name = "step1_feedback_error_ar") val step1FeedbackErrorAr: String,
    @Json(name = "diameter_options_mm") val diameterOptionsMm: List<Float>,
    @Json(name = "length_options_mm") val lengthOptionsMm: List<Float>,
    @Json(name = "correct_diameter_mm") val correctDiameterMm: Float,
    @Json(name = "correct_length_mm") val correctLengthMm: Float,
    @Json(name = "max_safe_length_mm") val maxSafeLengthMm: Float,
    @Json(name = "oversized_alert_en") val oversizedAlertEn: String,
    @Json(name = "oversized_alert_ar") val oversizedAlertAr: String,
    @Json(name = "undersized_note_en") val undersizedNoteEn: String,
    @Json(name = "undersized_note_ar") val undersizedNoteAr: String,
    @Json(name = "step3_prompt_en") val step3PromptEn: String,
    @Json(name = "step3_prompt_ar") val step3PromptAr: String,
    @Json(name = "step3_options_en") val step3OptionsEn: List<String>,
    @Json(name = "step3_options_ar") val step3OptionsAr: List<String>,
    @Json(name = "step3_correct_idx") val step3CorrectIdx: Int,
    @Json(name = "step3_feedback_success_en") val step3FeedbackSuccessEn: String,
    @Json(name = "step3_feedback_success_ar") val step3FeedbackSuccessAr: String,
    @Json(name = "step3_feedback_error_en") val step3FeedbackErrorEn: String,
    @Json(name = "step3_feedback_error_ar") val step3FeedbackErrorAr: String,
    @Json(name = "mastery_points") val masteryPoints: Int
)

@JsonClass(generateAdapter = true)
data class SupabaseChecklistItemNestedDto(
    @Json(name = "id") val id: String? = null,
    @Json(name = "title") val title: String? = null,
    @Json(name = "title_en") val titleEn: String? = null,
    @Json(name = "title_ar") val titleAr: String? = null,
    @Json(name = "detail") val detail: String? = null,
    @Json(name = "detail_en") val detailEn: String? = null,
    @Json(name = "detail_ar") val detailAr: String? = null,
    @Json(name = "metric_badge") val metricBadge: String? = null
)

@JsonClass(generateAdapter = true)
data class SupabaseChecklistDto(
    @Json(name = "id") val id: String? = null,
    @Json(name = "section_id") val sectionId: String? = null,
    @Json(name = "section_title_en") val sectionTitleEn: String? = null,
    @Json(name = "section_title_ar") val sectionTitleAr: String? = null,
    @Json(name = "section_subtitle_en") val sectionSubtitleEn: String? = null,
    @Json(name = "section_subtitle_ar") val sectionSubtitleAr: String? = null,
    @Json(name = "item_id") val itemId: String? = null,
    @Json(name = "title") val title: String? = null,
    @Json(name = "title_en") val titleEn: String? = null,
    @Json(name = "title_ar") val titleAr: String? = null,
    @Json(name = "subtitle_en") val subtitleEn: String? = null,
    @Json(name = "subtitle_ar") val subtitleAr: String? = null,
    @Json(name = "detail") val detail: String? = null,
    @Json(name = "detail_en") val detailEn: String? = null,
    @Json(name = "detail_ar") val detailAr: String? = null,
    @Json(name = "metric_badge") val metricBadge: String? = null,
    @Json(name = "order_index") val orderIndex: Int? = null,
    @Json(name = "sort_order") val sortOrder: Int? = null,
    @Json(name = "items") val items: List<SupabaseChecklistItemNestedDto>? = null
)

// ==================== MAPPERS & MERGE HELPERS ====================

fun SupabaseLevelDto.toDomain(indexFallback: Int): RoadmapLevel {
    val num = levelNumber ?: (indexFallback + 1)
    val enTitle = titleEn ?: title ?: "Level $num"
    val arTitle = titleAr ?: enTitle
    val enSub = subtitleEn ?: subtitle ?: ""
    val arSub = subtitleAr ?: enSub
    val enTopics = keyTopicsEn ?: keyTopics ?: emptyList()
    val arTopics = keyTopicsAr ?: enTopics
    return RoadmapLevel(
        levelNumber = num,
        titleEn = enTitle,
        titleAr = arTitle,
        subtitleEn = enSub,
        subtitleAr = arSub,
        keyTopicsEn = enTopics,
        keyTopicsAr = arTopics
    )
}

fun SupabaseHotspotDto.toDomain(indexFallback: Int): HotspotPin {
    val enLabel = label ?: "Anatomical Landmark"
    val enNote = clinicalNote ?: "Verify anatomical safety clearance on CBCT."
    val enMetric = safetyMetric ?: "2.0 mm"
    return HotspotPin(
        id = id ?: "hs_remote_$indexFallback",
        xPercent = (xPercent ?: 0.5f).coerceIn(0.03f, 0.97f),
        yPercent = (yPercent ?: 0.5f).coerceIn(0.03f, 0.97f),
        label = enLabel,
        clinicalNote = enNote,
        safetyMetric = enMetric,
        isCriticalZone = isCriticalZone ?: false,
        labelAr = labelAr ?: enLabel,
        clinicalNoteAr = clinicalNoteAr ?: enNote,
        safetyMetricAr = safetyMetricAr ?: enMetric
    )
}

fun SupabaseQuizDto.toDomain(indexFallback: Int): QuizQuestion {
    val enQ = question ?: "Clinical evaluation question"
    val enOpts = options?.takeIf { it.isNotEmpty() } ?: listOf("Option A", "Option B")
    val enExp = explanation ?: "Verify per Misch protocol."
    return QuizQuestion(
        id = id ?: "q_remote_$indexFallback",
        question = enQ,
        options = enOpts,
        correctIndex = (correctIndex ?: 0).coerceIn(0, enOpts.lastIndex),
        explanation = enExp,
        questionAr = questionAr ?: enQ,
        optionsAr = optionsAr?.takeIf { it.size == enOpts.size } ?: enOpts,
        explanationAr = explanationAr ?: enExp
    )
}

fun SupabaseLessonDto.toDomain(
    indexFallback: Int,
    hotspotsByLesson: Map<String, List<HotspotPin>>,
    quizzesByLesson: Map<String, List<QuizQuestion>>
): Lesson {
    val resolvedId = id ?: "lesson_remote_$indexFallback"
    val resolvedLevel = levelNumber ?: 1
    val enTitle = title ?: "Clinical Module"
    val enSummary = summary ?: "Evidence-based implantology protocol."
    val parsedDiagram = runCatching {
        diagramType?.let { DiagramType.valueOf(it.uppercase()) }
    }.getOrNull() ?: DiagramType.CBCT_PLANNING

    val resolvedChapters = chapters?.takeIf { it.isNotEmpty() } ?: listOf(
        ChapterTimestamp(
            timeLabel = "00:00",
            seconds = 0,
            title = "Clinical Overview",
            description = enSummary,
            titleAr = "نظرة سريرية عامة",
            descriptionAr = summaryAr ?: enSummary
        )
    )

    val resolvedBeforeAfter = beforeAfter ?: BeforeAfterSpec(
        beforeLabel = "Pre-Op Site",
        afterLabel = "Post-Op Restoration",
        clinicalCaption = "Radiographic & clinical comparison",
        caseVariant = parsedDiagram.name,
        beforeLabelAr = "قبل الجراحة",
        afterLabelAr = "بعد الترميم",
        clinicalCaptionAr = "مقارنة سريرية وشعاعية"
    )

    val resolvedPocket = pocketProtocol ?: PocketProtocol(
        title = enTitle,
        rpm = "600–1000 RPM Drilling | 20 RPM Insertion",
        torqueNcm = "30–45 Ncm",
        irrigation = "Continuous chilled 0.9% sterile saline",
        safetyDistances = listOf("2.0 mm IAN", "1.5 mm Adjacent Tooth", "3.0 mm Inter-Implant"),
        sequenceSteps = resolvedChapters.mapIndexed { i, ch -> "${i + 1}. ${ch.title}" },
        titleAr = titleAr ?: enTitle
    )

    return Lesson(
        id = resolvedId,
        levelNumber = resolvedLevel,
        title = enTitle,
        summary = enSummary,
        estimatedMinutes = estimatedMinutes ?: 6,
        videoUrl = videoUrl ?: "",
        customImageUrl = customImageUrl ?: "",
        diagramType = parsedDiagram,
        chapters = resolvedChapters,
        hotspots = hotspotsByLesson[resolvedId].orEmpty(),
        beforeAfter = resolvedBeforeAfter,
        instrumentCardIds = instrumentCardIds ?: listOf("inst_pilot_20", "inst_twist_28", "inst_torque_wrench"),
        clinicalPearls = clinicalPearls?.takeIf { it.isNotEmpty() }
            ?: listOf("Verify CBCT dimensions before osteotomy."),
        redFlagWarning = redFlagWarning ?: "",
        quizQuestions = quizzesByLesson[resolvedId].orEmpty(),
        pocketProtocol = resolvedPocket,
        isCustom = isCustom ?: false,
        orderIndex = orderIndex ?: indexFallback,
        titleAr = titleAr ?: enTitle,
        summaryAr = summaryAr ?: enSummary,
        clinicalPearlsAr = clinicalPearlsAr ?: emptyList(),
        redFlagWarningAr = redFlagWarningAr ?: (redFlagWarning ?: "")
    )
}

fun SupabaseFlashcardDto.toDomain(indexFallback: Int): InstrumentFlashcard {
    val enName = nameEn ?: name ?: "Surgical Instrument"
    val enCategory = categoryEn ?: category ?: "Implant Kit"
    val enTorque = torqueRuleEn ?: torqueRule ?: "35–45 Ncm"
    val enIrrig = irrigationRuleEn ?: irrigationRule ?: "Continuous chilled 0.9% saline"
    val enUsage = clinicalUsageEn ?: clinicalUsage ?: "Follow sequential osteotomy protocol."
    val rawType = (type ?: cardType ?: enCategory).lowercase()
    val resolvedAtlasType = if (
        rawType.contains("anatomy") ||
        rawType.contains("landmark") ||
        rawType.contains("تشريح")
    ) {
        AtlasCategory.LANDMARK
    } else {
        AtlasCategory.INSTRUMENT
    }
    return InstrumentFlashcard(
        id = id ?: "inst_remote_$indexFallback",
        nameEn = enName,
        nameAr = nameAr ?: enName,
        categoryEn = enCategory,
        categoryAr = categoryAr ?: enCategory,
        diameterLabel = diameterLabel ?: "Standard Ø",
        rpmRule = rpmRule ?: "600–800 RPM",
        torqueRuleEn = enTorque,
        torqueRuleAr = torqueRuleAr ?: enTorque,
        irrigationRuleEn = enIrrig,
        irrigationRuleAr = irrigationRuleAr ?: enIrrig,
        clinicalUsageEn = enUsage,
        clinicalUsageAr = clinicalUsageAr ?: enUsage,
        colorBandHex = colorBandHex ?: if (resolvedAtlasType == AtlasCategory.LANDMARK) 0xFFEF4444 else 0xFF38BDF8,
        lessonId = lessonId.orEmpty(),
        atlasType = resolvedAtlasType
    )
}

fun SupabaseCaseDto.toDomain(indexFallback: Int): ClinicalCase {
    val parsedDensity = runCatching {
        boneDensity?.let { BoneDensity.valueOf(it.uppercase()) }
    }.getOrNull() ?: BoneDensity.D2

    val enTitle = titleEn ?: title ?: "Clinical Case ${indexFallback + 1}"
    val enRegion = toothRegionEn ?: toothRegion ?: "#36 Posterior Mandible"
    val enProfile = patientProfileEn ?: patientProfile ?: "Adult patient, systemically stable"
    val enHistory = medicalHistoryEn ?: medicalHistory ?: "ASA I, non-smoker"
    val enFindings = intraoralFindingsEn ?: intraoralFindings ?: "Healed edentulous ridge"
    val enVital = vitalStructureNameEn ?: vitalStructureName ?: "IAN Canal"
    val enStep1Prompt = step1PromptEn ?: step1Prompt ?: "Select the primary clinical eligibility decision:"
    val enStep1Opts = (step1OptionsEn ?: step1Options)?.takeIf { it.isNotEmpty() }
        ?: listOf("Proceed with standard osteotomy", "Abort / stage GBR first")
    val enStep1Ok = step1FeedbackSuccessEn ?: step1FeedbackSuccess ?: "Correct clinical eligibility assessment."
    val enStep1Err = step1FeedbackErrorEn ?: step1FeedbackError ?: "Review medical & CBCT constraints."
    val diameters = diameterOptionsMm?.takeIf { it.isNotEmpty() } ?: listOf(3.5f, 4.1f, 4.8f)
    val lengths = lengthOptionsMm?.takeIf { it.isNotEmpty() } ?: listOf(8.5f, 10.0f, 11.5f)
    val enOversized = oversizedAlertEn ?: oversizedAlert ?: "CRITICAL ALERT: Exceeds safe CBCT margin to $enVital!"
    val enUndersized = undersizedNoteEn ?: undersizedNote ?: "Suboptimal fixture size; adjust diameter or length."
    val enStep3Prompt = step3PromptEn ?: step3Prompt ?: "Select the appropriate drilling & torque protocol:"
    val enStep3Opts = (step3OptionsEn ?: step3Options)?.takeIf { it.isNotEmpty() }
        ?: listOf("Standard sequential drilling, 35–45 Ncm", "Under-prepare osteotomy without final drill")
    val enStep3Ok = step3FeedbackSuccessEn ?: step3FeedbackSuccess ?: "Optimal surgical protocol confirmed."
    val enStep3Err = step3FeedbackErrorEn ?: step3FeedbackError ?: "Re-evaluate bone density protocol."

    return ClinicalCase(
        id = id ?: "case_remote_$indexFallback",
        titleEn = enTitle,
        titleAr = titleAr ?: enTitle,
        toothRegionEn = enRegion,
        toothRegionAr = toothRegionAr ?: enRegion,
        patientProfileEn = enProfile,
        patientProfileAr = patientProfileAr ?: enProfile,
        medicalHistoryEn = enHistory,
        medicalHistoryAr = medicalHistoryAr ?: enHistory,
        intraoralFindingsEn = enFindings,
        intraoralFindingsAr = intraoralFindingsAr ?: enFindings,
        boneDensity = parsedDensity,
        availableHeightMm = availableHeightMm ?: 12.0f,
        availableWidthMm = availableWidthMm ?: 7.0f,
        safetyDistanceToVitalMm = safetyDistanceToVitalMm ?: 2.0f,
        vitalStructureNameEn = enVital,
        vitalStructureNameAr = vitalStructureNameAr ?: enVital,
        step1PromptEn = enStep1Prompt,
        step1PromptAr = step1PromptAr ?: enStep1Prompt,
        step1OptionsEn = enStep1Opts,
        step1OptionsAr = step1OptionsAr?.takeIf { it.size == enStep1Opts.size } ?: enStep1Opts,
        step1CorrectIdx = (step1CorrectIdx ?: 0).coerceIn(0, enStep1Opts.lastIndex),
        step1FeedbackSuccessEn = enStep1Ok,
        step1FeedbackSuccessAr = step1FeedbackSuccessAr ?: enStep1Ok,
        step1FeedbackErrorEn = enStep1Err,
        step1FeedbackErrorAr = step1FeedbackErrorAr ?: enStep1Err,
        diameterOptionsMm = diameters,
        lengthOptionsMm = lengths,
        correctDiameterMm = correctDiameterMm ?: diameters.getOrElse(1) { diameters.first() },
        correctLengthMm = correctLengthMm ?: lengths.getOrElse(1) { lengths.first() },
        maxSafeLengthMm = maxSafeLengthMm ?: (lengths.getOrElse(1) { lengths.first() }),
        oversizedAlertEn = enOversized,
        oversizedAlertAr = oversizedAlertAr ?: enOversized,
        undersizedNoteEn = enUndersized,
        undersizedNoteAr = undersizedNoteAr ?: enUndersized,
        step3PromptEn = enStep3Prompt,
        step3PromptAr = step3PromptAr ?: enStep3Prompt,
        step3OptionsEn = enStep3Opts,
        step3OptionsAr = step3OptionsAr?.takeIf { it.size == enStep3Opts.size } ?: enStep3Opts,
        step3CorrectIdx = (step3CorrectIdx ?: 0).coerceIn(0, enStep3Opts.lastIndex),
        step3FeedbackSuccessEn = enStep3Ok,
        step3FeedbackSuccessAr = step3FeedbackSuccessAr ?: enStep3Ok,
        step3FeedbackErrorEn = enStep3Err,
        step3FeedbackErrorAr = step3FeedbackErrorAr ?: enStep3Err,
        masteryPoints = masteryPoints ?: 150
    )
}

fun List<SupabaseChecklistDto>.toChecklistSections(): List<ChecklistSection> {
    if (isEmpty()) return emptyList()

    // Case A: Rows represent sections that carry nested `items`
    if (any { !it.items.isNullOrEmpty() }) {
        return sortedBy { it.orderIndex ?: it.sortOrder ?: 0 }.mapIndexed { idx, row ->
            val secId = row.sectionId ?: row.id ?: "sec_$idx"
            val secTitleEn = row.sectionTitleEn ?: row.titleEn ?: row.title ?: "Surgical Checklist"
            val secSubEn = row.sectionSubtitleEn ?: row.subtitleEn ?: ""
            ChecklistSection(
                id = secId,
                titleEn = secTitleEn,
                titleAr = row.sectionTitleAr ?: row.titleAr ?: secTitleEn,
                subtitleEn = secSubEn,
                subtitleAr = row.sectionSubtitleAr ?: row.subtitleAr ?: secSubEn,
                items = row.items.orEmpty().mapIndexed { iIdx, item ->
                    val itemTitleEn = item.titleEn ?: item.title ?: "Checklist Step ${iIdx + 1}"
                    val itemDetailEn = item.detailEn ?: item.detail ?: ""
                    ChecklistItem(
                        id = item.id ?: "${secId}_item_$iIdx",
                        titleEn = itemTitleEn,
                        titleAr = item.titleAr ?: itemTitleEn,
                        detailEn = itemDetailEn,
                        detailAr = item.detailAr ?: itemDetailEn,
                        metricBadge = item.metricBadge ?: ""
                    )
                }
            )
        }
    }

    // Case B: Flat rows grouped by section_id
    val grouped = sortedBy { it.orderIndex ?: it.sortOrder ?: 0 }.groupBy { it.sectionId ?: "pre_op" }
    return grouped.entries.mapIndexed { sIdx, (secId, rows) ->
        val first = rows.first()
        val secTitleEn = first.sectionTitleEn ?: secId.replace("_", " ").replaceFirstChar { it.uppercase() }
        val secSubEn = first.sectionSubtitleEn ?: ""
        ChecklistSection(
            id = secId,
            titleEn = secTitleEn,
            titleAr = first.sectionTitleAr ?: secTitleEn,
            subtitleEn = secSubEn,
            subtitleAr = first.sectionSubtitleAr ?: secSubEn,
            items = rows.mapIndexed { iIdx, r ->
                val itemTitleEn = r.titleEn ?: r.title ?: "Verification ${iIdx + 1}"
                val itemDetailEn = r.detailEn ?: r.detail ?: ""
                ChecklistItem(
                    id = r.itemId ?: r.id ?: "${secId}_$sIdx$iIdx",
                    titleEn = itemTitleEn,
                    titleAr = r.titleAr ?: itemTitleEn,
                    detailEn = itemDetailEn,
                    detailAr = r.detailAr ?: itemDetailEn,
                    metricBadge = r.metricBadge ?: ""
                )
            }
        )
    }
}

// ==================== DOMAIN -> INSERT DTO MAPPERS ====================

fun Lesson.toSupabaseInsertDto(): SupabaseLessonInsertDto = SupabaseLessonInsertDto(
    id = id,
    levelNumber = levelNumber,
    title = title,
    titleAr = titleAr.ifBlank { title },
    summary = summary,
    summaryAr = summaryAr.ifBlank { summary },
    estimatedMinutes = estimatedMinutes,
    videoUrl = videoUrl,
    customImageUrl = customImageUrl,
    diagramType = diagramType.name,
    chapters = chapters,
    beforeAfter = beforeAfter,
    instrumentCardIds = instrumentCardIds,
    clinicalPearls = clinicalPearls,
    clinicalPearlsAr = clinicalPearlsAr.ifEmpty { clinicalPearls },
    redFlagWarning = redFlagWarning,
    redFlagWarningAr = redFlagWarningAr.ifBlank { redFlagWarning },
    pocketProtocol = pocketProtocol,
    isCustom = isCustom,
    orderIndex = orderIndex
)

fun HotspotPin.toSupabaseInsertDto(lessonId: String): SupabaseHotspotInsertDto = SupabaseHotspotInsertDto(
    id = id,
    lessonId = lessonId,
    xPercent = xPercent,
    yPercent = yPercent,
    label = label,
    labelAr = labelAr.ifBlank { label },
    clinicalNote = clinicalNote,
    clinicalNoteAr = clinicalNoteAr.ifBlank { clinicalNote },
    safetyMetric = safetyMetric,
    safetyMetricAr = safetyMetricAr.ifBlank { safetyMetric },
    isCriticalZone = isCriticalZone
)

fun QuizQuestion.toSupabaseInsertDto(lessonId: String): SupabaseQuizInsertDto = SupabaseQuizInsertDto(
    id = id,
    lessonId = lessonId,
    question = question,
    questionAr = questionAr.ifBlank { question },
    options = options,
    optionsAr = optionsAr.ifEmpty { options },
    correctIndex = correctIndex,
    explanation = explanation,
    explanationAr = explanationAr.ifBlank { explanation }
)

fun ClinicalCase.toSupabaseInsertDto(): SupabaseCaseInsertDto = SupabaseCaseInsertDto(
    id = id,
    titleEn = titleEn,
    titleAr = titleAr.ifBlank { titleEn },
    toothRegionEn = toothRegionEn,
    toothRegionAr = toothRegionAr.ifBlank { toothRegionEn },
    patientProfileEn = patientProfileEn,
    patientProfileAr = patientProfileAr.ifBlank { patientProfileEn },
    medicalHistoryEn = medicalHistoryEn,
    medicalHistoryAr = medicalHistoryAr.ifBlank { medicalHistoryEn },
    intraoralFindingsEn = intraoralFindingsEn,
    intraoralFindingsAr = intraoralFindingsAr.ifBlank { intraoralFindingsEn },
    boneDensity = boneDensity.code,
    availableHeightMm = availableHeightMm,
    availableWidthMm = availableWidthMm,
    safetyDistanceToVitalMm = safetyDistanceToVitalMm,
    vitalStructureNameEn = vitalStructureNameEn,
    vitalStructureNameAr = vitalStructureNameAr.ifBlank { vitalStructureNameEn },
    step1PromptEn = step1PromptEn,
    step1PromptAr = step1PromptAr.ifBlank { step1PromptEn },
    step1OptionsEn = step1OptionsEn,
    step1OptionsAr = step1OptionsAr.ifEmpty { step1OptionsEn },
    step1CorrectIdx = step1CorrectIdx,
    step1FeedbackSuccessEn = step1FeedbackSuccessEn,
    step1FeedbackSuccessAr = step1FeedbackSuccessAr.ifBlank { step1FeedbackSuccessEn },
    step1FeedbackErrorEn = step1FeedbackErrorEn,
    step1FeedbackErrorAr = step1FeedbackErrorAr.ifBlank { step1FeedbackErrorEn },
    diameterOptionsMm = diameterOptionsMm,
    lengthOptionsMm = lengthOptionsMm,
    correctDiameterMm = correctDiameterMm,
    correctLengthMm = correctLengthMm,
    maxSafeLengthMm = maxSafeLengthMm,
    oversizedAlertEn = oversizedAlertEn,
    oversizedAlertAr = oversizedAlertAr.ifBlank { oversizedAlertEn },
    undersizedNoteEn = undersizedNoteEn,
    undersizedNoteAr = undersizedNoteAr.ifBlank { undersizedNoteEn },
    step3PromptEn = step3PromptEn,
    step3PromptAr = step3PromptAr.ifBlank { step3PromptEn },
    step3OptionsEn = step3OptionsEn,
    step3OptionsAr = step3OptionsAr.ifEmpty { step3OptionsEn },
    step3CorrectIdx = step3CorrectIdx,
    step3FeedbackSuccessEn = step3FeedbackSuccessEn,
    step3FeedbackSuccessAr = step3FeedbackSuccessAr.ifBlank { step3FeedbackSuccessEn },
    step3FeedbackErrorEn = step3FeedbackErrorEn,
    step3FeedbackErrorAr = step3FeedbackErrorAr.ifBlank { step3FeedbackErrorEn },
    masteryPoints = masteryPoints
)

// ==================== CURRICULUM MERGE + SEED FALLBACK ====================

data class SyncedCurriculumData(
    val levels: List<RoadmapLevel>,
    val lessons: List<Lesson>,
    val flashcards: List<InstrumentFlashcard>,
    val cases: List<ClinicalCase>,
    val checklists: List<ChecklistSection>,
    val remoteRowsLoaded: Int,
    val hasRemoteFlashcards: Boolean = false
)

object SupabaseCurriculumMerger {
    fun parseContentRangeCount(contentRange: String?, fallbackSize: Int): Int {
        if (contentRange.isNullOrBlank()) return fallbackSize
        val totalPart = contentRange.substringAfter("/", missingDelimiterValue = "").trim()
        return totalPart.toIntOrNull() ?: fallbackSize
    }

    fun mergeWithSeedFallback(
        remoteLevels: List<SupabaseLevelDto>,
        remoteLessons: List<SupabaseLessonDto>,
        remoteHotspots: List<SupabaseHotspotDto>,
        remoteFlashcards: List<SupabaseFlashcardDto>,
        remoteQuizzes: List<SupabaseQuizDto>,
        remoteCases: List<SupabaseCaseDto>,
        remoteChecklists: List<SupabaseChecklistDto>
    ): SyncedCurriculumData {
        val hotspotsByLesson = remoteHotspots
            .mapIndexed { idx, dto -> dto.lessonId.orEmpty() to dto.toDomain(idx) }
            .filter { it.first.isNotBlank() }
            .groupBy({ it.first }, { it.second })

        val quizzesByLesson = remoteQuizzes
            .mapIndexed { idx, dto -> dto.lessonId.orEmpty() to dto.toDomain(idx) }
            .filter { it.first.isNotBlank() }
            .groupBy({ it.first }, { it.second })

        val levels = if (remoteLevels.isNotEmpty()) {
            remoteLevels.mapIndexed { idx, dto -> dto.toDomain(idx) }.sortedBy { it.levelNumber }
        } else {
            ClinicalSeedData.roadmapLevels
        }

        val lessons = if (remoteLessons.isNotEmpty()) {
            remoteLessons.mapIndexed { idx, dto ->
                dto.toDomain(idx, hotspotsByLesson, quizzesByLesson)
            }.sortedWith(compareBy({ it.levelNumber }, { it.orderIndex }))
        } else {
            ClinicalSeedData.seedLessons.map { seed ->
                val extraHotspots = hotspotsByLesson[seed.id].orEmpty()
                val extraQuizzes = quizzesByLesson[seed.id].orEmpty()
                if (extraHotspots.isEmpty() && extraQuizzes.isEmpty()) {
                    seed
                } else {
                    val existingHsIds = seed.hotspots.map { it.id }.toSet()
                    val existingQIds = seed.quizQuestions.map { it.id }.toSet()
                    seed.copy(
                        hotspots = seed.hotspots + extraHotspots.filter { it.id !in existingHsIds },
                        quizQuestions = seed.quizQuestions + extraQuizzes.filter { it.id !in existingQIds }
                    )
                }
            }
        }

        val hasRemoteFlashcards = remoteFlashcards.isNotEmpty()
        val flashcards = if (hasRemoteFlashcards) {
            remoteFlashcards.mapIndexed { idx, dto -> dto.toDomain(idx) }
        } else {
            ClinicalSeedData.instrumentFlashcards
        }

        val cases = if (remoteCases.isNotEmpty()) {
            remoteCases.mapIndexed { idx, dto -> dto.toDomain(idx) }
        } else {
            ClinicalSeedData.clinicalCases
        }

        val parsedChecklists = remoteChecklists.toChecklistSections()
        val checklists = if (parsedChecklists.isNotEmpty()) {
            parsedChecklists
        } else {
            ClinicalSeedData.checklistSections
        }

        val totalRows = remoteLevels.size +
            remoteLessons.size +
            remoteHotspots.size +
            remoteFlashcards.size +
            remoteQuizzes.size +
            remoteCases.size +
            remoteChecklists.size

        return SyncedCurriculumData(
            levels = levels,
            lessons = lessons,
            flashcards = flashcards,
            cases = cases,
            checklists = checklists,
            remoteRowsLoaded = totalRows,
            hasRemoteFlashcards = hasRemoteFlashcards
        )
    }
}
