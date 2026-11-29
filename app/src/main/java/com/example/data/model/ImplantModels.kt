package com.example.data.model

import com.squareup.moshi.JsonClass

enum class MainTab(val labelEn: String, val labelAr: String) {
    ROADMAP("Roadmap", "خارطة التعلم"),
    ATLAS("Visual Atlas", "الأطلس التشريحي"),
    SIMULATOR("Simulator", "محاكي الحالات"),
    CHECKLISTS("Checklists", "قوائم الجراحة");

    fun label(isArabic: Boolean): String = if (isArabic) labelAr else labelEn
}

enum class DiagramType {
    MANDIBULAR_ANATOMY,
    DRILL_SEQUENCE,
    CBCT_PLANNING,
    BASIC_SURGERY,
    SINUS_AND_IMMEDIATE,
    PROSTHETIC_WORKFLOW
}

enum class AtlasCategory(val labelEn: String, val labelAr: String) {
    ALL("All", "الكل"),
    LANDMARK("Anatomical Landmarks", "المعالم التشريحية"),
    INSTRUMENT("Surgical Instruments", "الأدوات الجراحية");

    fun label(isArabic: Boolean): String = if (isArabic) labelAr else labelEn
}

enum class AtlasLayer(val labelEn: String, val labelAr: String) {
    CORTICAL_BONE("Cortical Bone", "العظم القشري (Cortical)"),
    NERVES_ARTERIES("Nerves & Arteries", "الأعصاب والشرايين"),
    MAXILLARY_SINUS("Maxillary Sinus", "الجيب الفكي (Sinus)"),
    IMPLANT_ZONES("Implant Zones", "مناطق وضع الغرسة");

    fun label(isArabic: Boolean): String = if (isArabic) labelAr else labelEn
}

enum class BoneDensity(
    val code: String,
    val labelEn: String,
    val labelAr: String,
    val hounsfield: String
) {
    D1("D1", "Dense Cortical", "عظم قشري كثيف (D1)", "> 1250 HU"),
    D2("D2", "Porous Cortical & Coarse Trabecular", "قشري مسامي وترابيقي خشن (D2)", "850–1250 HU"),
    D3("D3", "Thin Cortical & Fine Trabecular", "قشري رقيق وترابيقي ناعم (D3)", "350–850 HU"),
    D4("D4", "Fine Trabecular Only", "عظم إسفنجي رخو فقط (D4)", "150–350 HU");

    fun label(isArabic: Boolean): String = if (isArabic) labelAr else labelEn
}

@JsonClass(generateAdapter = true)
data class ChapterTimestamp(
    val timeLabel: String,
    val seconds: Int,
    val title: String,
    val description: String,
    val titleAr: String = "",
    val descriptionAr: String = ""
) {
    fun localizedTitle(isArabic: Boolean): String = if (isArabic && titleAr.isNotBlank()) titleAr else title
    fun localizedDescription(isArabic: Boolean): String = if (isArabic && descriptionAr.isNotBlank()) descriptionAr else description
}

@JsonClass(generateAdapter = true)
data class HotspotPin(
    val id: String,
    val xPercent: Float,
    val yPercent: Float,
    val label: String,
    val clinicalNote: String,
    val safetyMetric: String,
    val isCriticalZone: Boolean = false,
    val labelAr: String = "",
    val clinicalNoteAr: String = "",
    val safetyMetricAr: String = ""
) {
    fun localizedLabel(isArabic: Boolean): String = if (isArabic && labelAr.isNotBlank()) labelAr else label
    fun localizedNote(isArabic: Boolean): String = if (isArabic && clinicalNoteAr.isNotBlank()) clinicalNoteAr else clinicalNote
    fun localizedMetric(isArabic: Boolean): String = if (isArabic && safetyMetricAr.isNotBlank()) safetyMetricAr else safetyMetric
}

@JsonClass(generateAdapter = true)
data class BeforeAfterSpec(
    val beforeLabel: String,
    val afterLabel: String,
    val clinicalCaption: String,
    val caseVariant: String,
    val beforeLabelAr: String = "",
    val afterLabelAr: String = "",
    val clinicalCaptionAr: String = ""
) {
    fun localizedBefore(isArabic: Boolean): String = if (isArabic && beforeLabelAr.isNotBlank()) beforeLabelAr else beforeLabel
    fun localizedAfter(isArabic: Boolean): String = if (isArabic && afterLabelAr.isNotBlank()) afterLabelAr else afterLabel
    fun localizedCaption(isArabic: Boolean): String = if (isArabic && clinicalCaptionAr.isNotBlank()) clinicalCaptionAr else clinicalCaption
}

@JsonClass(generateAdapter = true)
data class QuizQuestion(
    val id: String,
    val question: String,
    val options: List<String>,
    val correctIndex: Int,
    val explanation: String,
    val questionAr: String = "",
    val optionsAr: List<String> = emptyList(),
    val explanationAr: String = ""
) {
    fun localizedQuestion(isArabic: Boolean): String = if (isArabic && questionAr.isNotBlank()) questionAr else question
    fun localizedOptions(isArabic: Boolean): List<String> = if (isArabic && optionsAr.size == options.size) optionsAr else options
    fun localizedExplanation(isArabic: Boolean): String = if (isArabic && explanationAr.isNotBlank()) explanationAr else explanation
}

@JsonClass(generateAdapter = true)
data class PocketProtocol(
    val title: String,
    val rpm: String,
    val torqueNcm: String,
    val irrigation: String,
    val safetyDistances: List<String>,
    val sequenceSteps: List<String>,
    val titleAr: String = "",
    val rpmAr: String = "",
    val torqueNcmAr: String = "",
    val irrigationAr: String = "",
    val safetyDistancesAr: List<String> = emptyList(),
    val sequenceStepsAr: List<String> = emptyList()
) {
    fun localizedTitle(isArabic: Boolean): String = if (isArabic && titleAr.isNotBlank()) titleAr else title
    fun localizedRpm(isArabic: Boolean): String = if (isArabic && rpmAr.isNotBlank()) rpmAr else rpm
    fun localizedTorque(isArabic: Boolean): String = if (isArabic && torqueNcmAr.isNotBlank()) torqueNcmAr else torqueNcm
    fun localizedIrrigation(isArabic: Boolean): String = if (isArabic && irrigationAr.isNotBlank()) irrigationAr else irrigation
    fun localizedDistances(isArabic: Boolean): List<String> = if (isArabic && safetyDistancesAr.isNotEmpty()) safetyDistancesAr else safetyDistances
    fun localizedSteps(isArabic: Boolean): List<String> = if (isArabic && sequenceStepsAr.isNotEmpty()) sequenceStepsAr else sequenceSteps
}

@JsonClass(generateAdapter = true)
data class Lesson(
    val id: String,
    val levelNumber: Int,
    val title: String,
    val summary: String,
    val estimatedMinutes: Int,
    val videoUrl: String = "",
    val customImageUrl: String = "",
    val diagramType: DiagramType = DiagramType.CBCT_PLANNING,
    val chapters: List<ChapterTimestamp>,
    val hotspots: List<HotspotPin>,
    val beforeAfter: BeforeAfterSpec,
    val instrumentCardIds: List<String>,
    val clinicalPearls: List<String>,
    val redFlagWarning: String,
    val quizQuestions: List<QuizQuestion>,
    val pocketProtocol: PocketProtocol,
    val isCustom: Boolean = false,
    val orderIndex: Int = 0,
    val titleAr: String = "",
    val summaryAr: String = "",
    val clinicalPearlsAr: List<String> = emptyList(),
    val redFlagWarningAr: String = ""
) {
    fun localizedTitle(isArabic: Boolean): String = if (isArabic && titleAr.isNotBlank()) titleAr else title
    fun localizedSummary(isArabic: Boolean): String = if (isArabic && summaryAr.isNotBlank()) summaryAr else summary
    fun localizedPearls(isArabic: Boolean): List<String> = if (isArabic && clinicalPearlsAr.isNotEmpty()) clinicalPearlsAr else clinicalPearls
    fun localizedRedFlag(isArabic: Boolean): String = if (isArabic && redFlagWarningAr.isNotBlank()) redFlagWarningAr else redFlagWarning
}

@JsonClass(generateAdapter = true)
data class CustomLessonBundle(
    val version: Int = 1,
    val lessons: List<Lesson>
)

data class RoadmapLevel(
    val levelNumber: Int,
    val titleEn: String,
    val titleAr: String,
    val subtitleEn: String,
    val subtitleAr: String,
    val keyTopicsEn: List<String>,
    val keyTopicsAr: List<String>
) {
    fun title(isArabic: Boolean): String = if (isArabic) titleAr else titleEn
    fun subtitle(isArabic: Boolean): String = if (isArabic) subtitleAr else subtitleEn
    fun keyTopics(isArabic: Boolean): List<String> = if (isArabic) keyTopicsAr else keyTopicsEn
}

data class InstrumentFlashcard(
    val id: String,
    val nameEn: String,
    val nameAr: String,
    val categoryEn: String,
    val categoryAr: String,
    val diameterLabel: String,
    val rpmRule: String,
    val torqueRuleEn: String,
    val torqueRuleAr: String,
    val irrigationRuleEn: String,
    val irrigationRuleAr: String,
    val clinicalUsageEn: String,
    val clinicalUsageAr: String,
    val colorBandHex: Long,
    val lessonId: String = "",
    val atlasType: AtlasCategory = AtlasCategory.INSTRUMENT
) {
    fun name(isArabic: Boolean): String = if (isArabic) nameAr else nameEn
    fun category(isArabic: Boolean): String = if (isArabic) categoryAr else categoryEn
    fun torqueRule(isArabic: Boolean): String = if (isArabic) torqueRuleAr else torqueRuleEn
    fun irrigationRule(isArabic: Boolean): String = if (isArabic) irrigationRuleAr else irrigationRuleEn
    fun clinicalUsage(isArabic: Boolean): String = if (isArabic) clinicalUsageAr else clinicalUsageEn
}

data class AtlasStructure(
    val id: String,
    val nameEn: String,
    val nameAr: String,
    val category: AtlasCategory,
    val layer: AtlasLayer,
    val regionEn: String,
    val regionAr: String,
    val safetyDistanceEn: String,
    val safetyDistanceAr: String,
    val clinicalSpecsEn: String,
    val clinicalSpecsAr: String,
    val coordX: Float,
    val coordY: Float,
    val isCriticalWarning: Boolean = false
) {
    fun name(isArabic: Boolean): String = if (isArabic) nameAr else nameEn
    fun region(isArabic: Boolean): String = if (isArabic) regionAr else regionEn
    fun safetyDistance(isArabic: Boolean): String = if (isArabic) safetyDistanceAr else safetyDistanceEn
    fun clinicalSpecs(isArabic: Boolean): String = if (isArabic) clinicalSpecsAr else clinicalSpecsEn
}

data class ClinicalCase(
    val id: String,
    val titleEn: String,
    val titleAr: String,
    val toothRegionEn: String,
    val toothRegionAr: String,
    val patientProfileEn: String,
    val patientProfileAr: String,
    val medicalHistoryEn: String,
    val medicalHistoryAr: String,
    val intraoralFindingsEn: String,
    val intraoralFindingsAr: String,
    val boneDensity: BoneDensity,
    val availableHeightMm: Float,
    val availableWidthMm: Float,
    val safetyDistanceToVitalMm: Float,
    val vitalStructureNameEn: String,
    val vitalStructureNameAr: String,
    val step1PromptEn: String,
    val step1PromptAr: String,
    val step1OptionsEn: List<String>,
    val step1OptionsAr: List<String>,
    val step1CorrectIdx: Int,
    val step1FeedbackSuccessEn: String,
    val step1FeedbackSuccessAr: String,
    val step1FeedbackErrorEn: String,
    val step1FeedbackErrorAr: String,
    val diameterOptionsMm: List<Float>,
    val lengthOptionsMm: List<Float>,
    val correctDiameterMm: Float,
    val correctLengthMm: Float,
    val maxSafeLengthMm: Float,
    val oversizedAlertEn: String,
    val oversizedAlertAr: String,
    val undersizedNoteEn: String,
    val undersizedNoteAr: String,
    val step3PromptEn: String,
    val step3PromptAr: String,
    val step3OptionsEn: List<String>,
    val step3OptionsAr: List<String>,
    val step3CorrectIdx: Int,
    val step3FeedbackSuccessEn: String,
    val step3FeedbackSuccessAr: String,
    val step3FeedbackErrorEn: String,
    val step3FeedbackErrorAr: String,
    val masteryPoints: Int
) {
    fun title(isArabic: Boolean) = if (isArabic) titleAr else titleEn
    fun toothRegion(isArabic: Boolean) = if (isArabic) toothRegionAr else toothRegionEn
    fun patientProfile(isArabic: Boolean) = if (isArabic) patientProfileAr else patientProfileEn
    fun medicalHistory(isArabic: Boolean) = if (isArabic) medicalHistoryAr else medicalHistoryEn
    fun intraoralFindings(isArabic: Boolean) = if (isArabic) intraoralFindingsAr else intraoralFindingsEn
    fun vitalStructure(isArabic: Boolean) = if (isArabic) vitalStructureNameAr else vitalStructureNameEn
    fun step1Prompt(isArabic: Boolean) = if (isArabic) step1PromptAr else step1PromptEn
    fun step1Options(isArabic: Boolean) = if (isArabic) step1OptionsAr else step1OptionsEn
    fun step1Success(isArabic: Boolean) = if (isArabic) step1FeedbackSuccessAr else step1FeedbackSuccessEn
    fun step1Error(isArabic: Boolean) = if (isArabic) step1FeedbackErrorAr else step1FeedbackErrorEn
    fun oversizedAlert(isArabic: Boolean) = if (isArabic) oversizedAlertAr else oversizedAlertEn
    fun undersizedNote(isArabic: Boolean) = if (isArabic) undersizedNoteAr else undersizedNoteEn
    fun step3Prompt(isArabic: Boolean) = if (isArabic) step3PromptAr else step3PromptEn
    fun step3Options(isArabic: Boolean) = if (isArabic) step3OptionsAr else step3OptionsEn
    fun step3Success(isArabic: Boolean) = if (isArabic) step3FeedbackSuccessAr else step3FeedbackSuccessEn
    fun step3Error(isArabic: Boolean) = if (isArabic) step3FeedbackErrorAr else step3FeedbackErrorEn
}

data class ChecklistItem(
    val id: String,
    val titleEn: String,
    val titleAr: String,
    val detailEn: String,
    val detailAr: String,
    val metricBadge: String = ""
) {
    fun title(isArabic: Boolean) = if (isArabic) titleAr else titleEn
    fun detail(isArabic: Boolean) = if (isArabic) detailAr else detailEn
}

data class ChecklistSection(
    val id: String,
    val titleEn: String,
    val titleAr: String,
    val subtitleEn: String,
    val subtitleAr: String,
    val items: List<ChecklistItem>
) {
    fun title(isArabic: Boolean) = if (isArabic) titleAr else titleEn
    fun subtitle(isArabic: Boolean) = if (isArabic) subtitleAr else subtitleEn
}

data class TroubleshootingGuide(
    val id: String,
    val scenarioEn: String,
    val scenarioAr: String,
    val urgencyEn: String,
    val urgencyAr: String,
    val isCritical: Boolean,
    val immediateActionEn: String,
    val immediateActionAr: String,
    val stepByStepEn: List<String>,
    val stepByStepAr: List<String>,
    val preventionRuleEn: String,
    val preventionRuleAr: String
) {
    fun scenario(isArabic: Boolean) = if (isArabic) scenarioAr else scenarioEn
    fun urgency(isArabic: Boolean) = if (isArabic) urgencyAr else urgencyEn
    fun immediateAction(isArabic: Boolean) = if (isArabic) immediateActionAr else immediateActionEn
    fun stepByStep(isArabic: Boolean) = if (isArabic) stepByStepAr else stepByStepEn
    fun preventionRule(isArabic: Boolean) = if (isArabic) preventionRuleAr else preventionRuleEn
}
