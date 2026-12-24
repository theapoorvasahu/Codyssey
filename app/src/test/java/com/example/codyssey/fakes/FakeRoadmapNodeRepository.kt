package com.example.codyssey.fakes

import com.example.codyssey.domain.RoadmapNodeRepository
import com.example.codyssey.model.LessonState
import com.example.codyssey.model.RoadmapNode
import kotlinx.coroutines.flow.Flow

class FakeRoadmapNodeRepository(nodes: List<RoadmapNode>) : RoadmapNodeRepository {
    private val nodes = nodes.toMutableList()
    override suspend fun getRoadmapNodes(): List<RoadmapNode> {
        return nodes.toList()
    }

    override suspend fun getRoadmapNode(id: Int): RoadmapNode? {
        return nodes.find { it.id == id }
    }

    override suspend fun unlockRoadmapNode(id: Int) {
        val index = nodes.indexOfFirst { it.id == id }
        if (index == -1) return
        nodes[index] = nodes[index].copy(state = LessonState.Current)
    }

    override suspend fun completeRoadmapNode(id: Int) {
        val index = nodes.indexOfFirst { it.id == id }
        if (index == -1) return
        nodes[index] = nodes[index].copy(state = LessonState.Completed)
    }

    override fun observeRoadmapNodes(questId: Int): Flow<List<RoadmapNode>> = TODO()
}