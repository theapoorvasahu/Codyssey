package com.example.codyssey.fakes

import com.example.codyssey.domain.UserProfileRepository
import com.example.codyssey.model.UserProfile
import kotlinx.coroutines.flow.Flow

class FakeUserProfileRepository : UserProfileRepository{

    var totalXpAdded = 0

    var lessonsCompletedCalls = 0

    override suspend fun addXp(amount: Int) {
        totalXpAdded += amount
    }

    override suspend fun recordLessonCompleted() {
        lessonsCompletedCalls ++
    }

    override suspend fun getProfile(): UserProfile {
        return UserProfile(name = "Test", xp = 0, streak = 0, longestStreak = 0, achievementsUnlocked = 0)
    }

    override fun observeProfile(): Flow<UserProfile> = TODO()
}