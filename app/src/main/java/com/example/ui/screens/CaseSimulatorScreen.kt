package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.EmojiEvents
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.model.ClinicalCase
import com.example.ui.components.MedicalSolidCard
import com.example.ui.components.MetricPill
import com.example.ui.components.RedFlagBox
import com.example.ui.theme.*
import com.example.ui.viewmodel.ImplantUiState
import com.example.ui.viewmodel.SimulatorStepState

@Composable
fun CaseSimulatorScreen(
    state: ImplantUiState,
    onSelectCase: (String) -> Unit,
    onSelectStep1: (Int) -> Unit,
    onAdvanceStep: (Int) -> Unit,
    onSetDimensions: (Float?, Float?) -> Unit,
    onVerifyDimensions: () -> Unit,
    onSelectStep3: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    val isAr = state.isArabic
    val sim = state.simulatorState
    val activeCase = state.cases.firstOrNull { it.id == sim.caseId } ?: state.cases.first()
    val isCaseMastered = state.caseProgress[activeCase.id]?.isCompleted == true

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp),
        contentPadding = PaddingValues(top = 12.dp, bottom = 32.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = if (isAr) "محاكي الحالات السريرية (Case Simulator)" else "Clinical Case Simulator",
                        style = MaterialTheme.typography.headlineSmall,
                        color = TextPrimary
                    )
                    Text(
                        text = if (isAr) "اتخاذ القرار الجراحي المتسلسل والتحقق من الأمان" else "Sequential surgical planning & safety validation",
                        style = MaterialTheme.typography.bodySmall,
                        color = TextSecondary
                    )
                }
                MetricPill(text = "${state.totalMasteryPoints} XP", accentColor = EmeraldSafe)
            }
        }

        item {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                state.cases.forEach { c ->
                    val selected = c.id == activeCase.id
                    val done = state.caseProgress[c.id]?.isCompleted == true
                    FilterChip(
                        selected = selected,
                        onClick = { onSelectCase(c.id) },
                        label = {
                            Text(
                                text = if (done) "✓ ${c.title(isAr)}" else c.title(isAr),
                                style = MaterialTheme.typography.labelLarge
                            )
                        },
                        modifier = Modifier.testTag("case_chip_${c.id}"),
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = CyanDarkBg,
                            selectedLabelColor = CyanPrimary,
                            containerColor = SlateSurface,
                            labelColor = TextSecondary
                        ),
                        border = FilterChipDefaults.filterChipBorder(
                            enabled = true,
                            selected = selected,
                            borderColor = CardBorder,
                            selectedBorderColor = CyanPrimary
                        )
                    )
                }
            }
        }

        item {
            MedicalSolidCard(borderColor = CardCyanBorder) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = activeCase.toothRegion(isAr),
                        style = MaterialTheme.typography.titleMedium,
                        color = TextPrimary,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.weight(1f)
                    )
                    MetricPill(
                        text = "${activeCase.boneDensity.code} • ${activeCase.boneDensity.hounsfield}",
                        accentColor = CyanPrimary
                    )
                }
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = activeCase.patientProfile(isAr),
                    style = MaterialTheme.typography.titleSmall,
                    color = CyanPrimary
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = if (isAr) {
                        "التاريخ الطبي: ${activeCase.medicalHistory(true)}\nالفحص السريري: ${activeCase.intraoralFindings(true)}"
                    } else {
                        "History: ${activeCase.medicalHistory(false)}\nIntraoral: ${activeCase.intraoralFindings(false)}"
                    },
                    style = MaterialTheme.typography.bodySmall,
                    color = TextSecondary
                )

                Spacer(modifier = Modifier.height(12.dp))

                CbctSimulationCanvas(
                    clinicalCase = activeCase,
                    simState = sim,
                    modifier = Modifier
                        .fillMaxWidth()
                        .aspectRatio(16f / 10f)
                        .clip(RoundedCornerShape(12.dp))
                        .background(SlateDeep)
                        .border(1.dp, CardBorder, RoundedCornerShape(12.dp))
                )

                Spacer(modifier = Modifier.height(8.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    MetricPill(text = "H: ${activeCase.availableHeightMm} mm", accentColor = CyanPrimary)
                    MetricPill(text = "W: ${activeCase.availableWidthMm} mm", accentColor = CyanPrimary)
                    MetricPill(
                        text = if (isAr) "أمان: ${activeCase.safetyDistanceToVitalMm} mm" else "Buffer: ${activeCase.safetyDistanceToVitalMm} mm",
                        accentColor = AmberWarn
                    )
                }
            }
        }

        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                val labels = if (isAr) {
                    listOf(1 to "1. الأهلية", 2 to "2. الأبعاد", 3 to "3. البروتوكول")
                } else {
                    listOf(1 to "1. Risk", 2 to "2. Sizing", 3 to "3. Protocol")
                }
                labels.forEach { (stepNum, label) ->
                    val active = sim.currentStep == stepNum
                    val passed = when (stepNum) {
                        1 -> sim.step1Passed
                        2 -> sim.step2Passed
                        else -> sim.step3Passed || isCaseMastered
                    }
                    Surface(
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(10.dp),
                        color = when {
                            passed -> EmeraldDarkBg
                            active -> CyanDarkBg
                            else -> SlateSurface
                        },
                        border = BorderStroke(
                            1.dp,
                            when {
                                passed -> EmeraldSafe
                                active -> CyanPrimary
                                else -> CardBorder
                            }
                        )
                    ) {
                        Text(
                            text = if (passed) "✓ $label" else label,
                            style = MaterialTheme.typography.labelLarge,
                            color = when {
                                passed -> EmeraldSafe
                                active -> CyanPrimary
                                else -> TextMuted
                            },
                            modifier = Modifier.padding(vertical = 8.dp, horizontal = 10.dp)
                        )
                    }
                }
            }
        }

        if (sim.currentStep == 1) {
            item {
                MedicalSolidCard {
                    Text(
                        text = if (isAr) "الخطوة 1 • تقييم الأهلية والمخاطر الطبية" else "Step 1 • Patient Eligibility & Risk Assessment",
                        style = MaterialTheme.typography.titleMedium,
                        color = CyanPrimary
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = activeCase.step1Prompt(isAr),
                        style = MaterialTheme.typography.bodyMedium,
                        color = TextPrimary
                    )
                    Spacer(modifier = Modifier.height(10.dp))

                    activeCase.step1Options(isAr).forEachIndexed { idx, opt ->
                        val isSelected = sim.step1SelectedIdx == idx
                        val isCorrect = idx == activeCase.step1CorrectIdx
                        Surface(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 4.dp)
                                .defaultMinSize(minHeight = 48.dp)
                                .clip(RoundedCornerShape(12.dp))
                                .clickable { onSelectStep1(idx) }
                                .testTag("sim_step1_opt_$idx"),
                            shape = RoundedCornerShape(12.dp),
                            color = when {
                                isSelected && isCorrect -> EmeraldDarkBg
                                isSelected && !isCorrect -> CrimsonDarkBg
                                else -> SlateDeep
                            },
                            border = BorderStroke(
                                1.dp,
                                when {
                                    isSelected && isCorrect -> EmeraldSafe
                                    isSelected && !isCorrect -> CrimsonRedFlag
                                    else -> CardBorder
                                }
                            )
                        ) {
                            Text(
                                text = opt,
                                style = MaterialTheme.typography.bodyMedium,
                                color = TextPrimary,
                                modifier = Modifier.padding(12.dp)
                            )
                        }
                    }

                    if (sim.step1SelectedIdx != null) {
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = if (sim.step1Passed) activeCase.step1Success(isAr) else activeCase.step1Error(isAr),
                            style = MaterialTheme.typography.bodySmall,
                            color = if (sim.step1Passed) EmeraldSafe else CrimsonRedFlag
                        )
                        if (sim.step1Passed) {
                            Spacer(modifier = Modifier.height(10.dp))
                            Button(
                                onClick = { onAdvanceStep(2) },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(48.dp)
                                    .testTag("sim_next_step2"),
                                colors = ButtonDefaults.buttonColors(containerColor = CyanPrimary, contentColor = SlateDeep)
                            ) {
                                Text(
                                    text = if (isAr) "الانتقال لاختيار أبعاد الغرسة" else "Proceed to Implant Sizing",
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }
                }
            }
        }

        if (sim.currentStep == 2) {
            item {
                MedicalSolidCard {
                    Text(
                        text = if (isAr) "الخطوة 2 • اختيار أبعاد الغرسة (Diameter × Length)" else "Step 2 • Implant Dimensions Selection",
                        style = MaterialTheme.typography.titleMedium,
                        color = CyanPrimary
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = if (isAr) {
                            "اختر القطر (mm) والطول (mm) مع احترام هامش الأمان (${activeCase.safetyDistanceToVitalMm} mm) عن ${activeCase.vitalStructure(true)}."
                        } else {
                            "Select Diameter (mm) & Length (mm) respecting ${activeCase.safetyDistanceToVitalMm} mm clearance from ${activeCase.vitalStructure(false)}."
                        },
                        style = MaterialTheme.typography.bodySmall,
                        color = TextSecondary
                    )
                    Spacer(modifier = Modifier.height(10.dp))

                    Text(
                        text = if (isAr) "القطر (Diameter Ø mm)" else "Diameter (Ø mm)",
                        style = MaterialTheme.typography.labelLarge,
                        color = TextPrimary
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Row(
                        modifier = Modifier.horizontalScroll(rememberScrollState()),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        activeCase.diameterOptionsMm.forEach { d ->
                            val selected = sim.selectedDiameterMm == d
                            FilterChip(
                                selected = selected,
                                onClick = { onSetDimensions(d, null) },
                                label = { Text("${d} mm", style = ClinicalMonoStyle) },
                                modifier = Modifier.testTag("sim_diam_$d"),
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = CyanPrimary,
                                    selectedLabelColor = SlateDeep,
                                    containerColor = SlateDeep,
                                    labelColor = TextPrimary
                                )
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(10.dp))
                    Text(
                        text = if (isAr) "الطول (Length mm)" else "Length (mm)",
                        style = MaterialTheme.typography.labelLarge,
                        color = TextPrimary
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Row(
                        modifier = Modifier.horizontalScroll(rememberScrollState()),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        activeCase.lengthOptionsMm.forEach { l ->
                            val selected = sim.selectedLengthMm == l
                            FilterChip(
                                selected = selected,
                                onClick = { onSetDimensions(null, l) },
                                label = { Text("${l} mm", style = ClinicalMonoStyle) },
                                modifier = Modifier.testTag("sim_len_$l"),
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = CyanPrimary,
                                    selectedLabelColor = SlateDeep,
                                    containerColor = SlateDeep,
                                    labelColor = TextPrimary
                                )
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(12.dp))
                    Button(
                        onClick = onVerifyDimensions,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(48.dp)
                            .testTag("sim_verify_dimensions"),
                        colors = ButtonDefaults.buttonColors(containerColor = CyanPrimary, contentColor = SlateDeep)
                    ) {
                        Text(
                            text = if (isAr) "فحص تطابق الغرسة على CBCT" else "Test Implant Fit on CBCT",
                            fontWeight = FontWeight.Bold
                        )
                    }

                    if (sim.step2Checked && sim.step2Feedback != null) {
                        Spacer(modifier = Modifier.height(10.dp))
                        if (sim.step2IsRedAlert) {
                            RedFlagBox(text = sim.step2Feedback, isArabic = isAr)
                        } else {
                            Surface(
                                modifier = Modifier.fillMaxWidth(),
                                shape = RoundedCornerShape(12.dp),
                                color = if (sim.step2Passed) EmeraldDarkBg else AmberDarkBg,
                                border = BorderStroke(1.dp, if (sim.step2Passed) EmeraldSafe else AmberWarn)
                            ) {
                                Text(
                                    text = sim.step2Feedback,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = if (sim.step2Passed) EmeraldSafe else AmberWarn,
                                    modifier = Modifier.padding(12.dp)
                                )
                            }
                            if (sim.step2Passed) {
                                Spacer(modifier = Modifier.height(10.dp))
                                Button(
                                    onClick = { onAdvanceStep(3) },
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(48.dp)
                                        .testTag("sim_next_step3"),
                                    colors = ButtonDefaults.buttonColors(containerColor = EmeraldSafe, contentColor = SlateDeep)
                                ) {
                                    Text(
                                        text = if (isAr) "الانتقال لبروتوكول الحفر والعزم" else "Proceed to Drilling Protocol",
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }

        if (sim.currentStep == 3) {
            item {
                MedicalSolidCard {
                    Text(
                        text = if (isAr) "الخطوة 3 • بروتوكول الحفر والعزم (${activeCase.boneDensity.code})" else "Step 3 • Drilling & Torque Protocol (${activeCase.boneDensity.code})",
                        style = MaterialTheme.typography.titleMedium,
                        color = CyanPrimary
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = activeCase.step3Prompt(isAr),
                        style = MaterialTheme.typography.bodyMedium,
                        color = TextPrimary
                    )
                    Spacer(modifier = Modifier.height(10.dp))

                    activeCase.step3Options(isAr).forEachIndexed { idx, opt ->
                        val isSelected = sim.step3SelectedIdx == idx
                        val isCorrect = idx == activeCase.step3CorrectIdx
                        Surface(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 4.dp)
                                .defaultMinSize(minHeight = 48.dp)
                                .clip(RoundedCornerShape(12.dp))
                                .clickable { onSelectStep3(idx) }
                                .testTag("sim_step3_opt_$idx"),
                            shape = RoundedCornerShape(12.dp),
                            color = when {
                                isSelected && isCorrect -> EmeraldDarkBg
                                isSelected && !isCorrect -> CrimsonDarkBg
                                else -> SlateDeep
                            },
                            border = BorderStroke(
                                1.dp,
                                when {
                                    isSelected && isCorrect -> EmeraldSafe
                                    isSelected && !isCorrect -> CrimsonRedFlag
                                    else -> CardBorder
                                }
                            )
                        ) {
                            Text(
                                text = opt,
                                style = MaterialTheme.typography.bodyMedium,
                                color = TextPrimary,
                                modifier = Modifier.padding(12.dp)
                            )
                        }
                    }

                    if (sim.step3SelectedIdx != null && !sim.step3Passed) {
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = activeCase.step3Error(isAr),
                            style = MaterialTheme.typography.bodySmall,
                            color = CrimsonRedFlag
                        )
                    }
                }
            }
        }

        if (sim.currentStep == 4) {
            item {
                MedicalSolidCard(borderColor = EmeraldSafe) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.EmojiEvents,
                            contentDescription = "Case Completed",
                            tint = EmeraldSafe,
                            modifier = Modifier.size(30.dp)
                        )
                        Column {
                            Text(
                                text = if (isAr) "تم إتقان الحالة السريرية • +${activeCase.masteryPoints} XP" else "CASE MASTERED • +${activeCase.masteryPoints} XP",
                                style = MaterialTheme.typography.labelMedium,
                                color = EmeraldSafe
                            )
                            Text(
                                text = if (isAr) "تم التحقق: ${activeCase.correctDiameterMm} × ${activeCase.correctLengthMm} mm" else "${activeCase.correctDiameterMm} x ${activeCase.correctLengthMm} mm Verified",
                                style = MaterialTheme.typography.titleMedium,
                                color = TextPrimary
                            )
                        }
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = activeCase.step3Success(isAr),
                        style = MaterialTheme.typography.bodyMedium,
                        color = TextSecondary
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    OutlinedButton(
                        onClick = { onSelectCase(activeCase.id) },
                        modifier = Modifier.fillMaxWidth().height(48.dp),
                        border = BorderStroke(1.dp, CyanPrimary)
                    ) {
                        Text(
                            text = if (isAr) "إعادة محاكاة الحالة" else "Replay Case Scenario",
                            color = CyanPrimary
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun CbctSimulationCanvas(
    clinicalCase: ClinicalCase,
    simState: SimulatorStepState,
    modifier: Modifier = Modifier
) {
    val isViolation = simState.selectedLengthMm > clinicalCase.maxSafeLengthMm ||
        simState.selectedDiameterMm > clinicalCase.availableWidthMm - 1.5f

    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height

        val gridCols = 16
        val gridRows = 10
        for (i in 1 until gridCols) {
            drawLine(
                color = Color(0xFF17253B),
                start = Offset(w * i / gridCols, 0f),
                end = Offset(w * i / gridCols, h),
                strokeWidth = 1f
            )
        }
        for (j in 1 until gridRows) {
            drawLine(
                color = Color(0xFF17253B),
                start = Offset(0f, h * j / gridRows),
                end = Offset(w, h * j / gridRows),
                strokeWidth = 1f
            )
        }

        val ridgeTop = h * 0.20f
        val ridgeBottom = h * 0.88f
        val ridgeWidthPx = (clinicalCase.availableWidthMm / 12f) * w * 0.65f
        val centerX = w * 0.50f

        drawRoundRect(
            color = Color(0xFF1E2D42),
            topLeft = Offset(centerX - ridgeWidthPx / 2f, ridgeTop),
            size = Size(ridgeWidthPx, ridgeBottom - ridgeTop),
            cornerRadius = CornerRadius(22f, 22f)
        )
        drawRoundRect(
            color = Color(0xFF64748B),
            topLeft = Offset(centerX - ridgeWidthPx / 2f, ridgeTop),
            size = Size(ridgeWidthPx, ridgeBottom - ridgeTop),
            cornerRadius = CornerRadius(22f, 22f),
            style = Stroke(width = 2.5f)
        )

        val vitalY = ridgeTop + (clinicalCase.availableHeightMm / 16f) * (h * 0.62f)
        drawCircle(
            color = if (isViolation) CrimsonRedFlag else AmberWarn,
            radius = 15f,
            center = Offset(centerX, vitalY)
        )
        val safeLineY = ridgeTop + (clinicalCase.maxSafeLengthMm / 16f) * (h * 0.62f)
        drawLine(
            color = EmeraldSafe,
            start = Offset(centerX - ridgeWidthPx * 0.7f, safeLineY),
            end = Offset(centerX + ridgeWidthPx * 0.7f, safeLineY),
            strokeWidth = 2f
        )

        val impW = (simState.selectedDiameterMm / 12f) * w * 0.65f
        val impH = (simState.selectedLengthMm / 16f) * (h * 0.62f)
        val impColor = if (isViolation) CrimsonRedFlag else CyanPrimary

        drawRoundRect(
            color = if (isViolation) CrimsonDarkBg else CyanDarkBg,
            topLeft = Offset(centerX - impW / 2f, ridgeTop + 2f),
            size = Size(impW, impH),
            cornerRadius = CornerRadius(10f, 10f)
        )
        drawRoundRect(
            color = impColor,
            topLeft = Offset(centerX - impW / 2f, ridgeTop + 2f),
            size = Size(impW, impH),
            cornerRadius = CornerRadius(10f, 10f),
            style = Stroke(width = 3f)
        )
    }
}
