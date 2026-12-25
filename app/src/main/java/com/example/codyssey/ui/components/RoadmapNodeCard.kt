package com.example.codyssey.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Code
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.codyssey.model.LessonState
import com.example.codyssey.ui.shapes.HexagonShape
import com.example.codyssey.ui.theme.CodysseyTheme

@Composable
fun RoadmapNode(
    title: String,
    state: LessonState,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val icon = when (state) {
        LessonState.Completed -> Icons.Filled.Check
        LessonState.Current -> Icons.Filled.Code
        LessonState.Locked -> Icons.Filled.Lock
    }

    // 3. Completed is calmer, current is the bright one
    val containerColor = when (state) {
        LessonState.Completed -> MaterialTheme.colorScheme.secondaryContainer
        LessonState.Current -> MaterialTheme.colorScheme.primary
        LessonState.Locked -> MaterialTheme.colorScheme.surfaceVariant
    }

    val contentColor = when (state) {
        LessonState.Completed -> MaterialTheme.colorScheme.onSecondaryContainer
        LessonState.Current -> MaterialTheme.colorScheme.onPrimary
        LessonState.Locked -> MaterialTheme.colorScheme.onSurfaceVariant
    }

    // 2. Locked nodes get an outline instead of a grey fill
    val border = if (state == LessonState.Locked) {
        BorderStroke(2.dp, MaterialTheme.colorScheme.outline)
    } else null

    // 1. Outer Column: hexagon on top, name underneath
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Surface(
            onClick = onClick,
            shape = HexagonShape(),
            color = containerColor,
            contentColor = contentColor,
            border = border,
            // the caller's modifier goes on the hexagon, so path lines aim at its center
            modifier = modifier
                .shadow(
                    elevation = if (state == LessonState.Current) 12.dp else 0.dp,
                    shape = HexagonShape(),
                    clip = false
                )
                .size(88.dp)
        ) {
            Box(contentAlignment = Alignment.Center) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    modifier = Modifier.size(32.dp)
                )
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = title,
            style = MaterialTheme.typography.labelLarge,
            color = if (state == LessonState.Locked)
                MaterialTheme.colorScheme.onSurfaceVariant
            else
                MaterialTheme.colorScheme.onBackground,
            textAlign = TextAlign.Center,
            maxLines = 2,
            modifier = Modifier.width(120.dp)
        )
    }
}

@Preview(showBackground = true)
@Composable
fun CurrentRoadmapNodePreview() {
    CodysseyTheme {
        RoadmapNode(
            title = "Functions",
            state = LessonState.Current,
            onClick = { }
        )
    }
}