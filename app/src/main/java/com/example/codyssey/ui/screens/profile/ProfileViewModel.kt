package com.example.codyssey.ui.screens.profile

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.codyssey.domain.LessonRepository
import com.example.codyssey.domain.UserProfileRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

@HiltViewModel
class ProfileViewModel @Inject constructor(
    private val repository: UserProfileRepository,
    private val lessonRepository: LessonRepository
) : ViewModel() {
    val uiState: StateFlow<ProfileUiState> = combine(
        repository.observeProfile(),
        lessonRepository.observeCompletedLessonCount()
    ) { profile, count ->
        ProfileUiState(isLoading = false, profile = profile, lessonsCompleted = count)
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), ProfileUiState())
}