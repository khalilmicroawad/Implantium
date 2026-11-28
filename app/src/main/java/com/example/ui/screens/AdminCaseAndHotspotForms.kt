package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AddLocationAlt
import androidx.compose.material.icons.rounded.CloudUpload
import androidx.compose.material.icons.rounded.DeleteOutline
import androidx.compose.material.icons.rounded.Edit
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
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
import com.example.data.model.BoneDensity
import com.example.data.model.ClinicalCase
import com.example.data.model.HotspotPin
import com.example.data.model.Lesson
import com.example.ui.components.MedicalSolidCard
import com.example.ui.components.MetricPill
import com.example.ui.theme.*
import java.util.UUID
import kotlin.math.roundToInt

@Composable
fun StandaloneHotspotForm(
    isArabic: Boolean,
    existingLessons: List<Lesson>,
    onSaveHotspot: (lessonId: String, hotspot: HotspotPin) -> Unit,
    onDeleteHotspot: (lessonId: String, hotspotId: String) -> Unit
) {
    val density = LocalDensity.current
    var targetLessonId by remember(existingLessons) {
        mutableStateOf(existingLessons.firstOrNull()?.id.orEmpty())
    }
    val selectedLesson = existingLessons.firstOrNull { it.id == targetLessonId }

    var pendingX by remember { mutableFloatStateOf(0.50f) }
    var pendingY by remember { mutableFloatStateOf(0.50f) }
    var hsLabel by remember { mutableStateOf("") }
    var hsMetric by remember { mutableStateOf("2.0 mm Margin") }
    var hsNote by remember { mutableStateOf("") }
    var hsCritical by remember { mutableStateOf(false) }
    var previewSize by remember { mutableStateOf(IntSize.Zero) }
    var validationMsg by remember { mutableStateOf<String?>(null) }

    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        if (validationMsg != null) {
            MetricPill(text = validationMsg!!, accentColor = AmberWarn)
        }

        MedicalSolidCard(borderColor = CardCyanBorder) {
            Text(
                text = if (isArabic) "إدراج معلم تشريحي في Supabase (lesson_hotspots)" else "Insert Hotspot to Supabase (lesson_hotspots)",
                style = MaterialTheme.typography.titleMedium,
                color = CyanPrimary
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = if (isArabic) "اختر الدرس المستهدف:" else "Target Lesson:",
                style = MaterialTheme.typography.labelLarge,
                color = TextSecondary
            )
            Spacer(modifier = Modifier.height(6.dp))
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                existingLessons.forEach { lesson ->
                    FilterChip(
                        selected = lesson.id == targetLessonId,
                        onClick = { targetLessonId = lesson.id },
                        label = { Text("L${lesson.levelNumber}: ${lesson.localizedTitle(isArabic)}") },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = CyanPrimary,
                            selectedLabelColor = SlateDeep,
                            containerColor = SlateDeep,
                            labelColor = TextSecondary
                        )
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
                    .border(1.dp, CyanPrimary, RoundedCornerShape(12.dp))
                    .onSizeChanged { previewSize = it }
                    .pointerInput(Unit) {
                        detectTapGestures { offset ->
                            if (previewSize.width > 0 && previewSize.height > 0) {
                                pendingX = (offset.x / previewSize.width).coerceIn(0.04f, 0.96f)
                                pendingY = (offset.y / previewSize.height).coerceIn(0.04f, 0.96f)
                            }
                        }
                    }
                    .testTag("cms_standalone_hotspot_canvas")
            ) {
                val imgUrl = selectedLesson?.customImageUrl.orEmpty()
                if (imgUrl.isNotBlank()) {
                    AsyncImage(
                        model = imgUrl,
                        contentDescription = "Lesson hotspot preview",
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.fillMaxSize()
                    )
                } else {
                    Image(
                        painter = painterResource(id = R.drawable.img_cbct_atlas),
                        contentDescription = "Default CBCT preview",
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.fillMaxSize()
                    )
                }

                if (previewSize.width > 0 && previewSize.height > 0) {
                    val halfPinPx = with(density) { 10.dp.roundToPx() }
                    selectedLesson?.hotspots.orEmpty().forEach { pin ->
                        Box(
                            modifier = Modifier
                                .offset {
                                    IntOffset(
                                        (pin.xPercent * previewSize.width).roundToInt() - halfPinPx,
                                        (pin.yPercent * previewSize.height).roundToInt() - halfPinPx
                                    )
                                }
                                .size(18.dp)
                                .clip(CircleShape)
                                .background(EmeraldSafe)
                                .border(2.dp, Color.White, CircleShape)
                        )
                    }
                    Box(
                        modifier = Modifier
                            .offset {
                                IntOffset(
                                    (pendingX * previewSize.width).roundToInt() - halfPinPx,
                                    (pendingY * previewSize.height).roundToInt() - halfPinPx
                                )
                            }
                            .size(20.dp)
                            .clip(CircleShape)
                            .background(CyanPrimary)
                            .border(2.dp, Color.White, CircleShape)
                    )
                }
            }

            Spacer(modifier = Modifier.height(8.dp))
            MetricPill(
                text = "X=${(pendingX * 100).roundToInt()}%, Y=${(pendingY * 100).roundToInt()}",
                accentColor = CyanPrimary
            )
            Spacer(modifier = Modifier.height(8.dp))
            CmsInputField(value = hsLabel, onValueChange = { hsLabel = it }, label = if (isArabic) "اسم المعلم التشريحي *" else "Hotspot Label *", tag = "cms_hs_label")
            Spacer(modifier = Modifier.height(6.dp))
            CmsInputField(value = hsMetric, onValueChange = { hsMetric = it }, label = if (isArabic) "قياس الأمان (مثال: 2.0 mm)" else "Safety Metric (e.g. 2.0 mm)")
            Spacer(modifier = Modifier.height(6.dp))
            CmsInputField(value = hsNote, onValueChange = { hsNote = it }, label = if (isArabic) "الملاحظة السريرية" else "Clinical Note", singleLine = false)
            Spacer(modifier = Modifier.height(6.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                Checkbox(
                    checked = hsCritical,
                    onCheckedChange = { hsCritical = it },
                    colors = CheckboxDefaults.colors(checkedColor = CrimsonRedFlag)
                )
                Text(
                    text = if (isArabic) "منطقة خطر حرجة (أحمر)" else "Critical Danger Zone (Crimson)",
                    style = MaterialTheme.typography.bodySmall,
                    color = TextPrimary
                )
            }
            Spacer(modifier = Modifier.height(8.dp))
            Button(
                onClick = {
                    if (targetLessonId.isBlank() || hsLabel.isBlank()) {
                        validationMsg = if (isArabic) "اختر الدرس وأدخل اسم المعلم التشريحي." else "Select a lesson and enter a hotspot label."
                        return@Button
                    }
                    val pin = HotspotPin(
                        id = "hs_${UUID.randomUUID().toString().take(8)}",
                        xPercent = pendingX,
                        yPercent = pendingY,
                        label = hsLabel.trim(),
                        clinicalNote = hsNote.ifBlank { "Verify anatomical clearance on CBCT." },
                        safetyMetric = hsMetric.ifBlank { "2.0 mm Margin" },
                        isCriticalZone = hsCritical,
                        labelAr = hsLabel.trim(),
                        clinicalNoteAr = hsNote.ifBlank { "تحقق من مسافة الأمان التشريحية على CBCT." },
                        safetyMetricAr = hsMetric.ifBlank { "هامش أمان 2.0 mm" }
                    )
                    onSaveHotspot(targetLessonId, pin)
                    hsLabel = ""
                    hsNote = ""
                    validationMsg = null
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp)
                    .testTag("cms_save_standalone_hotspot"),
                colors = ButtonDefaults.buttonColors(containerColor = EmeraldSafe, contentColor = SlateDeep)
            ) {
                Icon(Icons.Rounded.AddLocationAlt, contentDescription = null)
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = if (isArabic) "حفظ المعلم في Supabase" else "Insert Hotspot to Supabase",
                    fontWeight = FontWeight.Bold
                )
            }
        }

        val currentHotspots = selectedLesson?.hotspots.orEmpty()
        if (currentHotspots.isNotEmpty()) {
            MedicalSolidCard {
                Text(
                    text = if (isArabic) "المعالم الحالية في هذا الدرس (${currentHotspots.size})" else "Existing Hotspots in Lesson (${currentHotspots.size})",
                    style = MaterialTheme.typography.titleSmall,
                    color = TextPrimary
                )
                Spacer(modifier = Modifier.height(6.dp))
                currentHotspots.forEach { pin ->
                    Row(
                        modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(pin.localizedLabel(isArabic), style = MaterialTheme.typography.bodySmall, color = TextPrimary, fontWeight = FontWeight.SemiBold)
                            Text(pin.localizedMetric(isArabic), style = MaterialTheme.typography.labelSmall, color = TextSecondary)
                        }
                        IconButton(
                            onClick = {
                                if (targetLessonId.isNotBlank()) {
                                    onDeleteHotspot(targetLessonId, pin.id)
                                }
                            },
                            modifier = Modifier.size(48.dp)
                        ) {
                            Icon(Icons.Rounded.DeleteOutline, contentDescription = "Delete hotspot", tint = CrimsonRedFlag)
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun ClinicalCaseBuilderForm(
    isArabic: Boolean,
    existingCases: List<ClinicalCase>,
    onSaveCase: (ClinicalCase) -> Unit,
    onUpdateCase: (ClinicalCase) -> Unit,
    onDeleteCase: (String) -> Unit
) {
    var editingCaseId by remember { mutableStateOf<String?>(null) }
    var title by remember { mutableStateOf("") }
    var toothRegion by remember { mutableStateOf("#36 Posterior Mandible") }
    var patientProfile by remember { mutableStateOf("45-year-old ASA I patient") }
    var medicalHistory by remember { mutableStateOf("Non-smoker, controlled BP") }
    var intraoralFindings by remember { mutableStateOf("Healed ridge, 7 mm keratinized mucosa") }
    var boneDensity by remember { mutableStateOf(BoneDensity.D2) }
    var availableHeight by remember { mutableStateOf("12.5") }
    var availableWidth by remember { mutableStateOf("7.2") }
    var safetyClearance by remember { mutableStateOf("2.0") }
    var vitalStructure by remember { mutableStateOf("IAN Canal") }
    var optimalDiameter by remember { mutableStateOf("4.1") }
    var optimalLength by remember { mutableStateOf("10.0") }
    var maxSafeLength by remember { mutableStateOf("10.5") }
    var step1Prompt by remember { mutableStateOf("Is the patient cleared for immediate standard osteotomy?") }
    var step1OptA by remember { mutableStateOf("Proceed with CBCT-guided standard implant placement") }
    var step1OptB by remember { mutableStateOf("Defer for staged vertical ridge augmentation") }
    var step3Prompt by remember { mutableStateOf("Select the density-matched surgical protocol:") }
    var step3OptA by remember { mutableStateOf("Sequential drilling to 3.5 mm, 35–45 Ncm stability") }
    var step3OptB by remember { mutableStateOf("Omit final drill and place at >60 Ncm") }
    var validationMsg by remember { mutableStateOf<String?>(null) }

    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        if (validationMsg != null) {
            MetricPill(text = validationMsg!!, accentColor = AmberWarn)
        }

        MedicalSolidCard(borderColor = CardCyanBorder) {
            Text(
                text = if (isArabic) "إنشاء حالة سريرية وإدراجها في Supabase (clinical_cases)" else "New Clinical Case -> Supabase (clinical_cases)",
                style = MaterialTheme.typography.titleMedium,
                color = CyanPrimary
            )
            Spacer(modifier = Modifier.height(8.dp))
            CmsInputField(value = title, onValueChange = { title = it }, label = if (isArabic) "عنوان الحالة *" else "Case Title *", tag = "cms_case_title")
            Spacer(modifier = Modifier.height(6.dp))
            CmsInputField(value = toothRegion, onValueChange = { toothRegion = it }, label = if (isArabic) "المنطقة السنية (مثال: #36)" else "Tooth Region (e.g. #36)")
            Spacer(modifier = Modifier.height(6.dp))
            CmsInputField(value = patientProfile, onValueChange = { patientProfile = it }, label = if (isArabic) "ملف المريض" else "Patient Profile")
            Spacer(modifier = Modifier.height(6.dp))
            CmsInputField(value = medicalHistory, onValueChange = { medicalHistory = it }, label = if (isArabic) "التاريخ الطبي" else "Medical History")
            Spacer(modifier = Modifier.height(6.dp))
            CmsInputField(value = intraoralFindings, onValueChange = { intraoralFindings = it }, label = if (isArabic) "الموجودات السريرية" else "Intraoral Findings", singleLine = false)

            Spacer(modifier = Modifier.height(10.dp))
            Text(if (isArabic) "كثافة العظم (Misch D1–D4)" else "Bone Density (Misch D1–D4)", style = MaterialTheme.typography.labelLarge, color = TextSecondary)
            Spacer(modifier = Modifier.height(6.dp))
            Row(
                modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                BoneDensity.entries.forEach { bd ->
                    FilterChip(
                        selected = boneDensity == bd,
                        onClick = { boneDensity = bd },
                        label = { Text(bd.code) },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = CyanPrimary,
                            selectedLabelColor = SlateDeep,
                            containerColor = SlateDeep,
                            labelColor = TextSecondary
                        )
                    )
                }
            }

            Spacer(modifier = Modifier.height(8.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                CmsInputField(value = availableHeight, onValueChange = { availableHeight = it }, label = "CBCT H (mm)", modifier = Modifier.weight(1f))
                CmsInputField(value = availableWidth, onValueChange = { availableWidth = it }, label = "CBCT W (mm)", modifier = Modifier.weight(1f))
                CmsInputField(value = safetyClearance, onValueChange = { safetyClearance = it }, label = "Clearance (mm)", modifier = Modifier.weight(1f))
            }
            Spacer(modifier = Modifier.height(6.dp))
            CmsInputField(value = vitalStructure, onValueChange = { vitalStructure = it }, label = if (isArabic) "المعلم الحيوي المجاور" else "Vital Anatomical Structure")
            Spacer(modifier = Modifier.height(6.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                CmsInputField(value = optimalDiameter, onValueChange = { optimalDiameter = it }, label = "Opt Ø (mm)", modifier = Modifier.weight(1f))
                CmsInputField(value = optimalLength, onValueChange = { optimalLength = it }, label = "Opt L (mm)", modifier = Modifier.weight(1f))
                CmsInputField(value = maxSafeLength, onValueChange = { maxSafeLength = it }, label = "Max Safe L", modifier = Modifier.weight(1f))
            }
        }

        MedicalSolidCard {
            Text(if (isArabic) "أسئلة القرار السريري (الخطوات 1 و 3)" else "Clinical Decision Prompts (Steps 1 & 3)", style = MaterialTheme.typography.titleSmall, color = TextPrimary)
            Spacer(modifier = Modifier.height(8.dp))
            CmsInputField(value = step1Prompt, onValueChange = { step1Prompt = it }, label = if (isArabic) "سؤال الخطوة 1 (الأهلية)" else "Step 1 Eligibility Prompt", singleLine = false)
            Spacer(modifier = Modifier.height(6.dp))
            CmsInputField(value = step1OptA, onValueChange = { step1OptA = it }, label = if (isArabic) "الخيار الصحيح (1)" else "Step 1 Correct Option")
            Spacer(modifier = Modifier.height(6.dp))
            CmsInputField(value = step1OptB, onValueChange = { step1OptB = it }, label = if (isArabic) "الخيار البديل (1)" else "Step 1 Distractor Option")
            Spacer(modifier = Modifier.height(10.dp))
            CmsInputField(value = step3Prompt, onValueChange = { step3Prompt = it }, label = if (isArabic) "سؤال الخطوة 3 (البروتوكول)" else "Step 3 Protocol Prompt", singleLine = false)
            Spacer(modifier = Modifier.height(6.dp))
            CmsInputField(value = step3OptA, onValueChange = { step3OptA = it }, label = if (isArabic) "الخيار الصحيح (3)" else "Step 3 Correct Option")
            Spacer(modifier = Modifier.height(6.dp))
            CmsInputField(value = step3OptB, onValueChange = { step3OptB = it }, label = if (isArabic) "الخيار البديل (3)" else "Step 3 Distractor Option")
        }

        Button(
            onClick = {
                if (title.isBlank()) {
                    validationMsg = if (isArabic) "أدخل عنوان الحالة السريرية أولاً." else "Please enter a Case Title."
                    return@Button
                }
                val h = availableHeight.toFloatOrNull() ?: 12.0f
                val w = availableWidth.toFloatOrNull() ?: 7.0f
                val clearance = safetyClearance.toFloatOrNull() ?: 2.0f
                val optD = optimalDiameter.toFloatOrNull() ?: 4.1f
                val optL = optimalLength.toFloatOrNull() ?: 10.0f
                val maxL = maxSafeLength.toFloatOrNull() ?: optL
                val dOptions = listOf((optD - 0.6f).coerceAtLeast(3.0f), optD, (optD + 0.7f)).distinct().sorted()
                val lOptions = listOf((optL - 1.5f).coerceAtLeast(6.0f), optL, (optL + 1.5f)).distinct().sorted()

                val newCase = ClinicalCase(
                    id = editingCaseId ?: "case_${UUID.randomUUID().toString().take(8)}",
                    titleEn = title.trim(),
                    titleAr = title.trim(),
                    toothRegionEn = toothRegion.trim(),
                    toothRegionAr = toothRegion.trim(),
                    patientProfileEn = patientProfile.trim(),
                    patientProfileAr = patientProfile.trim(),
                    medicalHistoryEn = medicalHistory.trim(),
                    medicalHistoryAr = medicalHistory.trim(),
                    intraoralFindingsEn = intraoralFindings.trim(),
                    intraoralFindingsAr = intraoralFindings.trim(),
                    boneDensity = boneDensity,
                    availableHeightMm = h,
                    availableWidthMm = w,
                    safetyDistanceToVitalMm = clearance,
                    vitalStructureNameEn = vitalStructure.trim(),
                    vitalStructureNameAr = vitalStructure.trim(),
                    step1PromptEn = step1Prompt.trim(),
                    step1PromptAr = step1Prompt.trim(),
                    step1OptionsEn = listOf(step1OptA.trim(), step1OptB.trim()),
                    step1OptionsAr = listOf(step1OptA.trim(), step1OptB.trim()),
                    step1CorrectIdx = 0,
                    step1FeedbackSuccessEn = "Appropriate CBCT and medical clearance confirmed.",
                    step1FeedbackSuccessAr = "تقييم الأهلية السريرية وقياسات CBCT صحيح.",
                    step1FeedbackErrorEn = "Review medical status and available ridge dimensions.",
                    step1FeedbackErrorAr = "راجع التاريخ الطبي وأبعاد العظم المتاحة.",
                    diameterOptionsMm = dOptions,
                    lengthOptionsMm = lOptions,
                    correctDiameterMm = optD,
                    correctLengthMm = optL,
                    maxSafeLengthMm = maxL,
                    oversizedAlertEn = "CRITICAL RED FLAG: Fixture violates $clearance mm clearance from ${vitalStructure.trim()} or cortical wall!",
                    oversizedAlertAr = "تنبيه جراحي حرج: الغرسة تتجاوز مسافة الأمان ($clearance mm) عن ${vitalStructure.trim()}!",
                    undersizedNoteEn = "Suboptimal fixture size; choose $optD x $optL mm for optimal biomechanics.",
                    undersizedNoteAr = "المقاس غير مثالي؛ اختر $optD × $optL mm لتحقيق ثبات حيوي أفضل.",
                    step3PromptEn = step3Prompt.trim(),
                    step3PromptAr = step3Prompt.trim(),
                    step3OptionsEn = listOf(step3OptA.trim(), step3OptB.trim()),
                    step3OptionsAr = listOf(step3OptA.trim(), step3OptB.trim()),
                    step3CorrectIdx = 0,
                    step3FeedbackSuccessEn = "Drilling sequence matches ${boneDensity.code} bone density.",
                    step3FeedbackSuccessAr = "تسلسل الحفر مطابق لكثافة العظم (${boneDensity.code}).",
                    step3FeedbackErrorEn = "Adjust drilling sequence to prevent pressure necrosis or low stability.",
                    step3FeedbackErrorAr = "عدّل بروتوكول الحفر لتفادي فرط الضغط أو ضعف الثبات.",
                    masteryPoints = 150
                )
                if (editingCaseId != null) {
                    onUpdateCase(newCase)
                } else {
                    onSaveCase(newCase)
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp)
                .testTag("cms_save_clinical_case"),
            colors = ButtonDefaults.buttonColors(containerColor = EmeraldSafe, contentColor = SlateDeep)
        ) {
            Icon(Icons.Rounded.CloudUpload, contentDescription = null)
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = when {
                    editingCaseId != null -> if (isArabic) "تحديث الحالة السريرية في Supabase" else "Update Clinical Case in Supabase"
                    isArabic -> "نشر الحالة السريرية في Supabase"
                    else -> "Insert Clinical Case to Supabase"
                },
                fontWeight = FontWeight.Bold
            )
        }

        if (existingCases.isNotEmpty()) {
            MedicalSolidCard {
                Text(
                    text = if (isArabic) "الحالات السريرية الحالية (${existingCases.size})" else "Existing Clinical Cases (${existingCases.size})",
                    style = MaterialTheme.typography.titleSmall,
                    color = AmberWarn
                )
                Spacer(modifier = Modifier.height(6.dp))
                existingCases.forEach { c ->
                    Row(
                        modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(c.title(isArabic), style = MaterialTheme.typography.bodySmall, color = TextPrimary, fontWeight = FontWeight.SemiBold)
                            Text("${c.boneDensity.code} • ${c.toothRegion(isArabic)}", style = MaterialTheme.typography.labelSmall, color = TextSecondary)
                        }
                        IconButton(
                            onClick = {
                                editingCaseId = c.id
                                title = c.titleEn
                                toothRegion = c.toothRegionEn
                                patientProfile = c.patientProfileEn
                                medicalHistory = c.medicalHistoryEn
                                intraoralFindings = c.intraoralFindingsEn
                                boneDensity = c.boneDensity
                                availableHeight = c.availableHeightMm.toString()
                                availableWidth = c.availableWidthMm.toString()
                                safetyClearance = c.safetyDistanceToVitalMm.toString()
                                vitalStructure = c.vitalStructureNameEn
                                optimalDiameter = c.correctDiameterMm.toString()
                                optimalLength = c.correctLengthMm.toString()
                                maxSafeLength = c.maxSafeLengthMm.toString()
                                step1Prompt = c.step1PromptEn
                                step1OptA = c.step1OptionsEn.getOrElse(0) { "" }
                                step1OptB = c.step1OptionsEn.getOrElse(1) { "" }
                                step3Prompt = c.step3PromptEn
                                step3OptA = c.step3OptionsEn.getOrElse(0) { "" }
                                step3OptB = c.step3OptionsEn.getOrElse(1) { "" }
                            },
                            modifier = Modifier.size(48.dp)
                        ) {
                            Icon(Icons.Rounded.Edit, contentDescription = "Edit case", tint = CyanPrimary)
                        }
                        IconButton(
                            onClick = { onDeleteCase(c.id) },
                            modifier = Modifier.size(48.dp)
                        ) {
                            Icon(Icons.Rounded.DeleteOutline, contentDescription = "Delete case", tint = CrimsonRedFlag)
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun CmsInputField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    modifier: Modifier = Modifier,
    singleLine: Boolean = true,
    tag: String = ""
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(label) },
        singleLine = singleLine,
        minLines = if (singleLine) 1 else 2,
        shape = RoundedCornerShape(12.dp),
        colors = OutlinedTextFieldDefaults.colors(
            focusedContainerColor = SlateDeep,
            unfocusedContainerColor = SlateDeep,
            focusedBorderColor = CyanPrimary,
            unfocusedBorderColor = CardBorder,
            focusedTextColor = TextPrimary,
            unfocusedTextColor = TextPrimary,
            focusedLabelColor = CyanPrimary,
            unfocusedLabelColor = TextSecondary
        ),
        modifier = modifier
            .fillMaxWidth()
            .then(if (tag.isNotEmpty()) Modifier.testTag(tag) else Modifier)
    )
}
