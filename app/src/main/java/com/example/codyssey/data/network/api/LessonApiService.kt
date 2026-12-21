package com.example.codyssey.data.network.api

import com.example.codyssey.data.network.dto.PostDto
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import javax.inject.Inject

class LessonApiService @Inject constructor(
    private val client: HttpClient
){
    suspend fun getPosts(): List<PostDto> {

        return client
            .get("https://jsonplaceholder.typicode.com/posts")
            .body<List<PostDto>>()

    }

}