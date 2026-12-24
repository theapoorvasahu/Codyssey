package com.example.codyssey.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.example.codyssey.data.lesson.LessonDao
import com.example.codyssey.data.lesson.LessonEntity
import com.example.codyssey.data.profile.UserProfileDao
import com.example.codyssey.data.profile.UserProfileEntity
import com.example.codyssey.data.quest.QuestDao
import com.example.codyssey.data.quest.QuestEntity
import com.example.codyssey.data.roadmapnode.RoadmapNodeDao
import com.example.codyssey.data.roadmapnode.RoadmapNodeEntity


@Database(
    entities = [
        LessonEntity::class,
        QuestEntity::class,
        UserProfileEntity::class,
        RoadmapNodeEntity::class
    ],
    version = 5
)
@TypeConverters(LessonStateConverter::class)
abstract class CodysseyDatabase : RoomDatabase() {

    abstract fun lessonDao(): LessonDao

    abstract fun userProfileDao(): UserProfileDao

    abstract fun questDao(): QuestDao

    abstract fun roadmapNodeDao(): RoadmapNodeDao
}