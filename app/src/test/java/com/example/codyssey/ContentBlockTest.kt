package com.example.codyssey

import com.example.codyssey.ui.screens.lesson.ContentBlock
import com.example.codyssey.ui.screens.lesson.parseLessonContent
import org.junit.Assert.assertEquals
import org.junit.Test

class ContentBlockTest {

    @Test
    fun noFences_givesOneParagraph() {
        // Arrange
        val content = "Just some text."

        // Act
        val blocks = parseLessonContent(content)

        // Assert
        assertEquals(listOf(ContentBlock.Paragraph("Just some text.")), blocks)
    }

    @Test
    fun textCodeText_givesThreeBlocksInOrder() {
        // Arrange
        val content = "Intro\n```\nval x = 1\n```\nOutro"

        // Act
        val blocks = parseLessonContent(content)

        // Assert
        val expected = listOf(
            ContentBlock.Paragraph("Intro"),
            ContentBlock.Code("val x = 1"),
            ContentBlock.Paragraph("Outro")
        )
        assertEquals(expected, blocks)
    }

    @Test
    fun startsWithFence_skipsEmptyPiece(){
        val content = "```\nval x = 1\n```\nOutro"

        val blocks = parseLessonContent(content)

        val expected = listOf(
            ContentBlock.Code("val x = 1"),
            ContentBlock.Paragraph("Outro")
        )
        assertEquals(expected, blocks)
    }
}