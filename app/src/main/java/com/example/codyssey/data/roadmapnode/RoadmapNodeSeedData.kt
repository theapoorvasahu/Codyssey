package com.example.codyssey.data.roadmapnode

import com.example.codyssey.model.LessonState
import com.example.codyssey.model.RoadmapNode

object RoadmapNodeSeedData {

    val defaultNodes = listOf(

        RoadmapNode(id = 1, questId = 1, unit = "Basics", title = "Variables", state = LessonState.Current),
        RoadmapNode(id = 2, questId = 1, unit = "Basics", title = "Functions", state = LessonState.Locked),
        RoadmapNode(id = 3, questId = 1, unit = "Control Flow", title = "If & When", state = LessonState.Locked),
        RoadmapNode(id = 4, questId = 1, unit = "Control Flow", title = "Loops", state = LessonState.Locked),
        RoadmapNode(id = 5, questId = 1, unit = "OOP", title = "Classes & Objects", state = LessonState.Locked),
        RoadmapNode(id = 6, questId = 2, unit = "Basics", title = "Variables & Types", state = LessonState.Current),
        RoadmapNode(id = 7, questId = 2, unit = "Basics", title = "Methods", state = LessonState.Locked),
        RoadmapNode(id = 8, questId = 2, unit = "Control Flow", title = "If & Switch", state = LessonState.Locked),
    )
}