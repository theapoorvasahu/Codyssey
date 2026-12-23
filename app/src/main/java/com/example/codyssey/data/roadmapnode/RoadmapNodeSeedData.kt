package com.example.codyssey.data.roadmapnode

import com.example.codyssey.model.LessonState
import com.example.codyssey.model.RoadmapNode

object RoadmapNodeSeedData {

    val defaultNodes = listOf(

        RoadmapNode(
            id = 1,
            questId = 1,
            title = "Variables",
            state = LessonState.Current
        ),

        RoadmapNode(
            id = 2,
            questId = 1,
            title = "Functions",
            state = LessonState.Locked
        ),

        RoadmapNode(
            id = 3,
            questId = 1,
            title = "OOP",
            state = LessonState.Locked
        ),

        RoadmapNode(
            id = 4,
            questId = 2,
            title = "If & When",
            state = LessonState.Locked
        ),

        RoadmapNode(
            id = 5,
            questId = 2,
            title = "Loops",
            state = LessonState.Locked
        )
    )
}