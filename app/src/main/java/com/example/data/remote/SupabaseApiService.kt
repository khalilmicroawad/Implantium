package com.example.data.remote

import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.Headers
import retrofit2.http.PATCH
import retrofit2.http.POST
import retrofit2.http.Query

interface SupabaseApiService {

    // ==================== READ ====================

    @Headers("Prefer: count=exact")
    @GET("implant_levels?select=id")
    suspend fun countLevels(): Response<List<SupabaseLevelDto>>

    @GET("implant_levels?select=*&order=level_number.asc")
    suspend fun getLevels(): List<SupabaseLevelDto>

    @GET("implant_lessons?select=*&order=order_index.asc")
    suspend fun getLessons(): List<SupabaseLessonDto>

    @GET("lesson_hotspots?select=*")
    suspend fun getHotspots(): List<SupabaseHotspotDto>

    @GET("lesson_hotspots?select=*")
    suspend fun getHotspotsByLesson(@Query("lesson_id") lessonIdFilter: String): List<SupabaseHotspotDto>

    @GET("implant_flashcards?select=*")
    suspend fun getFlashcards(): List<SupabaseFlashcardDto>

    @GET("implant_flashcards?select=*")
    suspend fun getFlashcardsByLesson(@Query("lesson_id") lessonIdFilter: String): List<SupabaseFlashcardDto>

    @GET("lesson_quizzes?select=*")
    suspend fun getQuizzes(): List<SupabaseQuizDto>

    @GET("lesson_quizzes?select=*")
    suspend fun getQuizzesByLesson(@Query("lesson_id") lessonIdFilter: String): List<SupabaseQuizDto>

    @GET("clinical_cases?select=*")
    suspend fun getClinicalCases(): List<SupabaseCaseDto>

    @GET("surgical_checklists?select=*&order=order_index.asc")
    suspend fun getChecklists(): List<SupabaseChecklistDto>

    // ==================== CREATE ====================

    @Headers("Prefer: return=representation")
    @POST("implant_lessons")
    suspend fun insertLesson(@Body lesson: SupabaseLessonInsertDto): List<SupabaseLessonDto>

    @Headers("Prefer: return=representation")
    @POST("lesson_hotspots")
    suspend fun insertHotspots(@Body hotspots: List<SupabaseHotspotInsertDto>): List<SupabaseHotspotDto>

    @Headers("Prefer: return=representation")
    @POST("lesson_quizzes")
    suspend fun insertQuizzes(@Body quizzes: List<SupabaseQuizInsertDto>): List<SupabaseQuizDto>

    @Headers("Prefer: return=representation")
    @POST("clinical_cases")
    suspend fun insertClinicalCase(@Body clinicalCase: SupabaseCaseInsertDto): List<SupabaseCaseDto>

    // ==================== UPDATE ====================

    @Headers("Prefer: return=representation")
    @PATCH("implant_lessons")
    suspend fun updateLesson(
        @Query("id") idFilter: String,
        @Body lesson: SupabaseLessonInsertDto
    ): List<SupabaseLessonDto>

    @Headers("Prefer: return=representation")
    @PATCH("lesson_hotspots")
    suspend fun updateHotspot(
        @Query("id") idFilter: String,
        @Body hotspot: SupabaseHotspotInsertDto
    ): List<SupabaseHotspotDto>

    @Headers("Prefer: return=representation")
    @PATCH("clinical_cases")
    suspend fun updateClinicalCase(
        @Query("id") idFilter: String,
        @Body clinicalCase: SupabaseCaseInsertDto
    ): List<SupabaseCaseDto>

    // ==================== DELETE ====================

    @DELETE("implant_lessons")
    suspend fun deleteLesson(@Query("id") idFilter: String): Response<Unit>

    @DELETE("lesson_hotspots")
    suspend fun deleteHotspot(@Query("id") idFilter: String): Response<Unit>

    @DELETE("lesson_hotspots")
    suspend fun deleteHotspotsByLesson(@Query("lesson_id") lessonIdFilter: String): Response<Unit>

    @DELETE("lesson_quizzes")
    suspend fun deleteQuizzesByLesson(@Query("lesson_id") lessonIdFilter: String): Response<Unit>

    @DELETE("clinical_cases")
    suspend fun deleteClinicalCase(@Query("id") idFilter: String): Response<Unit>
}
