package com.example.codyssey.ui.screens.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.codyssey.domain.QuestRepository
import com.example.codyssey.domain.UserProfileRepository
import com.example.codyssey.domain.usecase.CompleteLessonUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val questRepository: QuestRepository,
    private val userProfileRepository: UserProfileRepository,
    private val completeLessonUseCase: CompleteLessonUseCase
) : ViewModel() {

    val uiState: StateFlow<HomeUiState> = combine(
        questRepository.observeQuests(),
        userProfileRepository.observeProfile()
    ) { quests, profile ->
        HomeUiState(quests = quests, xp = profile.xp, streak = profile.streak)
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), HomeUiState())

    fun completeLesson(
        lessonId: Int
    ) {
        viewModelScope.launch {

            completeLessonUseCase(
                lessonId
            )
        }
    }
}