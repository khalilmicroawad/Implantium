package com.example.data.local

import com.example.data.model.*
import com.example.data.remote.*
import com.example.data.seed.ClinicalSeedData
import com.squareup.moshi.Moshi
import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory
import kotlinx.coroutines.async
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.flow.*

sealed class SupabaseSyncState {
    data object Idle : SupabaseSyncState()
    data object Syncing : SupabaseSyncState()
    data class Synced(val rowsLoaded: Int) : SupabaseSyncState()
    data class FallbackSeed(
        val missingKey: Boolean = false,
        val errorMessage: String? = null
    ) : SupabaseSyncState()
}

class ImplantRepository(
    private val dao: AppDao,
    private val api: SupabaseApiService = SupabaseClient.api
) {

    private val moshi: Moshi = Moshi.Builder()
        .addLast(KotlinJsonAdapterFactory())
        .build()

    private val lessonAdapter = moshi.adapter(Lesson::class.java)
    private val bundleAdapter = moshi.adapter(CustomLessonBundle::class.java).indent("  ")

    private val _syncState = MutableStateFlow<SupabaseSyncState>(SupabaseSyncState.Idle)
    val syncState: StateFlow<SupabaseSyncState> = _syncState.asStateFlow()

    private val _remoteLevels = MutableStateFlow(ClinicalSeedData.roadmapLevels)
    val levels: StateFlow<List<RoadmapLevel>> = _remoteLevels.asStateFlow()

    private val _remoteBaseLessons = MutableStateFlow(ClinicalSeedData.seedLessons)

    private val _remoteFlashcards = MutableStateFlow(ClinicalSeedData.instrumentFlashcards)
    val flashcards: StateFlow<List<InstrumentFlashcard>> = _remoteFlashcards.asStateFlow()

    private val _hasRemoteFlashcards = MutableStateFlow(false)
    val hasRemoteFlashcards: StateFlow<Boolean> = _hasRemoteFlashcards.asStateFlow()

    private val _remoteCases = MutableStateFlow(ClinicalSeedData.clinicalCases)
    val cases: StateFlow<List<ClinicalCase>> = _remoteCases.asStateFlow()

    private val _remoteChecklists = MutableStateFlow(ClinicalSeedData.checklistSections)
    val checklistSections: StateFlow<List<ChecklistSection>> = _remoteChecklists.asStateFlow()

    val lessonProgress: Flow<Map<String, LessonProgressEntity>> =
        dao.observeLessonProgress().map { list -> list.associateBy { it.lessonId } }

    val caseProgress: Flow<Map<String, CaseProgressEntity>> =
        dao.observeCaseProgress().map { list -> list.associateBy { it.caseId } }

    val checklistCheckedIds: Flow<Set<String>> =
        dao.observeChecklistStates().map { list ->
            list.filter { it.isChecked }.map { it.itemId }.toSet()
        }

    val allLessons: Flow<List<Lesson>> =
        combine(
            _remoteBaseLessons,
            dao.observeCustomLessons()
        ) { baseLessons, customEntities ->
            val customLessons = customEntities.mapNotNull { entity ->
                runCatching { lessonAdapter.fromJson(entity.jsonPayload) }.getOrNull()
            }
            val customById = customLessons.associateBy { it.id }
            val mergedBase = baseLessons.map { base ->
                customById[base.id] ?: base
            }
            val brandNewCustom = customLessons.filter { custom ->
                baseLessons.none { it.id == custom.id }
            }
            mergedBase + brandNewCustom
        }

    suspend fun syncFromSupabase(): Result<Int> {
        if (!SupabaseClient.isConfigured()) {
            _syncState.value = SupabaseSyncState.FallbackSeed(
                missingKey = true,
                errorMessage = "SUPABASE_ANON_KEY not set in Secrets panel"
            )
            return Result.success(0)
        }

        _syncState.value = SupabaseSyncState.Syncing

        return runCatching {
            coroutineScope {
                val levelsDeferred = async { runCatching { api.getLevels() } }
                val lessonsDeferred = async { runCatching { api.getLessons() } }
                val hotspotsDeferred = async { runCatching { api.getHotspots() } }
                val flashcardsDeferred = async { runCatching { api.getFlashcards() } }
                val quizzesDeferred = async { runCatching { api.getQuizzes() } }
                val casesDeferred = async { runCatching { api.getClinicalCases() } }
                val checklistsDeferred = async { runCatching { api.getChecklists() } }

                val levelsRes = levelsDeferred.await()
                val lessonsRes = lessonsDeferred.await()
                val hotspotsRes = hotspotsDeferred.await()
                val flashcardsRes = flashcardsDeferred.await()
                val quizzesRes = quizzesDeferred.await()
                val casesRes = casesDeferred.await()
                val checklistsRes = checklistsDeferred.await()

                val allFailed = listOf(
                    levelsRes,
                    lessonsRes,
                    hotspotsRes,
                    flashcardsRes,
                    quizzesRes,
                    casesRes,
                    checklistsRes
                ).all { it.isFailure }

                if (allFailed) {
                    val firstError = levelsRes.exceptionOrNull()
                        ?: lessonsRes.exceptionOrNull()
                        ?: Exception("Unable to reach Supabase")
                    throw firstError
                }

                val merged = SupabaseCurriculumMerger.mergeWithSeedFallback(
                    remoteLevels = levelsRes.getOrDefault(emptyList()),
                    remoteLessons = lessonsRes.getOrDefault(emptyList()),
                    remoteHotspots = hotspotsRes.getOrDefault(emptyList()),
                    remoteFlashcards = flashcardsRes.getOrDefault(emptyList()),
                    remoteQuizzes = quizzesRes.getOrDefault(emptyList()),
                    remoteCases = casesRes.getOrDefault(emptyList()),
                    remoteChecklists = checklistsRes.getOrDefault(emptyList())
                )

                _remoteLevels.value = merged.levels
                _remoteBaseLessons.value = merged.lessons
                _remoteFlashcards.value = merged.flashcards
                _hasRemoteFlashcards.value = merged.hasRemoteFlashcards
                _remoteCases.value = merged.cases
                _remoteChecklists.value = merged.checklists

                if (merged.remoteRowsLoaded > 0) {
                    _syncState.value = SupabaseSyncState.Synced(merged.remoteRowsLoaded)
                } else {
                    _syncState.value = SupabaseSyncState.FallbackSeed(
                        missingKey = false,
                        errorMessage = null
                    )
                }

                merged.remoteRowsLoaded
            }
        }.onFailure { err ->
            _syncState.value = SupabaseSyncState.FallbackSeed(
                missingKey = false,
                errorMessage = err.message
            )
        }
    }

    suspend fun testLevelsConnection(): Result<Int> {
        if (!SupabaseClient.isConfigured()) {
            return Result.failure(IllegalStateException("Missing SUPABASE_ANON_KEY in Secrets panel"))
        }
        return runCatching {
            val response = api.countLevels()
            if (!response.isSuccessful) {
                val rawError = runCatching { response.errorBody()?.string()?.trim() }.getOrNull()
                val msg = if (!rawError.isNullOrBlank()) rawError else "HTTP ${response.code()} ${response.message()}"
                throw IllegalStateException(msg)
            }
            val fallbackSize = response.body()?.size ?: 0
            SupabaseCurriculumMerger.parseContentRangeCount(
                contentRange = response.headers()["Content-Range"],
                fallbackSize = fallbackSize
            )
        }
    }

    suspend fun fetchLessonDetails(lessonId: String) {
        if (!SupabaseClient.isConfigured() || lessonId.isBlank()) return
        runCatching {
            coroutineScope {
                val filter = SupabaseClient.eqFilter(lessonId)
                val hotspotsDef = async { runCatching { api.getHotspotsByLesson(filter) } }
                val flashcardsDef = async { runCatching { api.getFlashcardsByLesson(filter) } }
                val quizzesDef = async { runCatching { api.getQuizzesByLesson(filter) } }

                val remoteHotspots = hotspotsDef.await().getOrDefault(emptyList())
                    .mapIndexed { idx, dto -> dto.toDomain(idx) }
                val remoteFlashcards = flashcardsDef.await().getOrDefault(emptyList())
                    .mapIndexed { idx, dto ->
                        val domain = dto.toDomain(idx)
                        if (domain.lessonId.isBlank()) domain.copy(lessonId = lessonId) else domain
                    }
                val remoteQuizzes = quizzesDef.await().getOrDefault(emptyList())
                    .mapIndexed { idx, dto -> dto.toDomain(idx) }

                if (remoteHotspots.isNotEmpty() || remoteQuizzes.isNotEmpty()) {
                    _remoteBaseLessons.update { lessons ->
                        lessons.map { current ->
                            if (current.id != lessonId) current
                            else current.copy(
                                hotspots = if (remoteHotspots.isNotEmpty()) remoteHotspots else current.hotspots,
                                quizQuestions = if (remoteQuizzes.isNotEmpty()) remoteQuizzes else current.quizQuestions
                            )
                        }
                    }
                }

                if (remoteFlashcards.isNotEmpty()) {
                    _remoteFlashcards.update { existing ->
                        val incomingById = remoteFlashcards.associateBy { it.id }
                        val updatedExisting = existing.map { incomingById[it.id] ?: it }
                        val existingIds = existing.map { it.id }.toSet()
                        updatedExisting + remoteFlashcards.filter { it.id !in existingIds }
                    }
                    _hasRemoteFlashcards.value = true
                }
            }
        }
    }

    suspend fun markLessonQuizCompleted(
        lessonId: String,
        levelNumber: Int,
        score: Int,
        totalQuestions: Int
    ) {
        dao.upsertLessonProgress(
            LessonProgressEntity(
                lessonId = lessonId,
                levelNumber = levelNumber,
                isCompleted = true,
                bestQuizScore = score,
                totalQuizQuestions = totalQuestions
            )
        )
    }

    suspend fun markCaseCompleted(caseId: String, points: Int) {
        dao.upsertCaseProgress(
            CaseProgressEntity(
                caseId = caseId,
                isCompleted = true,
                earnedPoints = points
            )
        )
    }

    suspend fun toggleChecklistItem(itemId: String, sectionId: String, checked: Boolean) {
        dao.upsertChecklistState(
            ChecklistStateEntity(
                itemId = itemId,
                sectionId = sectionId,
                isChecked = checked
            )
        )
    }

    suspend fun resetChecklistSection(sectionId: String) {
        dao.resetChecklistSection(sectionId)
    }

    suspend fun saveCustomLesson(lesson: Lesson): Result<Boolean> {
        val customLesson = lesson.copy(isCustom = true)
        val json = lessonAdapter.toJson(customLesson)
        dao.upsertCustomLesson(
            CustomLessonEntity(
                lessonId = customLesson.id,
                levelNumber = customLesson.levelNumber,
                jsonPayload = json
            )
        )

        if (!SupabaseClient.isConfigured()) {
            return Result.success(false)
        }

        return runCatching {
            val insertedRows = api.insertLesson(customLesson.toSupabaseInsertDto())
            val returnedLessonId = insertedRows.firstOrNull()?.id?.takeIf { it.isNotBlank() } ?: customLesson.id
            if (returnedLessonId != customLesson.id) {
                val syncedLesson = customLesson.copy(id = returnedLessonId)
                dao.deleteCustomLesson(customLesson.id)
                dao.upsertCustomLesson(
                    CustomLessonEntity(
                        lessonId = returnedLessonId,
                        levelNumber = syncedLesson.levelNumber,
                        jsonPayload = lessonAdapter.toJson(syncedLesson)
                    )
                )
            }
            if (customLesson.hotspots.isNotEmpty()) {
                api.insertHotspots(customLesson.hotspots.map { it.toSupabaseInsertDto(returnedLessonId) })
            }
            if (customLesson.quizQuestions.isNotEmpty()) {
                api.insertQuizzes(customLesson.quizQuestions.map { it.toSupabaseInsertDto(returnedLessonId) })
            }
            syncFromSupabase()
            true
        }
    }

    suspend fun updateCustomLesson(lesson: Lesson): Result<Boolean> {
        val customLesson = lesson.copy(isCustom = true)
        dao.upsertCustomLesson(
            CustomLessonEntity(
                lessonId = customLesson.id,
                levelNumber = customLesson.levelNumber,
                jsonPayload = lessonAdapter.toJson(customLesson)
            )
        )
        _remoteBaseLessons.update { list ->
            list.map { if (it.id == customLesson.id) customLesson else it }
        }

        if (!SupabaseClient.isConfigured()) {
            return Result.success(false)
        }

        return runCatching {
            val idFilter = SupabaseClient.eqFilter(customLesson.id)
            val updatedRows = api.updateLesson(idFilter, customLesson.toSupabaseInsertDto())
            if (updatedRows.isEmpty()) {
                api.insertLesson(customLesson.toSupabaseInsertDto())
            }
            val lessonFilter = SupabaseClient.eqFilter(customLesson.id)
            api.deleteHotspotsByLesson(lessonFilter)
            if (customLesson.hotspots.isNotEmpty()) {
                api.insertHotspots(customLesson.hotspots.map { it.toSupabaseInsertDto(customLesson.id) })
            }
            api.deleteQuizzesByLesson(lessonFilter)
            if (customLesson.quizQuestions.isNotEmpty()) {
                api.insertQuizzes(customLesson.quizQuestions.map { it.toSupabaseInsertDto(customLesson.id) })
            }
            true
        }
    }

    suspend fun saveHotspotToLesson(lesson: Lesson, hotspot: HotspotPin): Result<Boolean> {
        val updatedHotspots = lesson.hotspots + hotspot
        val updatedLesson = lesson.copy(hotspots = updatedHotspots)

        _remoteBaseLessons.update { list ->
            list.map { if (it.id == lesson.id) updatedLesson else it }
        }
        dao.upsertCustomLesson(
            CustomLessonEntity(
                lessonId = updatedLesson.id,
                levelNumber = updatedLesson.levelNumber,
                jsonPayload = lessonAdapter.toJson(updatedLesson)
            )
        )

        if (!SupabaseClient.isConfigured()) {
            return Result.success(false)
        }

        return runCatching {
            api.insertHotspots(listOf(hotspot.toSupabaseInsertDto(lesson.id)))
            true
        }
    }

    suspend fun deleteHotspotFromLesson(lesson: Lesson, hotspotId: String): Result<Boolean> {
        val updatedLesson = lesson.copy(
            hotspots = lesson.hotspots.filterNot { it.id == hotspotId }
        )
        _remoteBaseLessons.update { list ->
            list.map { if (it.id == lesson.id) updatedLesson else it }
        }
        dao.upsertCustomLesson(
            CustomLessonEntity(
                lessonId = updatedLesson.id,
                levelNumber = updatedLesson.levelNumber,
                jsonPayload = lessonAdapter.toJson(updatedLesson)
            )
        )

        if (!SupabaseClient.isConfigured()) {
            return Result.success(false)
        }

        return runCatching {
            val response = api.deleteHotspot(SupabaseClient.eqFilter(hotspotId))
            if (!response.isSuccessful) {
                error("HTTP ${response.code()}")
            }
            true
        }
    }

    suspend fun saveClinicalCase(clinicalCase: ClinicalCase): Result<Boolean> {
        _remoteCases.update { existing ->
            val filtered = existing.filterNot { it.id == clinicalCase.id }
            filtered + clinicalCase
        }

        if (!SupabaseClient.isConfigured()) {
            return Result.success(false)
        }

        return runCatching {
            api.insertClinicalCase(clinicalCase.toSupabaseInsertDto())
            true
        }
    }

    suspend fun updateClinicalCase(clinicalCase: ClinicalCase): Result<Boolean> {
        _remoteCases.update { existing ->
            existing.map { if (it.id == clinicalCase.id) clinicalCase else it }
        }

        if (!SupabaseClient.isConfigured()) {
            return Result.success(false)
        }

        return runCatching {
            val updated = api.updateClinicalCase(
                SupabaseClient.eqFilter(clinicalCase.id),
                clinicalCase.toSupabaseInsertDto()
            )
            if (updated.isEmpty()) {
                api.insertClinicalCase(clinicalCase.toSupabaseInsertDto())
            }
            true
        }
    }

    suspend fun deleteClinicalCase(caseId: String): Result<Boolean> {
        _remoteCases.update { existing ->
            val remaining = existing.filterNot { it.id == caseId }
            remaining.ifEmpty { ClinicalSeedData.clinicalCases }
        }

        if (!SupabaseClient.isConfigured()) {
            return Result.success(false)
        }

        return runCatching {
            val response = api.deleteClinicalCase(SupabaseClient.eqFilter(caseId))
            if (!response.isSuccessful) {
                error("HTTP ${response.code()}")
            }
            true
        }
    }

    suspend fun deleteCustomLesson(lessonId: String): Result<Boolean> {
        dao.deleteCustomLesson(lessonId)
        _remoteBaseLessons.update { list ->
            val remaining = list.filterNot { it.id == lessonId }
            remaining.ifEmpty { ClinicalSeedData.seedLessons }
        }

        if (!SupabaseClient.isConfigured()) {
            return Result.success(false)
        }

        return runCatching {
            val filter = SupabaseClient.eqFilter(lessonId)
            runCatching { api.deleteHotspotsByLesson(filter) }
            runCatching { api.deleteQuizzesByLesson(filter) }
            val response = api.deleteLesson(filter)
            if (!response.isSuccessful) {
                val rawError = runCatching { response.errorBody()?.string()?.trim() }.getOrNull()
                error(if (!rawError.isNullOrBlank()) rawError else "HTTP ${response.code()} ${response.message()}")
            }
            syncFromSupabase()
            true
        }
    }

    fun exportLessonsToJson(lessons: List<Lesson>): String {
        val bundle = CustomLessonBundle(version = 1, lessons = lessons)
        return bundleAdapter.toJson(bundle)
    }

    suspend fun importLessonsFromJson(rawJson: String): Result<Int> = runCatching {
        val trimmed = rawJson.trim()
        val parsedLessons = if (trimmed.startsWith("{")) {
            val bundle = bundleAdapter.fromJson(trimmed)
                ?: lessonAdapter.fromJson(trimmed)?.let { CustomLessonBundle(lessons = listOf(it)) }
                ?: error("Invalid JSON format")
            bundle.lessons
        } else {
            error("Expected JSON object containing 'lessons' array or a single lesson object")
        }
        parsedLessons.forEach { lesson ->
            saveCustomLesson(lesson.copy(isCustom = true))
        }
        parsedLessons.size
    }
}
