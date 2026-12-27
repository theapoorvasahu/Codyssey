package com.example.codyssey.ui.screens.lesson

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.lazy.items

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

    val blocks = remember(lesson.content) { parseLessonContent(lesson.content) }


    Column(modifier = modifier.fillMaxSize().padding(innerPadding)){
        LazyColumn(
            modifier = Modifier
                .weight(1f)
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

            items(blocks) { block ->
                when (block) {
                    is ContentBlock.Paragraph -> {
                        Text(
                            text = block.text,
                            style = MaterialTheme.typography.bodyLarge
                        )
                    }
                    is ContentBlock.Code -> {
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = MaterialTheme.colorScheme.surfaceVariant,
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                            modifier = Modifier.    fillMaxWidth()
                        ) {
                            Text(
                                text = block.code,
                                fontFamily = FontFamily.Monospace,
                                color = MaterialTheme.colorScheme.onSurface,
                                style = MaterialTheme.typography.bodyMedium,
                                modifier = Modifier
                                    .horizontalScroll(rememberScrollState())
                                    .padding(16.dp)
                            )
                        }
                    }
                }
            }


        }

        Button(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp).height(56.dp),
            onClick = {
                lessonViewModel.completeLesson(lesson.id)
                onLessonCompleted()
            }
        ) {
            Text("Complete Lesson")
        }
    }

}