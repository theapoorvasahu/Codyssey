package com.example.codyssey.ui.screens.post

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.codyssey.domain.PostRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class PostViewModel @Inject constructor(
    private val repository: PostRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(PostUiState())
    val uiState = _uiState.asStateFlow()

    init {
        loadPosts()
    }
    private fun loadPosts() {
        viewModelScope.launch {

            _uiState.value = _uiState.value.copy(
                isLoading = true
            )
            val posts = repository.getPosts()

            _uiState.value = _uiState.value.copy(
                posts = posts,
                isLoading = false
            )

        }
    }
}