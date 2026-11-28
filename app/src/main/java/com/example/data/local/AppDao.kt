package com.example.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface AppDao {
    @Query("SELECT * FROM lesson_progress")
    fun observeLessonProgress(): Flow<List<LessonProgressEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertLessonProgress(entity: LessonProgressEntity)

    @Query("SELECT * FROM case_progress")
    fun observeCaseProgress(): Flow<List<CaseProgressEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertCaseProgress(entity: CaseProgressEntity)

    @Query("SELECT * FROM checklist_states")
    fun observeChecklistStates(): Flow<List<ChecklistStateEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertChecklistState(entity: ChecklistStateEntity)

    @Query("DELETE FROM checklist_states WHERE sectionId = :sectionId")
    suspend fun resetChecklistSection(sectionId: String)

    @Query("SELECT * FROM custom_lessons ORDER BY levelNumber ASC, updatedAt DESC")
    fun observeCustomLessons(): Flow<List<CustomLessonEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertCustomLesson(entity: CustomLessonEntity)

    @Query("DELETE FROM custom_lessons WHERE lessonId = :lessonId")
    suspend fun deleteCustomLesson(lessonId: String)
}
