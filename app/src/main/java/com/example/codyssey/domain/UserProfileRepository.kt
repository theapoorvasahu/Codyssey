package com.example.codyssey.domain

import com.example.codyssey.model.UserProfile
import kotlinx.coroutines.flow.Flow

interface UserProfileRepository {

    suspend fun getProfile(): UserProfile

    suspend fun addXp(amount: Int)

    suspend fun recordLessonCompleted()

    fun observeProfile(): Flow<UserProfile>
}