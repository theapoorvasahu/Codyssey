package com.example.codyssey.ui.screens.journey

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.codyssey.domain.RoadmapNodeRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class JourneyViewModel @Inject constructor(
    private val repository: RoadmapNodeRepository
) : ViewModel() {

    private val _uiState =
        MutableStateFlow(
            JourneyUiState()
        )

    val uiState: StateFlow<JourneyUiState> =
        _uiState.asStateFlow()

    init {
        loadRoadmapNodes()
    }

    private fun loadRoadmapNodes() {

        viewModelScope.launch {

            _uiState.value =
                JourneyUiState(
                    roadmapNodes =
                        repository.getRoadmapNodes()
                )

        }

    }
}