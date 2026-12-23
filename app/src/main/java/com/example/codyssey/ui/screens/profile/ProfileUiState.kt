package com.example.codyssey.ui.screens.profile

import com.example.codyssey.model.Achievement
import com.example.codyssey.model.UserProfile

data class ProfileUiState(

    val isLoading: Boolean = true,

    val profile: UserProfile? = null,

    val lessonsCompleted: Int = 0,

    val level: Int = 1,

    val nextLevelXp: Int = 100,

    val achievements: List<Achievement> = emptyList()

)