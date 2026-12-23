package com.example.codyssey.ui.screens.profile

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.codyssey.domain.LessonRepository
import com.example.codyssey.domain.UserProfileRepository
import com.example.codyssey.model.Achievement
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
        val xp = profile?.xp ?: 0
        val level = (xp / 100) + 1
        val nextLevelXp = (level * 100)

        val achievements = listOf(
            Achievement("First Steps", "Complete your first lesson", count >= 1),
            Achievement("Getting Going", "Complete 5 lessons", count >= 5),
            Achievement("Century", "Earn 100 XP", xp >= 100),
            Achievement("Dedicated", "Complete 10 lessons", count >= 10),
        )

        ProfileUiState(
            isLoading = false,
            profile = profile,
            lessonsCompleted = count,
            level = level,
            nextLevelXp = nextLevelXp,
            achievements = achievements
        )
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), ProfileUiState())
}