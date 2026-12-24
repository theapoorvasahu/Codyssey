package com.example.codyssey.fakes

import com.example.codyssey.domain.QuestRepository
import com.example.codyssey.model.Quest
import kotlinx.coroutines.flow.Flow

class FakeQuestRepository : QuestRepository {
    val completedQuestIds = mutableListOf<Int>()

    override suspend fun completeQuest(id: Int) {
        completedQuestIds.add(id)
    }

    override suspend fun getQuests(): List<Quest> = TODO()
    override suspend fun getQuest(id: Int): Quest? = TODO()
    override suspend fun unlockQuest(id: Int) = TODO()
    override fun observeQuests(): Flow<List<Quest>> = TODO()
}