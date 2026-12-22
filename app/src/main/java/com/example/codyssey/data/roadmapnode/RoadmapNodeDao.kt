package com.example.codyssey.data.roadmapnode

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface RoadmapNodeDao {

    @Query("SELECT * FROM roadmap_nodes")
    suspend fun getRoadmapNodes(): List<RoadmapNodeEntity>

    @Query("SELECT * FROM roadmap_nodes WHERE questId = :questId")
    fun observeRoadmapNodes(questId: Int): Flow<List<RoadmapNodeEntity>>

    @Query("SELECT * FROM roadmap_nodes WHERE id = :id")
    suspend fun getRoadmapNode(id: Int): RoadmapNodeEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertRoadmapNodes(nodes: List<RoadmapNodeEntity>)

    @Update
    suspend fun updateRoadmapNode(node: RoadmapNodeEntity)

    @Query("SELECT COUNT(*) FROM roadmap_nodes")
    suspend fun getRoadmapNodeCount(): Int
}