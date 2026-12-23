package com.example.codyssey.data.roadmapnode

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.codyssey.model.LessonState

@Entity(tableName = "roadmap_nodes")
data class RoadmapNodeEntity(

    @PrimaryKey
    val id: Int,

    val questId: Int,

    val unit: String,

    val title: String,

    val state: LessonState
)