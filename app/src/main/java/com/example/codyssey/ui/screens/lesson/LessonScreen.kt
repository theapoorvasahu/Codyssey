package com.example.codyssey.ui.screens.lesson

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun LessonScreen(
    lessonId: Int,
    lessonViewModel: LessonViewModel,
    innerPadding: PaddingValues,
    onLessonCompleted: () -> Unit,
    modifier: Modifier = Modifier
){

    val uiState = lessonViewModel.uiState.collectAsState().value
    val lesson = lessonViewModel.getLesson(lessonId)

    if (lesson == null) return

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .padding(innerPadding)
            .padding(horizontal = 16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        contentPadding = PaddingValues(vertical = 20.dp)
    ) {
        item {
            Text(
                text = lesson.title,
                style = MaterialTheme.typography.headlineMedium
            )
        }

        item {
            Surface(
                shape = RoundedCornerShape(50),
                color = MaterialTheme.colorScheme.tertiary
            ) {
                Text(
                    text = "+${lesson.xpReward} XP",
                    style = MaterialTheme.typography.labelLarge,
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp)
                )
            }
        }

        item {
            Text(
                text = lesson.content,
                style = MaterialTheme.typography.bodyLarge
            )
        }

        item {
            Button(
                onClick = {
                    lessonViewModel.completeLesson(lesson.id)
                    onLessonCompleted()
                }
            ) {
                Text("Complete Lesson")
            }
        }
    }
}