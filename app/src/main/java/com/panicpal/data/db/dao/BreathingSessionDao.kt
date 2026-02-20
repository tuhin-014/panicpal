package com.panicpal.data.db.dao

import androidx.room.*
import com.panicpal.data.db.entity.BreathingSession
import kotlinx.coroutines.flow.Flow

@Dao
interface BreathingSessionDao {
    @Query("SELECT * FROM breathing_sessions ORDER BY completedAt DESC")
    fun getAll(): Flow<List<BreathingSession>>

    @Query("SELECT COUNT(*) FROM breathing_sessions WHERE completed = 1")
    fun getCompletedCount(): Flow<Int>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(session: BreathingSession)

    @Query("DELETE FROM breathing_sessions")
    suspend fun deleteAll()
}
