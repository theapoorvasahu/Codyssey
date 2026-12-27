package com.example.codyssey.data.lesson

import com.example.codyssey.domain.LessonRepository
import com.example.codyssey.model.Lesson
import com.example.codyssey.model.LessonState
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject


class RoomLessonRepository @Inject constructor(
    private val lessonDao: LessonDao
) : LessonRepository {

    override suspend fun getLessons(): List<Lesson> {

        seedDatabaseIfNeeded()

        return lessonDao
            .getLessons()
            .map { it.toLesson() }
    }

    override suspend fun getLesson(id: Int): Lesson? {
        return lessonDao.getLesson(id)?.toLesson()
    }

    override suspend fun completeLesson(id: Int) {
        val lesson = lessonDao.getLesson(id) ?: return
        lessonDao.updateLesson(
            lesson.copy(state = LessonState.Completed)
        )
    }

    override suspend fun unlockLesson(id: Int) {
        val lesson = lessonDao.getLesson(id) ?: return
        lessonDao.updateLesson(
            lesson.copy(state = LessonState.Current)
        )
    }

    private suspend fun seedDatabaseIfNeeded() {

        if (lessonDao.getLessonCount() == 0) {

            lessonDao.insertLessons(
                LessonSeedData.defaultLessons.map { it.toEntity() }
            )

        }

    }

    override fun observeCompletedLessonCount(): Flow<Int> =
        lessonDao.observeLessonCountByState(LessonState.Completed)

    override fun observeTotalLessonCount(): Flow<Int> =
        lessonDao.observeLessonCount()
}