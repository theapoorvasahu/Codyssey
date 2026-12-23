package com.example.codyssey.data.network.api

import com.example.codyssey.data.network.dto.QuestContentDto
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import javax.inject.Inject

private const val BASE_URL = "http://192.168.31.166:8000/api/v1"

class ContentApiService @Inject constructor(
    private val client: HttpClient
) {
    suspend fun getQuestContent(questId: Int): QuestContentDto {
        return client
            .get("$BASE_URL/quests/$questId/content")
            .body()
    }
}