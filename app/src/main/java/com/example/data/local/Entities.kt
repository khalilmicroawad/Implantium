package com.example.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "lesson_progress")
data class LessonProgressEntity(
    @PrimaryKey val lessonId: String,
    val levelNumber: Int,
    val isCompleted: Boolean,
    val bestQuizScore: Int,
    val totalQuizQuestions: Int,
    val updatedAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "case_progress")
data class CaseProgressEntity(
    @PrimaryKey val caseId: String,
    val isCompleted: Boolean,
    val earnedPoints: Int,
    val updatedAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "checklist_states")
data class ChecklistStateEntity(
    @PrimaryKey val itemId: String,
    val sectionId: String,
    val isChecked: Boolean
)

@Entity(tableName = "custom_lessons")
data class CustomLessonEntity(
    @PrimaryKey val lessonId: String,
    val levelNumber: Int,
    val jsonPayload: String,
    val updatedAt: Long = System.currentTimeMillis()
)
