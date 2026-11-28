package com.example

import com.example.data.model.CustomLessonBundle
import com.example.data.model.MainTab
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
}
