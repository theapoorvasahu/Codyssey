package com.example.codyssey.ui.screens.post

import com.example.codyssey.data.network.dto.PostDto

data class PostUiState(
    val posts: List<PostDto> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null
)