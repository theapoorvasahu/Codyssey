package com.example.codyssey.data.roadmapnode

import com.example.codyssey.domain.RoadmapNodeRepository
import com.example.codyssey.model.LessonState
import com.example.codyssey.model.RoadmapNode
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.onStart
import javax.inject.Inject

class RoomRoadmapNodeRepository @Inject constructor(
    private val dao: RoadmapNodeDao
) : RoadmapNodeRepository {

    override suspend fun getRoadmapNodes(): List<RoadmapNode> {

        seedDatabaseIfNeeded()

        return dao.getRoadmapNodes().map {
            it.toRoadmapNode()
        }
    }

    override fun observeRoadmapNodes(questId: Int): Flow<List<RoadmapNode>> = dao.observeRoadmapNodes(questId)
        .onStart { seedDatabaseIfNeeded() }
        .map { entities -> entities.map { it.toRoadmapNode() } }

    override suspend fun getRoadmapNode(id: Int) =
        dao.getRoadmapNode(id)?.toRoadmapNode()

    override suspend fun completeRoadmapNode(id: Int) {

        val node = dao.getRoadmapNode(id) ?: return

        dao.updateRoadmapNode(
            node.copy(
                state = LessonState.Completed
            )
        )
    }

    override suspend fun unlockRoadmapNode(id: Int) {

        val node = dao.getRoadmapNode(id) ?: return

        dao.updateRoadmapNode(
            node.copy(
                state = LessonState.Current
            )
        )
    }

    private suspend fun seedDatabaseIfNeeded() {

        if (dao.getRoadmapNodeCount() == 0) {

            dao.insertRoadmapNodes(
                RoadmapNodeSeedData.defaultNodes.map {
                    it.toEntity()
                }
            )
        }
    }
}

