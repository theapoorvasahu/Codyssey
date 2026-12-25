package com.example.codyssey.ui.screens.journey

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.layout.positionInRoot
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.codyssey.model.LessonState
import com.example.codyssey.ui.components.JourneyPath
import com.example.codyssey.ui.components.RoadmapNode
import kotlinx.coroutines.launch


@Composable
fun JourneyScreen(
    onLessonClick: (Int) -> Unit,
    journeyViewModel: JourneyViewModel,
    innerPadding: PaddingValues,
    modifier: Modifier = Modifier
){



    val uiState by journeyViewModel.uiState.collectAsStateWithLifecycle()

    val scope = rememberCoroutineScope()

    val nodeCenters = remember {
        mutableStateListOf<Offset>()
    }



    Box(
        modifier = modifier
            .fillMaxSize()

    ){
        JourneyPath(
            modifier = Modifier.fillMaxSize(),
            nodeCenters = nodeCenters,
            nodeRadius = 48f
        )

        LazyColumn(
            modifier = modifier
                .fillMaxSize()
                .padding(16.dp),
            contentPadding = PaddingValues(
                top = innerPadding.calculateTopPadding() + 20.dp,
                bottom = innerPadding.calculateBottomPadding() + 20.dp
            ),
            verticalArrangement = Arrangement.spacedBy(32.dp)
        ) {

            item {
                Text(
                    text = "Journey",
                    style = MaterialTheme.typography.headlineLarge,
                    fontWeight = FontWeight.Bold
                )
            }

            if (uiState.roadmapNodes.isEmpty()) {
                item { Text("Content coming soon") }
            }

            itemsIndexed(uiState.roadmapNodes) { index, roadmapNode ->

                val showBanner = index == 0 || uiState.roadmapNodes[index - 1].unit != roadmapNode.unit

                Column {
                    if (showBanner) {
                        Surface(
                            shape = RoundedCornerShape(50),
                            color = MaterialTheme.colorScheme.secondaryContainer,
                            contentColor = MaterialTheme.colorScheme.onSecondaryContainer,
                            modifier = Modifier.padding(bottom = 16.dp)
                        ) {
                            Text(
                                text = roadmapNode.unit.uppercase(),
                                style = MaterialTheme.typography.labelLarge,
                                letterSpacing = 1.5.sp,
                                modifier = Modifier.padding(horizontal = 16.dp, vertical = 6.dp)
                            )
                        }
                    }

                    Box(
                        modifier = Modifier
                            .fillMaxWidth(),
                        contentAlignment =
                            if (index % 2 == 0)
                                Alignment.CenterStart
                            else
                                Alignment.CenterEnd
                    ) {

                        RoadmapNode(
                            modifier = Modifier.onGloballyPositioned { coordinates ->
                                val position = coordinates.positionInRoot()
                                val size = coordinates.size

                                val center = Offset(
                                    x = position.x + size.width / 2f,
                                    y = position.y + size.height / 2f
                                )
                                if(index < nodeCenters.size){
                                    nodeCenters[index] = center
                                }
                                else{
                                    nodeCenters.add(center)
                                }
                            },
                            title = roadmapNode.title,
                            state = roadmapNode.state,
                            onClick = {
                                if (roadmapNode.state == LessonState.Current) {

                                    scope.launch {
                                        val lessonId = journeyViewModel.getNextLessonId(roadmapNode.id)
                                        if (lessonId != null) {
                                            onLessonClick(lessonId)
                                        }
                                    }
                                }
                            }
                        )
                    }
                }

            }
        }
    }
}



