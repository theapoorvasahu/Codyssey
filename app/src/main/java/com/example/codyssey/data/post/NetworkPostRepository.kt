package com.example.codyssey.data.post

import com.example.codyssey.data.network.api.LessonApiService
import com.example.codyssey.domain.PostRepository
import javax.inject.Inject
import com.example.codyssey.data.network.dto.PostDto

class NetworkPostRepository @Inject constructor(
    private val lessonApiService: LessonApiService
) : PostRepository {

    override suspend fun getPosts(): List<PostDto> {
        return lessonApiService.getPosts()
    }
}