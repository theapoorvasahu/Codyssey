package com.example.codyssey.domain.usecase

import com.example.codyssey.domain.LessonRepository
import com.example.codyssey.domain.QuestRepository
import com.example.codyssey.domain.RoadmapNodeRepository
import com.example.codyssey.domain.UserProfileRepository
import com.example.codyssey.model.LessonState
import javax.inject.Inject

class CompleteLessonUseCase @Inject constructor(
    private val lessonRepository: LessonRepository,
    private val userProfileRepository: UserProfileRepository,
    private val roadmapNodeRepository: RoadmapNodeRepository,
    private val questRepository: QuestRepository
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


            roadmapNodeRepository.completeRoadmapNode(lesson.roadmapNodeId)
            val node = roadmapNodeRepository.getRoadmapNode(lesson.roadmapNodeId) ?: return

            val questNodes = roadmapNodeRepository.getRoadmapNodes().filter { it.questId == node.questId }

            if (questNodes.all { it.state == LessonState.Completed }) {
                questRepository.completeQuest(node.questId)
            }
            val nextNode = questNodes
                .sortedBy { it.id }
                .firstOrNull { it.id > node.id }

            if (nextNode != null) {
                roadmapNodeRepository.unlockRoadmapNode(nextNode.id)

                val firstLesson = lessonRepository.getLessons().firstOrNull {
                    it.roadmapNodeId == nextNode.id && it.state != LessonState.Completed
                }
                if (firstLesson != null) {
                    lessonRepository.unlockLesson(firstLesson.id)
                }
            }
        }

    }
}