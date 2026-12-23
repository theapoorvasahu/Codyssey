package com.example.codyssey.data.roadmapnode

import com.example.codyssey.model.RoadmapNode

fun RoadmapNodeEntity.toRoadmapNode() =
    RoadmapNode(
        id = id,
        questId = questId,
        title = title,
        state = state,
        unit = unit
    )

fun RoadmapNode.toEntity() =
    RoadmapNodeEntity(
        id = id,
        questId = questId,
        title = title,
        state = state,
        unit = unit,
    )