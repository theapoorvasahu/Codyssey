package com.example.codyssey.model

data class Lesson(

    val id: Int,

    val roadmapNodeId: Int,

    val title: String,

    val content: String,

    val xpReward: Int,

    val state: LessonState
)