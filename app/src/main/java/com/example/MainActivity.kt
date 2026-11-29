package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.FactCheck
import androidx.compose.material.icons.automirrored.rounded.FactCheck
import androidx.compose.material.icons.outlined.*
import androidx.compose.material.icons.rounded.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.data.model.MainTab
import com.example.ui.components.PocketProtocolSheet
import com.example.ui.screens.*
import com.example.ui.theme.*
import com.example.ui.viewmodel.ImplantViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ImplantProApp()
        }
    }
}

@Composable
fun ImplantProApp(
    viewModel: ImplantViewModel = viewModel()
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    val layoutDirection = if (state.isArabic) LayoutDirection.Rtl else LayoutDirection.Ltr

    ImplantProTheme(isArabic = state.isArabic) {
        CompositionLocalProvider(LocalLayoutDirection provides layoutDirection) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(SlateDeep)
            ) {
                val activeLesson = state.activeLesson
                if (activeLesson != null) {
                    LessonViewerScreen(
                        lesson = activeLesson,
                        allFlashcards = state.flashcards,
                        isArabic = state.isArabic,
                        isCompleted = state.lessonProgress[activeLesson.id]?.isCompleted == true,
                        onBack = viewModel::closeLesson,
                        onOpenPocketProtocol = { viewModel.openPocketProtocol(it) },
                        onSubmitQuiz = viewModel::submitLessonQuiz,
                        modifier = Modifier.windowInsetsPadding(WindowInsets.safeDrawing)
                    )
                } else {
                    Scaffold(
                        modifier = Modifier.fillMaxSize(),
                        containerColor = SlateDeep,
                        contentWindowInsets = WindowInsets.safeDrawing,
                        topBar = {
                            ImplantTopHeader(
                                isArabic = state.isArabic,
                                onToggleLanguage = viewModel::toggleLanguage,
                                onOpenAdmin = viewModel::requestAdminAccess
                            )
                        },
                        bottomBar = {
                            ImplantBottomNavBar(
                                currentTab = state.currentTab,
                                isArabic = state.isArabic,
                                onSelectTab = viewModel::selectTab
                            )
                        }
                    ) { innerPadding ->
                        Column(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(innerPadding)
                        ) {
                            AnimatedVisibility(visible = state.statusBanner != null) {
                                state.statusBanner?.let { msg ->
                                    Surface(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(horizontal = 16.dp, vertical = 6.dp),
                                        shape = RoundedCornerShape(12.dp),
                                        color = EmeraldDarkBg,
                                        border = BorderStroke(1.dp, EmeraldSafe)
                                    ) {
                                        Row(
                                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                                            horizontalArrangement = Arrangement.SpaceBetween,
                                            verticalAlignment = Alignment.CenterVertically
                                        ) {
                                            Text(
                                                text = msg,
                                                style = MaterialTheme.typography.bodySmall,
                                                color = EmeraldSafe,
                                                modifier = Modifier.weight(1f)
                                            )
                                            IconButton(
                                                onClick = viewModel::clearStatusBanner,
                                                modifier = Modifier.size(32.dp)
                                            ) {
                                                Icon(Icons.Rounded.Close, contentDescription = "Dismiss", tint = EmeraldSafe, modifier = Modifier.size(16.dp))
                                            }
                                        }
                                    }
                                }
                            }

                            // Lazy-mount ONLY the currently active tab; unmount inactive tabs immediately
                            key(state.currentTab) {
                                when (state.currentTab) {
                                    MainTab.ROADMAP -> RoadmapScreen(
                                        state = state,
                                        onOpenLesson = viewModel::openLesson,
                                        onToggleFreeStudy = viewModel::toggleFreeStudyMode,
                                        onRefreshSync = viewModel::refreshSupabaseSync
                                    )

                                    MainTab.ATLAS -> VisualAtlasScreen(
                                        state = state,
                                        onSetFilter = viewModel::setAtlasFilter,
                                        onToggleLayer = viewModel::toggleAtlasLayer,
                                        onSelectStructure = viewModel::selectAtlasStructure
                                    )

                                    MainTab.SIMULATOR -> CaseSimulatorScreen(
                                        state = state,
                                        onSelectCase = viewModel::selectCase,
                                        onSelectStep1 = viewModel::selectSimulatorStep1,
                                        onAdvanceStep = viewModel::advanceSimulatorToStep,
                                        onSetDimensions = viewModel::setSimulatorDimensions,
                                        onVerifyDimensions = viewModel::verifySimulatorDimensions,
                                        onSelectStep3 = viewModel::selectSimulatorStep3
                                    )

                                    MainTab.CHECKLISTS -> ChecklistsScreen(
                                        state = state,
                                        onSelectSection = viewModel::selectChecklistSection,
                                        onToggleItem = viewModel::toggleChecklistItem,
                                        onResetSection = viewModel::resetChecklistSection
                                    )
                                }
                            }
                        }
                    }
                }

                state.showPocketProtocolForLesson?.let { lesson ->
                    PocketProtocolSheet(
                        protocol = lesson.pocketProtocol,
                        isArabic = state.isArabic,
                        onDismiss = { viewModel.openPocketProtocol(null) }
                    )
                }

                if (state.showAdminPinDialog) {
                    AdminPinDialog(
                        isArabic = state.isArabic,
                        onDismiss = viewModel::dismissAdminPinDialog,
                        onVerifyPin = viewModel::verifyAdminPin
                    )
                }

                if (state.showAdminBuilder) {
                    AdminBuilderModal(
                        isArabic = state.isArabic,
                        syncState = state.syncState,
                        adminConnectionState = state.adminConnectionState,
                        existingLessons = state.lessons,
                        existingCases = state.cases,
                        onClose = viewModel::closeAdminBuilder,
                        onTestConnection = viewModel::testAdminSupabaseConnection,
                        onRefreshSync = viewModel::refreshSupabaseSync,
                        onSaveLesson = viewModel::saveCustomLesson,
                        onUpdateLesson = viewModel::updateCustomLesson,
                        onSaveHotspot = viewModel::saveStandaloneHotspot,
                        onDeleteHotspot = viewModel::deleteStandaloneHotspot,
                        onSaveClinicalCase = viewModel::saveClinicalCase,
                        onUpdateClinicalCase = viewModel::updateClinicalCase,
                        onDeleteClinicalCase = viewModel::deleteClinicalCase,
                        onDeleteCustomLesson = viewModel::deleteCustomLesson,
                        onExportJson = viewModel::exportAllLessonsJson,
                        onImportJson = viewModel::importLessonsJson
                    )
                }
            }
        }
    }
}

@Composable
private fun ImplantTopHeader(
    isArabic: Boolean,
    onToggleLanguage: () -> Unit,
    onOpenAdmin: () -> Unit
) {
    Surface(
        color = SlateMid,
        border = BorderStroke(1.dp, CardBorder),
        modifier = Modifier.windowInsetsPadding(WindowInsets.statusBars)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            // Start side (Right in RTL): App Title & Clinical Subtitle
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(36.dp)
                        .clip(CircleShape)
                        .background(CyanDarkBg),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Biotech,
                        contentDescription = "ImplantPro logo",
                        tint = CyanPrimary,
                        modifier = Modifier.size(20.dp)
                    )
                }
                Column {
                    Text(
                        text = "ImplantPro",
                        style = MaterialTheme.typography.titleLarge,
                        color = TextPrimary,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = if (isArabic) "المرجع الجراحي لأطباء الأسنان" else "Dental Surgeons Reference",
                        style = MaterialTheme.typography.labelSmall,
                        color = CyanPrimary
                    )
                }
            }

            // End side (Left in RTL): Language Toggle (عربي / EN) + Admin Lock Icon
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                OutlinedButton(
                    onClick = onToggleLanguage,
                    contentPadding = PaddingValues(horizontal = 12.dp, vertical = 0.dp),
                    modifier = Modifier
                        .defaultMinSize(minHeight = 40.dp)
                        .testTag("language_toggle_button"),
                    shape = RoundedCornerShape(50),
                    border = BorderStroke(1.dp, CyanPrimary),
                    colors = ButtonDefaults.outlinedButtonColors(
                        containerColor = CyanDarkBg,
                        contentColor = CyanPrimary
                    )
                ) {
                    Text(
                        text = if (isArabic) "عربي / EN" else "EN / عربي",
                        style = MaterialTheme.typography.labelLarge,
                        fontWeight = FontWeight.Bold
                    )
                }

                IconButton(
                    onClick = onOpenAdmin,
                    modifier = Modifier
                        .size(48.dp)
                        .testTag("admin_lock_button")
                ) {
                    Icon(
                        imageVector = Icons.Outlined.Lock,
                        contentDescription = "Admin Content Builder",
                        tint = TextSecondary,
                        modifier = Modifier.size(20.dp)
                    )
                }
            }
        }
    }
}

@Composable
private fun ImplantBottomNavBar(
    currentTab: MainTab,
    isArabic: Boolean,
    onSelectTab: (MainTab) -> Unit
) {
    NavigationBar(
        containerColor = SlateMid,
        contentColor = TextPrimary,
        tonalElevation = 0.dp,
        windowInsets = WindowInsets.navigationBars
    ) {
        MainTab.entries.forEach { tab ->
            val selected = tab == currentTab
            val (selectedIcon, unselectedIcon) = tabIcons(tab)
            NavigationBarItem(
                selected = selected,
                onClick = { onSelectTab(tab) },
                modifier = Modifier.testTag("nav_tab_${tab.name}"),
                icon = {
                    Icon(
                        imageVector = if (selected) selectedIcon else unselectedIcon,
                        contentDescription = tab.label(isArabic)
                    )
                },
                label = {
                    Text(
                        text = tab.label(isArabic),
                        style = MaterialTheme.typography.labelSmall,
                        maxLines = 1
                    )
                },
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = CyanPrimary,
                    selectedTextColor = CyanPrimary,
                    indicatorColor = CyanDarkBg,
                    unselectedIconColor = TextSecondary,
                    unselectedTextColor = TextSecondary
                )
            )
        }
    }
}

private fun tabIcons(tab: MainTab): Pair<ImageVector, ImageVector> = when (tab) {
    MainTab.ROADMAP -> Icons.Rounded.Route to Icons.Outlined.Route
    MainTab.ATLAS -> Icons.Rounded.Layers to Icons.Outlined.Layers
    MainTab.SIMULATOR -> Icons.Rounded.Science to Icons.Outlined.Science
    MainTab.CHECKLISTS -> Icons.AutoMirrored.Rounded.FactCheck to Icons.AutoMirrored.Outlined.FactCheck
}
