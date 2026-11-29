package com.example

import com.example.data.model.CustomLessonBundle
import com.example.data.model.MainTab
import com.example.data.remote.*
import com.example.data.seed.ClinicalSeedData
import com.squareup.moshi.Moshi
import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory
import org.junit.Assert.*
import org.junit.Test

class ExampleUnitTest {

  @Test
  fun `seed curriculum matches evidence-based implantology requirements and Arabic localization`() {
    assertEquals(6, ClinicalSeedData.roadmapLevels.size)
    assertEquals(6, ClinicalSeedData.seedLessons.size)
    assertEquals(6, ClinicalSeedData.instrumentFlashcards.size)
    assertEquals(3, ClinicalSeedData.clinicalCases.size)
    assertEquals(3, ClinicalSeedData.checklistSections.size)
    assertEquals(5, ClinicalSeedData.troubleshootingGuides.size)

    assertEquals("خارطة التعلم", MainTab.ROADMAP.label(true))
    assertEquals("Roadmap", MainTab.ROADMAP.label(false))
    assertTrue(ClinicalSeedData.seedLessons.all { it.localizedTitle(true).isNotBlank() })
  }

  @Test
  fun `case 1 mandibular molar enforces 2mm IAN safety margin in both languages`() {
    val case1 = ClinicalSeedData.clinicalCases.first { it.id == "case_mandibular_molar" }
    assertTrue(13.0f > case1.maxSafeLengthMm)
    assertTrue(case1.correctLengthMm <= case1.maxSafeLengthMm)
    assertEquals(2.0f, case1.safetyDistanceToVitalMm, 0.01f)
    assertTrue(case1.oversizedAlert(true).contains("IAN"))
    assertTrue(case1.oversizedAlert(false).contains("IAN"))
  }

  @Test
  fun `moshi serializes and deserializes bilingual custom lesson bundle cleanly`() {
    val moshi = Moshi.Builder().addLast(KotlinJsonAdapterFactory()).build()
    val adapter = moshi.adapter(CustomLessonBundle::class.java)
    val bundle = CustomLessonBundle(version = 1, lessons = ClinicalSeedData.seedLessons.take(2))
    val json = adapter.toJson(bundle)
    val parsed = adapter.fromJson(json)

    assertNotNull(parsed)
    assertEquals(2, parsed?.lessons?.size)
    assertEquals(ClinicalSeedData.seedLessons.first().titleAr, parsed?.lessons?.first()?.titleAr)
  }

  @Test
  fun `empty supabase tables fall back completely to local seed curriculum`() {
    val merged = SupabaseCurriculumMerger.mergeWithSeedFallback(
      remoteLevels = emptyList(),
      remoteLessons = emptyList(),
      remoteHotspots = emptyList(),
      remoteFlashcards = emptyList(),
      remoteQuizzes = emptyList(),
      remoteCases = emptyList(),
      remoteChecklists = emptyList()
    )

    assertEquals(0, merged.remoteRowsLoaded)
    assertEquals(ClinicalSeedData.roadmapLevels.size, merged.levels.size)
    assertEquals(ClinicalSeedData.seedLessons.size, merged.lessons.size)
    assertEquals(ClinicalSeedData.instrumentFlashcards.size, merged.flashcards.size)
    assertEquals(ClinicalSeedData.clinicalCases.size, merged.cases.size)
    assertEquals(ClinicalSeedData.checklistSections.size, merged.checklists.size)
  }

  @Test
  fun `supabase curriculum merger sorts levels and joins hotspots quizzes and checklists`() {
    val merged = SupabaseCurriculumMerger.mergeWithSeedFallback(
      remoteLevels = listOf(
        SupabaseLevelDto(levelNumber = 2, titleEn = "Drills", titleAr = "المثاقب"),
        SupabaseLevelDto(levelNumber = 1, titleEn = "Anatomy", titleAr = "التشريح")
      ),
      remoteLessons = listOf(
        SupabaseLessonDto(id = "l_supa_1", levelNumber = 1, title = "IAN Mapping", titleAr = "مسار العصب")
      ),
      remoteHotspots = listOf(
        SupabaseHotspotDto(id = "hs_1", lessonId = "l_supa_1", xPercent = 0.4f, yPercent = 0.6f, label = "Mental Foramen", isCriticalZone = true)
      ),
      remoteFlashcards = listOf(
        SupabaseFlashcardDto(id = "fc_1", nameEn = "Pilot 2.0", nameAr = "مثقاب 2.0", diameterLabel = "2.0 mm")
      ),
      remoteQuizzes = listOf(
        SupabaseQuizDto(id = "q_1", lessonId = "l_supa_1", question = "Min IAN clearance?", options = listOf("1mm", "2mm"), correctIndex = 1)
      ),
      remoteCases = listOf(
        SupabaseCaseDto(id = "c_1", titleEn = "Posterior Molar #46", boneDensity = "D2", availableHeightMm = 13.0f)
      ),
      remoteChecklists = listOf(
        SupabaseChecklistDto(sectionId = "pre_op", sectionTitleEn = "Pre-Op", itemId = "item_1", titleEn = "CBCT Check", sortOrder = 1)
      )
    )

    assertEquals(2, merged.levels.size)
    assertEquals(1, merged.levels.first().levelNumber)
    assertEquals(2, merged.levels.last().levelNumber)
    assertEquals(1, merged.lessons.size)
    assertEquals(1, merged.lessons.first().hotspots.size)
    assertEquals("Mental Foramen", merged.lessons.first().hotspots.first().label)
    assertEquals(1, merged.lessons.first().quizQuestions.size)
    assertEquals(1, merged.flashcards.size)
    assertEquals(1, merged.cases.size)
    assertEquals(1, merged.checklists.size)
    assertEquals("Pre-Op", merged.checklists.first().titleEn)
  }

  @Test
  fun `domain models convert cleanly to supabase insert payloads`() {
    val sampleLesson = ClinicalSeedData.seedLessons.first()
    val lessonInsert = sampleLesson.toSupabaseInsertDto()
    assertEquals(sampleLesson.id, lessonInsert.id)
    assertEquals(sampleLesson.levelNumber, lessonInsert.levelNumber)

    val hotspotInsert = sampleLesson.hotspots.first().toSupabaseInsertDto(sampleLesson.id)
    assertEquals(sampleLesson.id, hotspotInsert.lessonId)

    val caseInsert = ClinicalSeedData.clinicalCases.first().toSupabaseInsertDto()
    assertEquals("case_mandibular_molar", caseInsert.id)

    assertEquals("https://mvzyhmxcokuogcvwbfmv.supabase.co/rest/v1/", SupabaseClient.baseUrl())
    assertEquals("eq.lesson_1_anatomy", SupabaseClient.eqFilter("lesson_1_anatomy"))
  }

  @Test
  fun `lessons and checklists sort by order_index and flashcards map anatomy vs instruments`() {
    val merged = SupabaseCurriculumMerger.mergeWithSeedFallback(
      remoteLevels = listOf(SupabaseLevelDto(levelNumber = 1, titleEn = "Anatomy")),
      remoteLessons = listOf(
        SupabaseLessonDto(id = "l_2", levelNumber = 1, title = "Second", orderIndex = 2),
        SupabaseLessonDto(id = "l_1", levelNumber = 1, title = "First", orderIndex = 1)
      ),
      remoteHotspots = emptyList(),
      remoteFlashcards = listOf(
        SupabaseFlashcardDto(id = "fc_anat", nameEn = "IAN Canal", type = "anatomy", lessonId = "l_1"),
        SupabaseFlashcardDto(id = "fc_inst", nameEn = "Pilot Drill", type = "instruments", lessonId = "l_2")
      ),
      remoteQuizzes = emptyList(),
      remoteCases = emptyList(),
      remoteChecklists = listOf(
        SupabaseChecklistDto(sectionId = "intra_op", sectionTitleEn = "Intra-Op", itemId = "c2", titleEn = "Torque", orderIndex = 2),
        SupabaseChecklistDto(sectionId = "pre_op", sectionTitleEn = "Pre-Op", itemId = "c1", titleEn = "CBCT", orderIndex = 1)
      )
    )

    assertEquals(listOf("l_1", "l_2"), merged.lessons.map { it.id })
    assertTrue(merged.hasRemoteFlashcards)
    assertEquals(com.example.data.model.AtlasCategory.LANDMARK, merged.flashcards[0].atlasType)
    assertEquals("l_1", merged.flashcards[0].lessonId)
    assertEquals(com.example.data.model.AtlasCategory.INSTRUMENT, merged.flashcards[1].atlasType)
    assertEquals("l_2", merged.flashcards[1].lessonId)
    assertEquals(listOf("pre_op", "intra_op"), merged.checklists.map { it.id })

    assertEquals(6, SupabaseCurriculumMerger.parseContentRangeCount("0-5/6", 0))
    assertEquals(0, SupabaseCurriculumMerger.parseContentRangeCount("*/0", 2))
    assertEquals(4, SupabaseCurriculumMerger.parseContentRangeCount(null, 4))
  }
}
