package com.example.codyssey.ui.screens.journey

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.codyssey.data.sync.ContentSyncer
import com.example.codyssey.domain.LessonRepository
import com.example.codyssey.domain.RoadmapNodeRepository
import com.example.codyssey.model.LessonState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class JourneyViewModel @Inject constructor(
    private val repository: RoadmapNodeRepository,
    private val lessonRepository: LessonRepository,
    savedStateHandle: SavedStateHandle,
    private val contentSyncer: ContentSyncer
) : ViewModel() {
    private val questId: Int = savedStateHandle["questId"] ?: 1

    val uiState: StateFlow<JourneyUiState> = repository.observeRoadmapNodes(questId)
        .map { nodes -> JourneyUiState(roadmapNodes = nodes) }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), JourneyUiState())

    init {
        viewModelScope.launch {
            contentSyncer.syncQuest(questId)
        }
    }

    suspend fun getNextLessonId(nodeId: Int): Int? {
        val lessons = lessonRepository.getLessons()

        val nextLesson = lessons.firstOrNull { lesson ->
            lesson.roadmapNodeId == nodeId && lesson.state != LessonState.Completed
        }

        return nextLesson?.id
    }
}