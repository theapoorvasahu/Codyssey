package com.example.codyssey.domain.usecase

import com.example.codyssey.domain.LessonRepository
import javax.inject.Inject
import com.example.codyssey.domain.UserProfileRepository
import com.example.codyssey.model.LessonState

class CompleteLessonUseCase @Inject constructor(
    private val lessonRepository: LessonRepository,
    private val userProfileRepository: UserProfileRepository
) {
    suspend operator fun invoke(lessonId: Int) {
        val lesson = lessonRepository.getLesson(lessonId) ?: return

        if (lesson.state == LessonState.Completed) return

        lessonRepository.completeLesson(lessonId)
        userProfileRepository.addXp(lesson.xpReward)

        val nextLesson = lessonRepository.getLessons().firstOrNull {
            it.roadmapNodeId == lesson.roadmapNodeId && it.state != LessonState.Completed
        }

        if (nextLesson != null) {
            lessonRepository.unlockLesson(nextLesson.id)
        }
    }
}