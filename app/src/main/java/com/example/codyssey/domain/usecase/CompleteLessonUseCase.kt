package com.example.codyssey.domain.usecase

import com.example.codyssey.domain.LessonRepository
import javax.inject.Inject

class CompleteLessonUseCase @Inject constructor(
    private val lessonRepository: LessonRepository
) {

    suspend operator fun invoke(
        lessonId: Int
    ) {
        lessonRepository.completeLesson(
            lessonId
        )
    }
}