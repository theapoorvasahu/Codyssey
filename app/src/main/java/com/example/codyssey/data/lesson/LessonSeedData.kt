package com.example.codyssey.data.lesson

import com.example.codyssey.model.Lesson
import com.example.codyssey.model.LessonState

object LessonSeedData {

    val defaultLessons = listOf(

// ---------- Variables ----------
        Lesson(
            id = 1,
            roadmapNodeId = 1,
            title = "Introduction to Variables",
            content = "Learn what variables are and how to declare them.",
            xpReward = 5,
            state = LessonState.Current
        ),

        Lesson(
            id = 2,
            roadmapNodeId = 1,
            title = "val vs var",
            content = "Understand mutable and immutable variables.",
            xpReward = 5,
            state = LessonState.Locked
        ),

        Lesson(
            id = 3,
            roadmapNodeId = 1,
            title = "Variable Practice",
            content = "Solve a few practice examples.",
            xpReward = 10,
            state = LessonState.Locked
        ),
        // ---------- Functions ----------
        Lesson(
            id = 4,
            roadmapNodeId = 2,
            title = "Creating Functions",
            content = "Learn how to declare functions.",
            xpReward = 10,
            state = LessonState.Locked
        ),

        Lesson(
            id = 5,
            roadmapNodeId = 2,
            title = "Function Parameters",
            content = "Understand parameters and return types.",
            xpReward = 10,
            state = LessonState.Locked
        ),

        // ---------- OOP ----------
        Lesson(
            id = 6,
            roadmapNodeId = 3,
            title = "Classes",
            content = "Learn Kotlin classes.",
            xpReward = 15,
            state = LessonState.Locked
        ),

        Lesson(
            id = 7,
            roadmapNodeId = 3,
            title = "Objects",
            content = "Understand object creation.",
            xpReward = 15,
            state = LessonState.Locked
        ),

        Lesson(
            id = 8,
            roadmapNodeId = 3,
            title = "Constructors",
            content = "Primary and secondary constructors.",
            xpReward = 20,
            state = LessonState.Locked
        ),

        // ---------- If & When ----------
        Lesson(
            id = 9,
            roadmapNodeId = 4,
            title = "if / else",
            content = "Run different code depending on a condition. In Kotlin, if is an expression, so it can return a value.",
            xpReward = 10,
            state = LessonState.Locked
        ),

        Lesson(
            id = 10,
            roadmapNodeId = 4,
            title = "when",
            content = "Use when to choose between many cases, like a cleaner switch statement.",
            xpReward = 10,
            state = LessonState.Locked
        ),

        // ---------- Loops ----------
        Lesson(
            id = 11,
            roadmapNodeId = 5,
            title = "for loops",
            content = "Repeat code for each item in a range or collection, like for (i in 1..5).",
            xpReward = 15,
            state = LessonState.Locked
        ),

        Lesson(
            id = 12,
            roadmapNodeId = 5,
            title = "while loops",
            content = "Repeat code as long as a condition stays true.",
            xpReward = 15,
            state = LessonState.Locked
        )
    )
}