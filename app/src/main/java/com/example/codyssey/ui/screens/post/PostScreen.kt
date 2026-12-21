package com.example.codyssey.ui.screens.post

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.compose.material3.Text
import androidx.compose.runtime.getValue
import androidx.compose.ui.tooling.preview.Preview
import com.example.codyssey.data.network.dto.PostDto


@Composable
fun PostScreen(
    viewModel: PostViewModel = hiltViewModel()
) {
    val state = viewModel.uiState.collectAsState().value

    PostScreenContent(state)
}

@Composable
private fun PostScreenContent(
    state: PostUiState
) {
    Text(
        text = "Posts fetched: ${state.posts.size}"
    )
}

@Preview(showBackground = true)
@Composable
private fun PostScreenPreview() {
    PostScreenContent(
        state = PostUiState(
            posts = List(100) {
                PostDto(
                    userId = 1  ,
                    id = it,
                    title = "Post #$it",
                    body = "Sample Body"
                )
            }
        )
    )
}