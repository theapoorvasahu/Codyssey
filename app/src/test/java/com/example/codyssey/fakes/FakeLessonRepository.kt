package com.example.codyssey.fakes

import com.example.codyssey.domain.LessonRepository
import com.example.codyssey.model.Lesson
import com.example.codyssey.model.LessonState
import kotlinx.coroutines.flow.Flow

class FakeLessonRepository(lessons: List<Lesson>) : LessonRepository{
    private val lessons = lessons.toMutableList()
    override suspend fun getLessons(): List<Lesson> {
        return lessons.toList()
    }
    override suspend fun getLesson(id: Int): Lesson? {
        return lessons.find { it.id == id }
    }
    override suspend fun completeLesson(id: Int) {
        val index = lessons.indexOfFirst { it.id == id }
        if (index == -1) return
        lessons[index] = lessons[index].copy(state = LessonState.Completed)
    }

    override suspend fun unlockLesson(id: Int) {
        val index = lessons.indexOfFirst { it.id == id }
        if (index == -1) return
        lessons[index] = lessons[index].copy(state = LessonState.Current)
    }

    override fun observeCompletedLessonCount(): Flow<Int> = TODO()

    override fun observeTotalLessonCount(): Flow<Int> = TODO()
}