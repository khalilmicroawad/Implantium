package com.example.data.local

import com.example.data.model.CustomLessonBundle
import com.example.data.model.Lesson
import com.example.data.seed.ClinicalSeedData
import com.squareup.moshi.Moshi
import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class ImplantRepository(private val dao: AppDao) {

    private val moshi: Moshi = Moshi.Builder()
        .addLast(KotlinJsonAdapterFactory())
        .build()

    private val lessonAdapter = moshi.adapter(Lesson::class.java)
    private val bundleAdapter = moshi.adapter(CustomLessonBundle::class.java).indent("  ")

    val lessonProgress: Flow<Map<String, LessonProgressEntity>> =
        dao.observeLessonProgress().map { list -> list.associateBy { it.lessonId } }

    val caseProgress: Flow<Map<String, CaseProgressEntity>> =
        dao.observeCaseProgress().map { list -> list.associateBy { it.caseId } }

    val checklistCheckedIds: Flow<Set<String>> =
        dao.observeChecklistStates().map { list ->
            list.filter { it.isChecked }.map { it.itemId }.toSet()
        }

    val allLessons: Flow<List<Lesson>> =
        dao.observeCustomLessons().map { customEntities ->
            val customLessons = customEntities.mapNotNull { entity ->
                runCatching { lessonAdapter.fromJson(entity.jsonPayload) }.getOrNull()
            }
            val customById = customLessons.associateBy { it.id }
            val mergedSeeds = ClinicalSeedData.seedLessons.map { seed ->
                customById[seed.id] ?: seed
            }
            val brandNewCustom = customLessons.filter { custom ->
                ClinicalSeedData.seedLessons.none { it.id == custom.id }
            }
            mergedSeeds + brandNewCustom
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

    suspend fun saveCustomLesson(lesson: Lesson) {
        val json = lessonAdapter.toJson(lesson.copy(isCustom = true))
        dao.upsertCustomLesson(
            CustomLessonEntity(
                lessonId = lesson.id,
                levelNumber = lesson.levelNumber,
                jsonPayload = json
            )
        )
    }

    suspend fun deleteCustomLesson(lessonId: String) {
        dao.deleteCustomLesson(lessonId)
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
