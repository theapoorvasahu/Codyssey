package com.example.codyssey.ui.screens.lesson

sealed interface ContentBlock {
    data class Paragraph(val text: String) : ContentBlock
    data class Code(val code: String) : ContentBlock
}
fun parseLessonContent(content: String): List<ContentBlock> {
    val blocks = mutableListOf<ContentBlock>()
    val pieces = content.split("```")

    pieces.forEachIndexed { index, piece ->
        val text = piece.trim()          // drop the blank lines around fences
        if (text.isBlank()) return@forEachIndexed   // skip empty pieces

        if (index % 2 == 1) {            // odd index = between fences = code
            blocks.add(ContentBlock.Code(text))
        } else {
            blocks.add(ContentBlock.Paragraph(text))
        }
    }
    return blocks
}