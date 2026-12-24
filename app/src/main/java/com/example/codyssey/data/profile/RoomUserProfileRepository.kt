package com.example.codyssey.data.profile


import com.example.codyssey.domain.UserProfileRepository
import com.example.codyssey.model.UserProfile
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.filterNotNull
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.onStart
import java.time.LocalDate
import javax.inject.Inject

class RoomUserProfileRepository @Inject constructor(
    private val userProfileDao: UserProfileDao
) : UserProfileRepository {

    override suspend fun getProfile(): UserProfile {
        seedProfileIfNeeded()

        val profile = userProfileDao.getProfile()!!

        return profile.toDomain()
    }

    override suspend fun addXp(amount: Int) {

        val profile = userProfileDao.getProfile() ?: return

        val updatedProfile = profile.copy(
            xp = profile.xp + amount
        )

        userProfileDao.updateProfile(updatedProfile)
    }

    override suspend fun recordLessonCompleted() {

        val profile = userProfileDao.getProfile() ?: return
        val today = LocalDate.now().toEpochDay()

        val newStreak = when (profile.lastActiveDay) {
            today -> profile.streak
            today - 1 -> profile.streak + 1
            else -> 1
        }

        val updatedProfile = profile.copy(
            streak = newStreak,
            longestStreak = maxOf(profile.longestStreak, newStreak),
            lastActiveDay = today
        )
        userProfileDao.updateProfile(updatedProfile)
    }

    override fun observeProfile(): Flow<UserProfile> =
        userProfileDao.observeProfile()
            .onStart { seedProfileIfNeeded() }   // create the profile first if missing
            .filterNotNull()                     // skip the empty moment before that
            .map { entity -> entity.toDomain() }
    private suspend fun seedProfileIfNeeded() {
        if (userProfileDao.getProfile() == null) {
            userProfileDao.insertProfile(
                UserProfileSeedData.defaultProfile.toEntity()
            )
        }
    }
}