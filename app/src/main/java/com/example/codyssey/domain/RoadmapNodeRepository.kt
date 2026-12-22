package com.example.codyssey.domain

import com.example.codyssey.model.RoadmapNode
import kotlinx.coroutines.flow.Flow

interface RoadmapNodeRepository {

    suspend fun getRoadmapNodes(): List<RoadmapNode>

    suspend fun getRoadmapNode(
        id: Int
    ): RoadmapNode?

    suspend fun completeRoadmapNode(
        id: Int
    )

    suspend fun unlockRoadmapNode(
        id: Int
    )

    fun observeRoadmapNodes(questId: Int): Flow<List<RoadmapNode>>
}