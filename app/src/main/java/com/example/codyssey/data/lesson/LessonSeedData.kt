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
            roadmapNodeId = 5,
            title = "Classes",
            content = "Learn Kotlin classes.",
            xpReward = 15,
            state = LessonState.Locked
        ),

        Lesson(
            id = 7,
            roadmapNodeId = 5,
            title = "Objects",
            content = "Understand object creation.",
            xpReward = 15,
            state = LessonState.Locked
        ),

        Lesson(
            id = 8,
            roadmapNodeId = 5,
            title = "Constructors",
            content = "Primary and secondary constructors.",
            xpReward = 20,
            state = LessonState.Locked
        ),

        // ---------- If & When ----------
        Lesson(
            id = 9,
            roadmapNodeId = 3,
            title = "if / else",
            content = "Run different code depending on a condition. In Kotlin, if is an expression, so it can return a value.",
            xpReward = 10,
            state = LessonState.Locked
        ),

        Lesson(
            id = 10,
            roadmapNodeId = 3,
            title = "when",
            content = "Use when to choose between many cases, like a cleaner switch statement.",
            xpReward = 10,
            state = LessonState.Locked
        ),

        // ---------- Loops ----------
        Lesson(
            id = 11,
            roadmapNodeId = 4,
            title = "for loops",
            content = "Repeat code for each item in a range or collection, like for (i in 1..5).",
            xpReward = 15,
            state = LessonState.Locked
        ),

        Lesson(
            id = 12,
            roadmapNodeId = 4,
            title = "while loops",
            content = "Repeat code as long as a condition stays true.",
            xpReward = 15,
            state = LessonState.Locked
        ),

        Lesson(
            id = 13,
            roadmapNodeId = 6,
            title = "Primitive types",
            content = "Java has fixed types like int, double and boolean, and every variable must declare its type.",
            xpReward = 5,
            state = LessonState.Current
        ),

        Lesson(
            id = 14,
            roadmapNodeId = 6,
            title = "Strings",
            content = "A String holds text. Use + to join strings and .length() to count characters.",
            xpReward = 5,
            state = LessonState.Locked
        ),

        Lesson(
            id = 15,
            roadmapNodeId = 7,
            title = "Writing a method",
            content = "A method has a return type, a name and parameters, like int add(int a, int b).",
            xpReward = 10,
            state = LessonState.Locked
        ),


        Lesson(
            id = 16,
            roadmapNodeId = 7,
            title = "static and main",
            content = "Every Java program starts at public static void main(String[] args).",
            xpReward = 10,
            state = LessonState.Locked
        ),

        Lesson(
            id = 17,
            roadmapNodeId = 8,
            title = "if / else",
            content = "Run code only when a condition is true, with else for the other case.",
            xpReward = 10,
            state = LessonState.Locked
        ),

        Lesson(
            id = 18,
            roadmapNodeId = 8,
            title = "switch",
            content = "Choose between many fixed values in one statement, like a menu.",
            xpReward = 10,
            state = LessonState.Locked
        )

    )
}