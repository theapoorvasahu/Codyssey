package com.example.codyssey.domain

import com.example.codyssey.data.network.dto.PostDto

interface PostRepository {

    suspend fun getPosts(): List<PostDto>

}