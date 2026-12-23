package com.example.codyssey.data.quest

import com.example.codyssey.model.Quest

object QuestSeedData {

    val defaultQuests = listOf(

        Quest(id = 1, title = "Kotlin", description = "Modern language for Android apps", xpReward = 100, unlocked = true, completed = false),
        Quest(id = 2, title = "Java", description = "Classic language behind Android and backends", xpReward = 100, unlocked = true, completed = false),
        Quest(id = 3, title = "Python", description = "Simple language for scripts, data and AI", xpReward = 100, unlocked = true, completed = false)
    )
}