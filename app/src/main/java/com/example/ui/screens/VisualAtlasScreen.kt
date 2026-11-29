package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Layers
import androidx.compose.material.icons.rounded.Search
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
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.IntSize
import androidx.compose.ui.unit.dp
import com.example.data.model.AtlasCategory
import com.example.data.model.AtlasLayer
import com.example.data.model.AtlasStructure
import com.example.data.seed.ClinicalSeedData
import com.example.ui.components.MedicalSolidCard
import com.example.ui.components.MetricPill
import com.example.ui.theme.*
import com.example.ui.viewmodel.ImplantUiState
import kotlin.math.roundToInt

@Composable
fun VisualAtlasScreen(
    state: ImplantUiState,
    onSetFilter: (AtlasCategory) -> Unit,
    onToggleLayer: (AtlasLayer) -> Unit,
    onSelectStructure: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val isAr = state.isArabic
    var searchQuery by remember { mutableStateOf("") }
    var diagramSize by remember { mutableStateOf(IntSize.Zero) }
    val density = LocalDensity.current

    val filteredStructures = remember(state.atlasFilter, searchQuery, state.hasRemoteFlashcards) {
        if (state.hasRemoteFlashcards) {
            emptyList()
        } else {
            ClinicalSeedData.atlasStructures.filter { item ->
                val matchesCat = state.atlasFilter == AtlasCategory.ALL || item.category == state.atlasFilter
                val matchesQuery = searchQuery.isBlank() ||
                    item.nameEn.contains(searchQuery, ignoreCase = true) ||
                    item.nameAr.contains(searchQuery, ignoreCase = true) ||
                    item.regionEn.contains(searchQuery, ignoreCase = true) ||
                    item.regionAr.contains(searchQuery, ignoreCase = true)
                matchesCat && matchesQuery
            }
        }
    }

    val filteredFlashcards = remember(state.flashcards, state.atlasFilter, searchQuery) {
        state.flashcards.filter { card ->
            val matchesCat = state.atlasFilter == AtlasCategory.ALL || card.atlasType == state.atlasFilter
            val matchesQuery = searchQuery.isBlank() ||
                card.nameEn.contains(searchQuery, ignoreCase = true) ||
                card.nameAr.contains(searchQuery, ignoreCase = true) ||
                card.categoryEn.contains(searchQuery, ignoreCase = true) ||
                card.categoryAr.contains(searchQuery, ignoreCase = true) ||
                card.clinicalUsageEn.contains(searchQuery, ignoreCase = true) ||
                card.clinicalUsageAr.contains(searchQuery, ignoreCase = true)
            matchesCat && matchesQuery
        }
    }

    val selectedStructure: AtlasStructure? = remember(state.selectedAtlasStructureId) {
        ClinicalSeedData.atlasStructures.firstOrNull { it.id == state.selectedAtlasStructureId }
    }

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp),
        contentPadding = PaddingValues(top = 12.dp, bottom = 28.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            Text(
                text = if (isAr) "الأطلس التشريحي والأدوات الجراحية" else "Visual Clinical Atlas",
                style = MaterialTheme.typography.headlineSmall,
                color = TextPrimary
            )
            Spacer(modifier = Modifier.height(8.dp))
            OutlinedTextField(
                value = searchQuery,
                onValueChange = { searchQuery = it },
                placeholder = {
                    Text(
                        text = if (isAr) "ابحث: IAN، الجيب الفكي، المثاقب..." else "Search IAN, sinus, drills, pins...",
                        color = TextMuted
                    )
                },
                leadingIcon = {
                    Icon(Icons.Rounded.Search, contentDescription = "Search atlas", tint = CyanPrimary)
                },
                singleLine = true,
                shape = RoundedCornerShape(14.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedContainerColor = SlateSurface,
                    unfocusedContainerColor = SlateSurface,
                    focusedBorderColor = CyanPrimary,
                    unfocusedBorderColor = CardBorder,
                    focusedTextColor = TextPrimary,
                    unfocusedTextColor = TextPrimary
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("atlas_search_input")
            )
        }

        item {
            MedicalSolidCard(borderColor = CardCyanBorder) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Icon(Icons.Rounded.Layers, contentDescription = "Anatomical Layers", tint = CyanPrimary)
                    Text(
                        text = if (isAr) "مخطط الفكين متعدد الطبقات (Layers)" else "Layered Jaw Diagram",
                        style = MaterialTheme.typography.titleMedium,
                        color = TextPrimary
                    )
                }
                Spacer(modifier = Modifier.height(8.dp))

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    AtlasLayer.entries.forEach { layer ->
                        val active = state.enabledAtlasLayers.contains(layer)
                        FilterChip(
                            selected = active,
                            onClick = { onToggleLayer(layer) },
                            label = { Text(layer.label(isAr), style = MaterialTheme.typography.labelLarge) },
                            modifier = Modifier.testTag("atlas_layer_${layer.name}"),
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = CyanDarkBg,
                                selectedLabelColor = CyanPrimary,
                                containerColor = SlateDeep,
                                labelColor = TextSecondary
                            ),
                            border = FilterChipDefaults.filterChipBorder(
                                enabled = true,
                                selected = active,
                                borderColor = CardBorder,
                                selectedBorderColor = CyanPrimary
                            )
                        )
                    }
                }

                Spacer(modifier = Modifier.height(10.dp))

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .aspectRatio(16f / 11f)
                        .clip(RoundedCornerShape(12.dp))
                        .background(SlateDeep)
                        .border(1.dp, CardBorder, RoundedCornerShape(12.dp))
                        .onSizeChanged { diagramSize = it }
                ) {
                    Canvas(modifier = Modifier.fillMaxSize()) {
                        val w = size.width
                        val h = size.height

                        for (i in 1..10) {
                            drawLine(
                                color = Color(0xFF17253B),
                                start = Offset(w * i / 10f, 0f),
                                end = Offset(w * i / 10f, h),
                                strokeWidth = 1f
                            )
                            drawLine(
                                color = Color(0xFF17253B),
                                start = Offset(0f, h * i / 10f),
                                end = Offset(w, h * i / 10f),
                                strokeWidth = 1f
                            )
                        }

                        if (state.enabledAtlasLayers.contains(AtlasLayer.CORTICAL_BONE)) {
                            drawRoundRect(
                                color = Color(0xFF233044),
                                topLeft = Offset(w * 0.14f, h * 0.10f),
                                size = Size(w * 0.72f, h * 0.28f),
                                cornerRadius = CornerRadius(28f, 28f)
                            )
                            drawRoundRect(
                                color = Color(0xFF64748B),
                                topLeft = Offset(w * 0.14f, h * 0.10f),
                                size = Size(w * 0.72f, h * 0.28f),
                                cornerRadius = CornerRadius(28f, 28f),
                                style = Stroke(width = 2.5f)
                            )
                            drawRoundRect(
                                color = Color(0xFF19304D),
                                topLeft = Offset(w * 0.14f, h * 0.44f),
                                size = Size(w * 0.72f, h * 0.42f),
                                cornerRadius = CornerRadius(32f, 32f)
                            )
                            drawRoundRect(
                                color = CyanDeep,
                                topLeft = Offset(w * 0.14f, h * 0.44f),
                                size = Size(w * 0.72f, h * 0.42f),
                                cornerRadius = CornerRadius(32f, 32f),
                                style = Stroke(width = 2.5f)
                            )
                        }

                        if (state.enabledAtlasLayers.contains(AtlasLayer.MAXILLARY_SINUS)) {
                            val sinusLeft = Path().apply {
                                moveTo(w * 0.50f, h * 0.15f)
                                quadraticTo(w * 0.65f, h * 0.34f, w * 0.80f, h * 0.15f)
                                close()
                            }
                            drawPath(sinusLeft, color = Color(0xFF2F281A))
                            drawPath(sinusLeft, color = AmberWarn, style = Stroke(width = 3f))
                        }

                        if (state.enabledAtlasLayers.contains(AtlasLayer.NERVES_ARTERIES)) {
                            val ianPath = Path().apply {
                                moveTo(w * 0.82f, h * 0.56f)
                                quadraticTo(w * 0.62f, h * 0.69f, w * 0.36f, h * 0.63f)
                            }
                            drawPath(ianPath, color = AmberWarn, style = Stroke(width = 7f))
                            drawCircle(color = CrimsonRedFlag, radius = 10f, center = Offset(w * 0.36f, h * 0.63f))
                            drawLine(
                                color = CrimsonRedFlag,
                                start = Offset(w * 0.18f, h * 0.76f),
                                end = Offset(w * 0.32f, h * 0.70f),
                                strokeWidth = 5f
                            )
                        }

                        if (state.enabledAtlasLayers.contains(AtlasLayer.IMPLANT_ZONES)) {
                            drawRoundRect(
                                color = EmeraldDarkBg,
                                topLeft = Offset(w * 0.53f, h * 0.42f),
                                size = Size(w * 0.06f, h * 0.18f),
                                cornerRadius = CornerRadius(10f, 10f)
                            )
                            drawRoundRect(
                                color = EmeraldSafe,
                                topLeft = Offset(w * 0.53f, h * 0.42f),
                                size = Size(w * 0.06f, h * 0.18f),
                                cornerRadius = CornerRadius(10f, 10f),
                                style = Stroke(width = 2.5f)
                            )
                            drawRoundRect(
                                color = CyanDarkBg,
                                topLeft = Offset(w * 0.28f, h * 0.22f),
                                size = Size(w * 0.05f, h * 0.16f),
                                cornerRadius = CornerRadius(10f, 10f)
                            )
                            drawRoundRect(
                                color = CyanPrimary,
                                topLeft = Offset(w * 0.28f, h * 0.22f),
                                size = Size(w * 0.05f, h * 0.16f),
                                cornerRadius = CornerRadius(10f, 10f),
                                style = Stroke(width = 2f)
                            )
                        }
                    }

                    if (diagramSize.width > 0 && diagramSize.height > 0) {
                        val halfPx = with(density) { 24.dp.roundToPx() }
                        ClinicalSeedData.atlasStructures
                            .filter { it.category == AtlasCategory.LANDMARK && state.enabledAtlasLayers.contains(it.layer) }
                            .forEach { struct ->
                                val isSelected = struct.id == state.selectedAtlasStructureId
                                val pinColor = if (struct.isCriticalWarning) CrimsonRedFlag else EmeraldSafe
                                val px = (struct.coordX * diagramSize.width).roundToInt() - halfPx
                                val py = (struct.coordY * diagramSize.height).roundToInt() - halfPx
                                Box(
                                    modifier = Modifier
                                        .offset { IntOffset(px, py) }
                                        .size(48.dp)
                                        .clickable { onSelectStructure(struct.id) }
                                        .testTag("atlas_pin_${struct.id}"),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Box(
                                        modifier = Modifier
                                            .size(if (isSelected) 22.dp else 16.dp)
                                            .clip(CircleShape)
                                            .background(pinColor)
                                            .border(2.dp, Color.White, CircleShape)
                                    )
                                }
                            }
                    }
                }

                selectedStructure?.let { struct ->
                    Spacer(modifier = Modifier.height(10.dp))
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp),
                        color = SlateDeep,
                        border = BorderStroke(
                            1.dp,
                            if (struct.isCriticalWarning) CrimsonRedFlag else CardCyanBorder
                        )
                    ) {
                        Column(modifier = Modifier.padding(12.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = struct.name(isAr),
                                    style = MaterialTheme.typography.titleSmall,
                                    color = TextPrimary,
                                    fontWeight = FontWeight.Bold,
                                    modifier = Modifier.weight(1f)
                                )
                                MetricPill(
                                    text = struct.safetyDistance(isAr),
                                    accentColor = if (struct.isCriticalWarning) CrimsonRedFlag else EmeraldSafe
                                )
                            }
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = struct.clinicalSpecs(isAr),
                                style = MaterialTheme.typography.bodySmall,
                                color = TextSecondary
                            )
                        }
                    }
                }
            }
        }

        item {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                AtlasCategory.entries.forEach { cat ->
                    val selected = state.atlasFilter == cat
                    FilterChip(
                        selected = selected,
                        onClick = { onSetFilter(cat) },
                        label = { Text(cat.label(isAr), style = MaterialTheme.typography.labelLarge) },
                        modifier = Modifier.testTag("atlas_filter_${cat.name}"),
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

        items(filteredStructures, key = { it.id }) { item ->
            val isSelected = item.id == state.selectedAtlasStructureId
            MedicalSolidCard(
                borderColor = when {
                    isSelected -> CyanPrimary
                    item.isCriticalWarning -> CrimsonRedFlag
                    else -> CardBorder
                },
                onClick = { onSelectStructure(item.id) },
                modifier = Modifier.testTag("atlas_card_${item.id}")
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "${item.category.label(isAr)} • ${item.region(isAr)}",
                            style = MaterialTheme.typography.labelSmall,
                            color = if (item.isCriticalWarning) CrimsonRedFlag else CyanPrimary
                        )
                        Text(
                            text = item.name(isAr),
                            style = MaterialTheme.typography.titleMedium,
                            color = TextPrimary
                        )
                    }
                    MetricPill(
                        text = item.safetyDistance(isAr),
                        accentColor = if (item.isCriticalWarning) CrimsonRedFlag else EmeraldSafe
                    )
                }
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = item.clinicalSpecs(isAr),
                    style = MaterialTheme.typography.bodyMedium,
                    color = TextSecondary
                )
            }
        }

        items(filteredFlashcards, key = { "fc_${it.id}" }) { card ->
            val bandColor = Color(card.colorBandHex)
            MedicalSolidCard(
                borderColor = if (card.atlasType == AtlasCategory.LANDMARK) CrimsonRedFlag else CardBorder,
                modifier = Modifier.testTag("atlas_flashcard_${card.id}")
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "${card.atlasType.label(isAr)} • ${card.category(isAr)}",
                            style = MaterialTheme.typography.labelSmall,
                            color = bandColor
                        )
                        Text(
                            text = card.name(isAr),
                            style = MaterialTheme.typography.titleMedium,
                            color = TextPrimary
                        )
                    }
                    MetricPill(
                        text = card.diameterLabel,
                        accentColor = bandColor
                    )
                }
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = card.clinicalUsage(isAr),
                    style = MaterialTheme.typography.bodyMedium,
                    color = TextSecondary
                )
                Spacer(modifier = Modifier.height(8.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    MetricPill(text = card.rpmRule, accentColor = CyanPrimary)
                    MetricPill(text = card.torqueRule(isAr), accentColor = EmeraldSafe)
                }
            }
        }
    }
}
