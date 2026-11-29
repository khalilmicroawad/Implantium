package com.example.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.local.*
import com.example.data.model.*
import com.example.data.seed.ClinicalSeedData
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

sealed class AdminConnectionState {
    data object Idle : AdminConnectionState()
    data object Checking : AdminConnectionState()
    data class Connected(val levelCount: Int) : AdminConnectionState()
    data class Error(val message: String) : AdminConnectionState()
}

data class SimulatorStepState(
    val caseId: String = ClinicalSeedData.clinicalCases.first().id,
    val currentStep: Int = 1,
    val step1SelectedIdx: Int? = null,
    val step1Passed: Boolean = false,
    val selectedDiameterMm: Float = 4.1f,
    val selectedLengthMm: Float = 10.0f,
    val step2Checked: Boolean = false,
    val step2Passed: Boolean = false,
    val step2Feedback: String? = null,
    val step2IsRedAlert: Boolean = false,
    val step3SelectedIdx: Int? = null,
    val step3Passed: Boolean = false
)

data class ImplantUiState(
    val currentTab: MainTab = MainTab.ROADMAP,
    val isArabic: Boolean = true,
    val freeStudyMode: Boolean = false,
    val levels: List<RoadmapLevel> = ClinicalSeedData.roadmapLevels,
    val lessons: List<Lesson> = ClinicalSeedData.seedLessons,
    val flashcards: List<InstrumentFlashcard> = ClinicalSeedData.instrumentFlashcards,
    val hasRemoteFlashcards: Boolean = false,
    val lessonProgress: Map<String, LessonProgressEntity> = emptyMap(),
    val activeLessonId: String? = null,
    val showPocketProtocolForLesson: Lesson? = null,
    val showAdminPinDialog: Boolean = false,
    val showAdminBuilder: Boolean = false,
    val isAdminAuthenticated: Boolean = false,
    val syncState: SupabaseSyncState = SupabaseSyncState.Idle,
    val adminConnectionState: AdminConnectionState = AdminConnectionState.Idle,
    // Atlas
    val atlasFilter: AtlasCategory = AtlasCategory.ALL,
    val enabledAtlasLayers: Set<AtlasLayer> = AtlasLayer.entries.toSet(),
    val selectedAtlasStructureId: String? = ClinicalSeedData.atlasStructures.first().id,
    // Simulator
    val cases: List<ClinicalCase> = ClinicalSeedData.clinicalCases,
    val caseProgress: Map<String, CaseProgressEntity> = emptyMap(),
    val simulatorState: SimulatorStepState = SimulatorStepState(),
    // Checklists
    val checklistSections: List<ChecklistSection> = ClinicalSeedData.checklistSections,
    val selectedChecklistSectionId: String = ClinicalSeedData.checklistSections.first().id,
    val checkedItemIds: Set<String> = emptySet(),
    val troubleshootingGuides: List<TroubleshootingGuide> = ClinicalSeedData.troubleshootingGuides,
    // Status banner
    val statusBanner: String? = null
) {
    val activeLesson: Lesson?
        get() = lessons.firstOrNull { it.id == activeLessonId }

    val totalMasteryPoints: Int
        get() {
            val lessonPts = lessonProgress.values.sumOf { if (it.isCompleted) 100 + (it.bestQuizScore * 25) else 0 }
            val casePts = caseProgress.values.sumOf { it.earnedPoints }
            return lessonPts + casePts
        }

    fun isLevelUnlocked(levelNumber: Int): Boolean {
        if (freeStudyMode || levelNumber <= 3) return true
        val prevLevelLessons = lessons.filter { it.levelNumber == levelNumber - 1 }
        if (prevLevelLessons.isEmpty()) return true
        return prevLevelLessons.any { lessonProgress[it.id]?.isCompleted == true }
    }

    fun levelProgressFraction(levelNumber: Int): Float {
        val levelLessons = lessons.filter { it.levelNumber == levelNumber }
        if (levelLessons.isEmpty()) return 0f
        val done = levelLessons.count { lessonProgress[it.id]?.isCompleted == true }
        return done.toFloat() / levelLessons.size.toFloat()
    }
}

class ImplantViewModel(application: Application) : AndroidViewModel(application) {

    private val repository = ImplantRepository(AppDatabase.getInstance(application).appDao())

    private val _uiState = MutableStateFlow(ImplantUiState())
    val uiState: StateFlow<ImplantUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            combine(
                repository.allLessons,
                repository.lessonProgress,
                repository.caseProgress,
                repository.checklistCheckedIds
            ) { lessons, lProgress, cProgress, checkedIds ->
                Quad(lessons, lProgress, cProgress, checkedIds)
            }.collect { (lessons, lProgress, cProgress, checkedIds) ->
                _uiState.update { state ->
                    state.copy(
                        lessons = lessons,
                        lessonProgress = lProgress,
                        caseProgress = cProgress,
                        checkedItemIds = checkedIds
                    )
                }
            }
        }

        viewModelScope.launch {
            combine(
                repository.levels,
                repository.flashcards,
                repository.cases,
                repository.checklistSections,
                repository.syncState
            ) { levels, flashcards, cases, checklists, syncState ->
                RemoteBundle(levels, flashcards, cases, checklists, syncState)
            }.collect { remote ->
                _uiState.update { state ->
                    val validCaseId = if (remote.cases.any { it.id == state.simulatorState.caseId }) {
                        state.simulatorState.caseId
                    } else {
                        remote.cases.firstOrNull()?.id ?: state.simulatorState.caseId
                    }
                    val validSectionId = if (remote.checklists.any { it.id == state.selectedChecklistSectionId }) {
                        state.selectedChecklistSectionId
                    } else {
                        remote.checklists.firstOrNull()?.id ?: state.selectedChecklistSectionId
                    }
                    state.copy(
                        levels = remote.levels,
                        flashcards = remote.flashcards,
                        cases = remote.cases,
                        checklistSections = remote.checklists,
                        syncState = remote.syncState,
                        selectedChecklistSectionId = validSectionId,
                        simulatorState = if (validCaseId != state.simulatorState.caseId) {
                            SimulatorStepState(caseId = validCaseId)
                        } else {
                            state.simulatorState
                        }
                    )
                }
            }
        }

        viewModelScope.launch {
            repository.hasRemoteFlashcards.collect { hasRemote ->
                _uiState.update { it.copy(hasRemoteFlashcards = hasRemote) }
            }
        }

        refreshSupabaseSync()
    }

    fun refreshSupabaseSync() {
        viewModelScope.launch {
            repository.syncFromSupabase()
        }
    }

    fun testAdminSupabaseConnection() {
        _uiState.update { it.copy(adminConnectionState = AdminConnectionState.Checking) }
        viewModelScope.launch {
            val res = repository.testLevelsConnection()
            _uiState.update { state ->
                state.copy(
                    adminConnectionState = res.fold(
                        onSuccess = { count -> AdminConnectionState.Connected(count) },
                        onFailure = { err ->
                            AdminConnectionState.Error(err.message ?: "Unable to connect to Supabase")
                        }
                    )
                )
            }
        }
    }

    fun selectTab(tab: MainTab) {
        _uiState.update { it.copy(currentTab = tab, activeLessonId = null) }
    }

    fun toggleLanguage() {
        _uiState.update { it.copy(isArabic = !it.isArabic) }
    }

    fun toggleFreeStudyMode(enabled: Boolean) {
        _uiState.update { it.copy(freeStudyMode = enabled) }
    }

    fun openLesson(lessonId: String) {
        _uiState.update { it.copy(activeLessonId = lessonId) }
        viewModelScope.launch {
            repository.fetchLessonDetails(lessonId)
        }
    }

    fun closeLesson() {
        _uiState.update { it.copy(activeLessonId = null, showPocketProtocolForLesson = null) }
    }

    fun openPocketProtocol(lesson: Lesson?) {
        _uiState.update { it.copy(showPocketProtocolForLesson = lesson) }
    }

    fun submitLessonQuiz(lesson: Lesson, score: Int) {
        viewModelScope.launch {
            repository.markLessonQuizCompleted(
                lessonId = lesson.id,
                levelNumber = lesson.levelNumber,
                score = score,
                totalQuestions = lesson.quizQuestions.size
            )
        }
    }

    // Visual Atlas actions
    fun setAtlasFilter(category: AtlasCategory) {
        _uiState.update { it.copy(atlasFilter = category) }
    }

    fun toggleAtlasLayer(layer: AtlasLayer) {
        _uiState.update { state ->
            val updated = state.enabledAtlasLayers.toMutableSet()
            if (updated.contains(layer)) {
                if (updated.size > 1) updated.remove(layer)
            } else {
                updated.add(layer)
            }
            state.copy(enabledAtlasLayers = updated)
        }
    }

    fun selectAtlasStructure(id: String) {
        _uiState.update { it.copy(selectedAtlasStructureId = id) }
    }

    // Simulator actions
    fun selectCase(caseId: String) {
        val c = _uiState.value.cases.firstOrNull { it.id == caseId } ?: return
        _uiState.update {
            it.copy(
                simulatorState = SimulatorStepState(
                    caseId = c.id,
                    selectedDiameterMm = c.diameterOptionsMm.getOrNull(1) ?: c.diameterOptionsMm.first(),
                    selectedLengthMm = c.lengthOptionsMm.getOrNull(1) ?: c.lengthOptionsMm.first()
                )
            )
        }
    }

    fun selectSimulatorStep1(optionIdx: Int) {
        val currentCase = _uiState.value.cases.firstOrNull { it.id == _uiState.value.simulatorState.caseId } ?: return
        val passed = optionIdx == currentCase.step1CorrectIdx
        _uiState.update { state ->
            state.copy(
                simulatorState = state.simulatorState.copy(
                    step1SelectedIdx = optionIdx,
                    step1Passed = passed
                )
            )
        }
    }

    fun advanceSimulatorToStep(step: Int) {
        _uiState.update { state ->
            state.copy(simulatorState = state.simulatorState.copy(currentStep = step))
        }
    }

    fun setSimulatorDimensions(diameterMm: Float? = null, lengthMm: Float? = null) {
        _uiState.update { state ->
            val sim = state.simulatorState
            state.copy(
                simulatorState = sim.copy(
                    selectedDiameterMm = diameterMm ?: sim.selectedDiameterMm,
                    selectedLengthMm = lengthMm ?: sim.selectedLengthMm,
                    step2Checked = false,
                    step2Passed = false,
                    step2Feedback = null,
                    step2IsRedAlert = false
                )
            )
        }
    }

    fun verifySimulatorDimensions() {
        val state = _uiState.value
        val c = state.cases.firstOrNull { it.id == state.simulatorState.caseId } ?: return
        val d = state.simulatorState.selectedDiameterMm
        val l = state.simulatorState.selectedLengthMm
        val isAr = state.isArabic

        val isOverLength = l > c.maxSafeLengthMm
        val isTooWide = d > c.availableWidthMm - 1.5f
        val isExactMatch = (d == c.correctDiameterMm && l == c.correctLengthMm)

        val (passed, isAlert, msg) = when {
            isOverLength || isTooWide -> Triple(false, true, c.oversizedAlert(isAr))
            isExactMatch -> Triple(
                true,
                false,
                if (isAr) {
                    "تم التحقق من الأبعاد المثلى (${d} × ${l} mm): تحترم مسافة الأمان (${c.safetyDistanceToVitalMm} mm) عن ${c.vitalStructure(true)} وتُبقي جدراناً عظمية ≥ 1.5 mm."
                } else {
                    "Optimal Dimensions Verified (${d} x ${l} mm): Respects ${c.safetyDistanceToVitalMm} mm clearance from ${c.vitalStructure(false)} and preserves >= 1.5 mm cortical walls."
                }
            )
            else -> Triple(false, false, c.undersizedNote(isAr))
        }

        _uiState.update {
            it.copy(
                simulatorState = it.simulatorState.copy(
                    step2Checked = true,
                    step2Passed = passed,
                    step2Feedback = msg,
                    step2IsRedAlert = isAlert
                )
            )
        }
    }

    fun selectSimulatorStep3(optionIdx: Int) {
        val state = _uiState.value
        val c = state.cases.firstOrNull { it.id == state.simulatorState.caseId } ?: return
        val passed = optionIdx == c.step3CorrectIdx
        _uiState.update {
            it.copy(
                simulatorState = it.simulatorState.copy(
                    step3SelectedIdx = optionIdx,
                    step3Passed = passed,
                    currentStep = if (passed) 4 else 3
                )
            )
        }
        if (passed) {
            viewModelScope.launch {
                repository.markCaseCompleted(c.id, c.masteryPoints)
            }
        }
    }

    // Checklists
    fun selectChecklistSection(sectionId: String) {
        _uiState.update { it.copy(selectedChecklistSectionId = sectionId) }
    }

    fun toggleChecklistItem(itemId: String, sectionId: String) {
        val currentlyChecked = _uiState.value.checkedItemIds.contains(itemId)
        viewModelScope.launch {
            repository.toggleChecklistItem(itemId, sectionId, !currentlyChecked)
        }
    }

    fun resetChecklistSection(sectionId: String) {
        viewModelScope.launch {
            repository.resetChecklistSection(sectionId)
        }
    }

    // Admin Content Builder
    fun requestAdminAccess() {
        if (_uiState.value.isAdminAuthenticated) {
            _uiState.update { it.copy(showAdminBuilder = true) }
        } else {
            _uiState.update { it.copy(showAdminPinDialog = true) }
        }
    }

    fun dismissAdminPinDialog() {
        _uiState.update { it.copy(showAdminPinDialog = false) }
    }

    fun verifyAdminPin(pin: String): Boolean {
        return if (pin == "1234") {
            _uiState.update {
                it.copy(
                    isAdminAuthenticated = true,
                    showAdminPinDialog = false,
                    showAdminBuilder = true
                )
            }
            true
        } else {
            false
        }
    }

    fun closeAdminBuilder() {
        _uiState.update { it.copy(showAdminBuilder = false) }
    }

    fun saveCustomLesson(lesson: Lesson) {
        viewModelScope.launch {
            val res = repository.saveCustomLesson(lesson)
            val isAr = _uiState.value.isArabic
            val banner = res.fold(
                onSuccess = { syncedRemote ->
                    if (syncedRemote) {
                        if (isAr) "تم نشر '${lesson.localizedTitle(true)}' وحفظه في Supabase بنجاح"
                        else "Published '${lesson.title}' & synced to Supabase"
                    } else {
                        if (isAr) "تم حفظ '${lesson.localizedTitle(true)}' محلياً (أضف SUPABASE_ANON_KEY للمزامنة)"
                        else "Saved '${lesson.title}' locally (set SUPABASE_ANON_KEY for cloud sync)"
                    }
                },
                onFailure = { err ->
                    if (isAr) "حُفظ محلياً؛ تعذر الإرسال إلى Supabase: ${err.message}"
                    else "Saved locally; Supabase insert failed: ${err.message}"
                }
            )
            _uiState.update {
                it.copy(
                    showAdminBuilder = false,
                    statusBanner = banner
                )
            }
        }
    }

    fun updateCustomLesson(lesson: Lesson) {
        viewModelScope.launch {
            val res = repository.updateCustomLesson(lesson)
            val isAr = _uiState.value.isArabic
            val banner = res.fold(
                onSuccess = { syncedRemote ->
                    if (syncedRemote) {
                        if (isAr) "تم تحديث '${lesson.localizedTitle(true)}' في Supabase بنجاح"
                        else "Updated '${lesson.title}' in Supabase"
                    } else {
                        if (isAr) "تم تحديث '${lesson.localizedTitle(true)}' محلياً"
                        else "Updated '${lesson.title}' locally"
                    }
                },
                onFailure = { err ->
                    if (isAr) "حُفظ التعديل محلياً؛ خطأ Supabase: ${err.message}"
                    else "Updated locally; Supabase error: ${err.message}"
                }
            )
            _uiState.update {
                it.copy(
                    showAdminBuilder = false,
                    statusBanner = banner
                )
            }
        }
    }

    fun saveStandaloneHotspot(lessonId: String, hotspot: HotspotPin, onComplete: (String) -> Unit) {
        val targetLesson = _uiState.value.lessons.firstOrNull { it.id == lessonId } ?: return
        viewModelScope.launch {
            val res = repository.saveHotspotToLesson(targetLesson, hotspot)
            val isAr = _uiState.value.isArabic
            val msg = res.fold(
                onSuccess = { syncedRemote ->
                    if (syncedRemote) {
                        if (isAr) "تم إدراج المعلم التشريحي في Supabase وربطه بالدرس."
                        else "Inserted hotspot into Supabase (lesson_hotspots)."
                    } else {
                        if (isAr) "تم حفظ المعلم محلياً (أضف SUPABASE_ANON_KEY للمزامنة)."
                        else "Saved hotspot locally (set SUPABASE_ANON_KEY for cloud sync)."
                    }
                },
                onFailure = { err ->
                    if (isAr) "حُفظ محلياً؛ خطأ Supabase: ${err.message}"
                    else "Saved locally; Supabase error: ${err.message}"
                }
            )
            _uiState.update { it.copy(statusBanner = msg) }
            onComplete(msg)
        }
    }

    fun deleteStandaloneHotspot(lessonId: String, hotspotId: String, onComplete: (String) -> Unit) {
        val targetLesson = _uiState.value.lessons.firstOrNull { it.id == lessonId } ?: return
        viewModelScope.launch {
            val res = repository.deleteHotspotFromLesson(targetLesson, hotspotId)
            val isAr = _uiState.value.isArabic
            val msg = res.fold(
                onSuccess = { syncedRemote ->
                    if (syncedRemote) {
                        if (isAr) "تم حذف المعلم التشريحي من Supabase."
                        else "Deleted hotspot from Supabase."
                    } else {
                        if (isAr) "تم حذف المعلم محلياً."
                        else "Deleted hotspot locally."
                    }
                },
                onFailure = { err ->
                    if (isAr) "حُذف محلياً؛ خطأ Supabase: ${err.message}"
                    else "Deleted locally; Supabase error: ${err.message}"
                }
            )
            _uiState.update { it.copy(statusBanner = msg) }
            onComplete(msg)
        }
    }

    fun saveClinicalCase(clinicalCase: ClinicalCase) {
        viewModelScope.launch {
            val res = repository.saveClinicalCase(clinicalCase)
            val isAr = _uiState.value.isArabic
            val banner = res.fold(
                onSuccess = { syncedRemote ->
                    if (syncedRemote) {
                        if (isAr) "تم حفظ الحالة السريرية وإدراجها في Supabase (clinical_cases)."
                        else "Saved & inserted clinical case into Supabase."
                    } else {
                        if (isAr) "تمت إضافة الحالة محلياً (أضف SUPABASE_ANON_KEY للمزامنة)."
                        else "Added clinical case locally (set SUPABASE_ANON_KEY for cloud sync)."
                    }
                },
                onFailure = { err ->
                    if (isAr) "أُضيفت محلياً؛ خطأ Supabase: ${err.message}"
                    else "Added locally; Supabase error: ${err.message}"
                }
            )
            _uiState.update {
                it.copy(
                    showAdminBuilder = false,
                    simulatorState = SimulatorStepState(
                        caseId = clinicalCase.id,
                        selectedDiameterMm = clinicalCase.diameterOptionsMm.getOrNull(1) ?: clinicalCase.diameterOptionsMm.first(),
                        selectedLengthMm = clinicalCase.lengthOptionsMm.getOrNull(1) ?: clinicalCase.lengthOptionsMm.first()
                    ),
                    statusBanner = banner
                )
            }
        }
    }

    fun updateClinicalCase(clinicalCase: ClinicalCase) {
        viewModelScope.launch {
            val res = repository.updateClinicalCase(clinicalCase)
            val isAr = _uiState.value.isArabic
            val banner = res.fold(
                onSuccess = { syncedRemote ->
                    if (syncedRemote) {
                        if (isAr) "تم تحديث الحالة السريرية في Supabase."
                        else "Updated clinical case in Supabase."
                    } else {
                        if (isAr) "تم تحديث الحالة محلياً."
                        else "Updated clinical case locally."
                    }
                },
                onFailure = { err ->
                    if (isAr) "حُدثت محلياً؛ خطأ Supabase: ${err.message}"
                    else "Updated locally; Supabase error: ${err.message}"
                }
            )
            _uiState.update {
                it.copy(
                    showAdminBuilder = false,
                    statusBanner = banner
                )
            }
        }
    }

    fun deleteClinicalCase(caseId: String) {
        viewModelScope.launch {
            val res = repository.deleteClinicalCase(caseId)
            val isAr = _uiState.value.isArabic
            val banner = res.fold(
                onSuccess = { syncedRemote ->
                    if (syncedRemote) {
                        if (isAr) "تم حذف الحالة السريرية من Supabase."
                        else "Deleted clinical case from Supabase."
                    } else {
                        if (isAr) "تم حذف الحالة محلياً."
                        else "Deleted clinical case locally."
                    }
                },
                onFailure = { err ->
                    if (isAr) "حُذفت محلياً؛ خطأ Supabase: ${err.message}"
                    else "Deleted locally; Supabase error: ${err.message}"
                }
            )
            _uiState.update { it.copy(statusBanner = banner) }
        }
    }

    fun deleteCustomLesson(lessonId: String) {
        viewModelScope.launch {
            val res = repository.deleteCustomLesson(lessonId)
            val isAr = _uiState.value.isArabic
            val banner = res.fold(
                onSuccess = { syncedRemote ->
                    if (syncedRemote) {
                        if (isAr) "تم حذف الدرس من Supabase" else "Deleted lesson from Supabase"
                    } else {
                        if (isAr) "تم حذف الدرس المخصص محلياً" else "Deleted custom lesson locally"
                    }
                },
                onFailure = { err ->
                    if (isAr) "حُذف محلياً؛ خطأ Supabase: ${err.message}"
                    else "Deleted locally; Supabase error: ${err.message}"
                }
            )
            _uiState.update { it.copy(statusBanner = banner) }
        }
    }

    fun exportAllLessonsJson(): String {
        return repository.exportLessonsToJson(_uiState.value.lessons)
    }

    fun importLessonsJson(rawJson: String, onResult: (Result<Int>) -> Unit) {
        viewModelScope.launch {
            val res = repository.importLessonsFromJson(rawJson)
            onResult(res)
            val isAr = _uiState.value.isArabic
            res.onSuccess { count ->
                _uiState.update {
                    it.copy(
                        statusBanner = if (isAr) "تم استيراد $count درس بنجاح"
                        else "Imported $count lesson(s) successfully"
                    )
                }
            }
        }
    }

    fun clearStatusBanner() {
        _uiState.update { it.copy(statusBanner = null) }
    }

    private data class Quad<A, B, C, D>(val first: A, val second: B, val third: C, val fourth: D)

    private data class RemoteBundle(
        val levels: List<RoadmapLevel>,
        val flashcards: List<InstrumentFlashcard>,
        val cases: List<ClinicalCase>,
        val checklists: List<ChecklistSection>,
        val syncState: SupabaseSyncState
    )
}
