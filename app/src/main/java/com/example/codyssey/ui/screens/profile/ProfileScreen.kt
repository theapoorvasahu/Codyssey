package com.example.codyssey.ui.screens.profile

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.codyssey.data.settings.ThemeMode
import com.example.codyssey.ui.components.AchievementCard
import com.example.codyssey.ui.components.ProfileHeader
import com.example.codyssey.ui.components.SettingsSection
import com.example.codyssey.ui.components.StatCard
import com.example.codyssey.ui.settings.ThemeViewModel
import com.example.codyssey.ui.theme.CodysseyTheme

@OptIn(ExperimentalMaterial3Api::class)

@Composable
fun ProfileScreen(
    innerPadding: PaddingValues,
    modifier: Modifier = Modifier,
    viewModel: ProfileViewModel = hiltViewModel(),
    themeViewModel: ThemeViewModel = hiltViewModel()
) {

    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val themeMode by themeViewModel.themeMode.collectAsStateWithLifecycle()

    ProfileContent(
        uiState = uiState,
        themeMode = themeMode,
        onThemeModeChange = themeViewModel::setThemeMode,
        innerPadding = innerPadding,
        modifier = modifier
    )
}
@Composable
private fun ProfileContent(
    uiState: ProfileUiState,
    themeMode: ThemeMode,
    onThemeModeChange: (ThemeMode) -> Unit,
    innerPadding: PaddingValues,
    modifier: Modifier = Modifier
) {

    val profile = uiState.profile

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .padding(innerPadding)
            .padding(horizontal = 16.dp),
        contentPadding = PaddingValues(
            top = 20.dp,
            bottom = 20.dp
        ),
        verticalArrangement = Arrangement.spacedBy(16.dp),

        ){

        item {
            Text(
                text = "Profile",
                style = MaterialTheme.typography.headlineLarge,
                fontWeight = FontWeight.Bold
            )
        }

        item {
            ProfileHeader(
                name = profile?.name ?: "",
                level = uiState.level,
                xp = profile?.xp ?: 0,
                nextLevelXp = uiState.nextLevelXp,
                streak = profile?.streak ?: 0
            )
        }

        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                StatCard(
                    modifier = Modifier.weight(1f),
                    title = "Lessons",
                    value = uiState.lessonsCompleted.toString()
                )

                StatCard(
                    modifier = Modifier.weight(1f),
                    title = "XP",
                    value = (profile?.xp ?: 0).toString()
                )
            }
        }

        item {
            StatCard(
                modifier = Modifier.fillMaxWidth(),
                title = "Achievements",
                value = "${uiState.achievements.count { it.unlocked }}/${uiState.achievements.size}"
            )
        }



        item {
            Text(
                text = "Achievements",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold
            )
            Column(
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                uiState.achievements.forEach { achievement ->
                    AchievementCard(
                        title = achievement.title,
                        description = achievement.description,
                        unlocked = achievement.unlocked
                    )
                }
            }
        }

        item {
            Spacer(Modifier.height(8.dp))
            SettingsSection(
                themeMode = themeMode,
                onThemeModeChange = onThemeModeChange
            )
        }

    }
}



