package com.example.codyssey

import com.example.codyssey.domain.usecase.CompleteLessonUseCase
import com.example.codyssey.fakes.FakeLessonRepository
import com.example.codyssey.fakes.FakeQuestRepository
import com.example.codyssey.fakes.FakeRoadmapNodeRepository
import com.example.codyssey.fakes.FakeUserProfileRepository
import com.example.codyssey.model.Lesson
import com.example.codyssey.model.LessonState
import com.example.codyssey.model.RoadmapNode
import kotlinx.coroutines.test.runTest
import org.junit.Test
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue

class CompleteLessonUseCaseTest {

    private fun lesson(id: Int, nodeId: Int, state: LessonState) =
        Lesson(id, nodeId, "L$id", "", xpReward = 10, state = state)

    private fun node(id: Int, state: LessonState) =
        RoadmapNode(id, questId = 1, unit = "Basics", title = "N$id", state = state)

    @Test
    fun completingFirstLesson_givesXp_andUnlocksNextLesson() = runTest {
        // Arrange: node 1 has lessons 1 and 2, node 2 has lesson 3
        val lessons = FakeLessonRepository(
            listOf(
                lesson(1, 1, LessonState.Current),
                lesson(2, 1, LessonState.Locked),
                lesson(3, 2, LessonState.Locked)
            )
        )
        val profile = FakeUserProfileRepository()
        val nodes = FakeRoadmapNodeRepository(
            listOf(
                node(1, LessonState.Current),
                node(2, LessonState.Locked)
            )
        )
        val quests = FakeQuestRepository()
        val useCase = CompleteLessonUseCase(lessons, profile, nodes, quests)

        // Act
        useCase(1)

        // Assert
        assertEquals(LessonState.Completed, lessons.getLesson(1)?.state)
        assertEquals(LessonState.Current, lessons.getLesson(2)?.state)
        assertEquals(10, profile.totalXpAdded)
        assertEquals(LessonState.Current, nodes.getRoadmapNode(1)?.state)
    }

    @Test
    fun completingLastLessonOfNode_completesNode_andUnlocksNextNode() = runTest {
        // Arrange: node 1 has lessons 1 and 2, node 2 has lesson 3
        val lessons = FakeLessonRepository(
            listOf(
                lesson(1, 1, LessonState.Completed),
                lesson(2, 1, LessonState.Current),
                lesson(3, 2, LessonState.Locked)
            )
        )
        val profile = FakeUserProfileRepository()
        val nodes = FakeRoadmapNodeRepository(
            listOf(
                node(1, LessonState.Current),
                node(2, LessonState.Locked)
            )
        )
        val quests = FakeQuestRepository()
        val useCase = CompleteLessonUseCase(lessons, profile, nodes, quests)

        // Act
        useCase(2)

        // Assert
        assertEquals(LessonState.Completed, nodes.getRoadmapNode(1)?.state)
        assertEquals(LessonState.Current, nodes.getRoadmapNode(2)?.state)
        assertEquals(LessonState.Current, lessons.getLesson(3)?.state)
        assertTrue(quests.completedQuestIds.isEmpty())
    }
}