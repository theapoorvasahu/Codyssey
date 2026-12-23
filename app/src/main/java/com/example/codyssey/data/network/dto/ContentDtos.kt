package com.example.codyssey.data.network.dto

import kotlinx.serialization.Serializable

@Serializable
data class RoadmapNodeDto(
    val id: Int,
    val questId: Int,
    val title: String,
    val unit: String
)

@Serializable
data class LessonDto(
    val id: Int,
    val roadmapNodeId: Int,
    val xpReward: Int,
    val title: String,
    val content: String,
)

@Serializable
data class QuestContentDto(
    val questId: Int,
    val nodes: List<RoadmapNodeDto>,
    val lessons: List<LessonDto>
)