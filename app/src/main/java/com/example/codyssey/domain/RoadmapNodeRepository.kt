package com.example.codyssey.domain

import com.example.codyssey.model.RoadmapNode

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
}