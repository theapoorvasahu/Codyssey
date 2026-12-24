package com.example.codyssey.data.sync

import android.util.Log
import com.example.codyssey.data.lesson.LessonDao
import com.example.codyssey.data.lesson.LessonEntity
import com.example.codyssey.data.network.api.ContentApiService
import com.example.codyssey.data.roadmapnode.RoadmapNodeDao
import com.example.codyssey.data.roadmapnode.RoadmapNodeEntity
import com.example.codyssey.model.LessonState
import javax.inject.Inject

class ContentSyncer @Inject constructor(
    private val api: ContentApiService,
    private val nodeDao: RoadmapNodeDao,
    private val lessonDao: LessonDao
) {
    suspend fun syncQuest(questId: Int) {
        val content = try {
            api.getQuestContent(questId)
        } catch (e: Exception) {
            Log.w("ContentSyncer", "Sync failed for quest $questId, using local content", e)
            return
        }

        val nodes = content.nodes.mapIndexed { index, dto ->
            val existing = nodeDao.getRoadmapNode(dto.id)
            RoadmapNodeEntity(
                id = dto.id,
                questId = dto.questId,
                unit = dto.unit,
                title = dto.title,
                state = existing?.state
                    ?: if (index == 0) LessonState.Current else LessonState.Locked
            )
        }
        nodeDao.insertRoadmapNodes(nodes)

        val lessons = content.lessons.mapIndexed { index, dto ->
            val existing = lessonDao.getLesson(dto.id)
            LessonEntity(
                id = dto.id,
                roadmapNodeId = dto.roadmapNodeId,
                xpReward = dto.xpReward,
                title = dto.title,
                content = dto.content,
                state = existing?.state
                    ?: if (index == 0) LessonState.Current else LessonState.Locked
            )
        }
        lessonDao.upsertLessons(lessons)
    }
}