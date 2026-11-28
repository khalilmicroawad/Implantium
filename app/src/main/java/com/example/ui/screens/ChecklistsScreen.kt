package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import com.example.ui.components.MedicalSolidCard
import com.example.ui.components.MetricPill
import com.example.ui.theme.*
import com.example.ui.viewmodel.ImplantUiState

@Composable
fun ChecklistsScreen(
    state: ImplantUiState,
    onSelectSection: (String) -> Unit,
    onToggleItem: (String, String) -> Unit,
    onResetSection: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val isAr = state.isArabic
    val activeSection = state.checklistSections.firstOrNull { it.id == state.selectedChecklistSectionId }
        ?: state.checklistSections.first()
    val checkedInSection = activeSection.items.count { state.checkedItemIds.contains(it.id) }
    var expandedGuideId by remember { mutableStateOf<String?>(state.troubleshootingGuides.first().id) }

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp),
        contentPadding = PaddingValues(top = 12.dp, bottom = 32.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            Text(
                text = if (isAr) "قوائم التحقق الجراحية والطوارئ" else "Surgical Checklists & Rescue",
                style = MaterialTheme.typography.headlineSmall,
                color = TextPrimary
            )
            Text(
                text = if (isAr) "بروتوكولات التجهيز والتعامل مع المضاعفات الحرجة" else "Chairside verification protocols & emergency troubleshooting",
                style = MaterialTheme.typography.bodySmall,
                color = TextSecondary
            )
        }

        item {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                state.checklistSections.forEach { section ->
                    val selected = section.id == activeSection.id
                    FilterChip(
                        selected = selected,
                        onClick = { onSelectSection(section.id) },
                        label = { Text(section.title(isAr), style = MaterialTheme.typography.labelLarge) },
                        modifier = Modifier.testTag("checklist_tab_${section.id}"),
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = CyanPrimary,
                            selectedLabelColor = SlateDeep,
                            containerColor = SlateSurface,
                            labelColor = TextSecondary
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
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = activeSection.title(isAr),
                            style = MaterialTheme.typography.titleMedium,
                            color = TextPrimary,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = if (isAr) {
                                "تم التحقق من $checkedInSection من ${activeSection.items.size} • ${activeSection.subtitle(true)}"
                            } else {
                                "$checkedInSection of ${activeSection.items.size} verified • ${activeSection.subtitle(false)}"
                            },
                            style = MaterialTheme.typography.bodySmall,
                            color = TextSecondary
                        )
                    }
                    TextButton(
                        onClick = { onResetSection(activeSection.id) },
                        modifier = Modifier.testTag("checklist_reset_button")
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.RestartAlt,
                            contentDescription = "Reset checklist",
                            tint = CyanPrimary,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(if (isAr) "إعادة ضبط" else "Reset", color = CyanPrimary)
                    }
                }
                Spacer(modifier = Modifier.height(8.dp))
                LinearProgressIndicator(
                    progress = {
                        if (activeSection.items.isEmpty()) 0f
                        else checkedInSection.toFloat() / activeSection.items.size.toFloat()
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(7.dp)
                        .clip(RoundedCornerShape(50)),
                    color = if (checkedInSection == activeSection.items.size) EmeraldSafe else CyanPrimary,
                    trackColor = SlateDeep
                )
            }
        }

        items(activeSection.items, key = { it.id }) { item ->
            val checked = state.checkedItemIds.contains(item.id)
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .defaultMinSize(minHeight = 60.dp)
                    .clip(RoundedCornerShape(16.dp))
                    .clickable { onToggleItem(item.id, activeSection.id) }
                    .testTag("checklist_item_${item.id}"),
                shape = RoundedCornerShape(16.dp),
                color = if (checked) EmeraldDarkBg else CardSolidBg,
                border = BorderStroke(1.dp, if (checked) EmeraldSafe else CardBorder)
            ) {
                Row(
                    modifier = Modifier.padding(14.dp),
                    verticalAlignment = Alignment.Top,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Icon(
                        imageVector = if (checked) Icons.Rounded.CheckBox else Icons.Rounded.CheckBoxOutlineBlank,
                        contentDescription = if (checked) "Checked" else "Unchecked",
                        tint = if (checked) EmeraldSafe else CyanPrimary,
                        modifier = Modifier.size(24.dp)
                    )
                    Column(modifier = Modifier.weight(1f)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = item.title(isAr),
                                style = MaterialTheme.typography.titleSmall,
                                color = if (checked) TextSecondary else TextPrimary,
                                textDecoration = if (checked) TextDecoration.LineThrough else TextDecoration.None,
                                modifier = Modifier.weight(1f)
                            )
                            if (item.metricBadge.isNotBlank()) {
                                Spacer(modifier = Modifier.width(6.dp))
                                MetricPill(
                                    text = item.metricBadge,
                                    accentColor = if (checked) EmeraldSafe else CyanPrimary
                                )
                            }
                        }
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = item.detail(isAr),
                            style = MaterialTheme.typography.bodySmall,
                            color = TextSecondary
                        )
                    }
                }
            }
        }

        item {
            Spacer(modifier = Modifier.height(6.dp))
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Icon(
                    imageVector = Icons.Rounded.Emergency,
                    contentDescription = "Emergency Troubleshooting",
                    tint = CrimsonRedFlag
                )
                Text(
                    text = if (isAr) "دليل الطوارئ الجراحية (ماذا لو...؟)" else "\"What If...?\" Emergency Troubleshooting",
                    style = MaterialTheme.typography.titleLarge,
                    color = TextPrimary,
                    fontWeight = FontWeight.Bold
                )
            }
        }

        items(state.troubleshootingGuides, key = { it.id }) { guide ->
            val expanded = expandedGuideId == guide.id
            val badgeColor = if (guide.isCritical) CrimsonRedFlag else AmberWarn
            MedicalSolidCard(
                borderColor = badgeColor,
                onClick = { expandedGuideId = if (expanded) null else guide.id },
                modifier = Modifier.testTag("troubleshoot_${guide.id}")
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        MetricPill(text = guide.urgency(isAr), accentColor = badgeColor)
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = guide.scenario(isAr),
                            style = MaterialTheme.typography.titleSmall,
                            color = TextPrimary,
                            fontWeight = FontWeight.Bold
                        )
                    }
                    Icon(
                        imageVector = if (expanded) Icons.Rounded.ExpandLess else Icons.Rounded.ExpandMore,
                        contentDescription = "Toggle guide",
                        tint = TextSecondary
                    )
                }

                AnimatedVisibility(visible = expanded) {
                    Column(
                        modifier = Modifier.padding(top = 10.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Surface(
                            shape = RoundedCornerShape(10.dp),
                            color = CrimsonDarkBg,
                            border = BorderStroke(1.dp, CrimsonRedFlag)
                        ) {
                            Text(
                                text = if (isAr) "إجراء فوري: ${guide.immediateAction(true)}" else "IMMEDIATE: ${guide.immediateAction(false)}",
                                style = MaterialTheme.typography.bodySmall,
                                color = TextPrimary,
                                fontWeight = FontWeight.SemiBold,
                                modifier = Modifier.padding(10.dp)
                            )
                        }
                        guide.stepByStep(isAr).forEach { step ->
                            Text(
                                text = step,
                                style = MaterialTheme.typography.bodySmall,
                                color = TextPrimary
                            )
                        }
                        Text(
                            text = if (isAr) "الوقاية: ${guide.preventionRule(true)}" else "Prevention: ${guide.preventionRule(false)}",
                            style = MaterialTheme.typography.labelLarge,
                            color = EmeraldSafe
                        )
                    }
                }
            }
        }
    }
}
