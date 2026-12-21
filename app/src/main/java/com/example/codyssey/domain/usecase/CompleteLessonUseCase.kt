package com.example.codyssey.domain.usecase

import com.example.codyssey.domain.LessonRepository
import javax.inject.Inject
import com.example.codyssey.domain.UserProfileRepository
import com.example.codyssey.model.LessonState
import com.example.codyssey.domain.RoadmapNodeRepository

class CompleteLessonUseCase @Inject constructor(
    private val lessonRepository: LessonRepository,
    private val userProfileRepository: UserProfileRepository,
    private val roadmapNodeRepository: RoadmapNodeRepository
) {
    suspend operator fun invoke(lessonId: Int) {
        val lesson = lessonRepository.getLesson(lessonId) ?: return

        if (lesson.state == LessonState.Completed) return

        lessonRepository.completeLesson(lessonId)
        userProfileRepository.addXp(lesson.xpReward)
        userProfileRepository.recordLessonCompleted()

        val nextLesson = lessonRepository.getLessons().firstOrNull {
            it.roadmapNodeId == lesson.roadmapNodeId && it.state != LessonState.Completed
        }

        if (nextLesson != null) {
            lessonRepository.unlockLesson(nextLesson.id)
        } else {
            val nextNodeId = lesson.roadmapNodeId + 1

            roadmapNodeRepository.completeRoadmapNode(lesson.roadmapNodeId)
            roadmapNodeRepository.unlockRoadmapNode(nextNodeId)

            val firstLesson = lessonRepository.getLessons().firstOrNull {
                it.roadmapNodeId == nextNodeId && it.state != LessonState.Completed
            }
            if (firstLesson != null) {
                lessonRepository.unlockLesson(firstLesson.id)
            }
        }

    }
}