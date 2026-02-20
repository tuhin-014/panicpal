package com.panicpal.data.db.dao

import androidx.room.*
import com.panicpal.data.db.entity.DailyCheckIn
import kotlinx.coroutines.flow.Flow

@Dao
interface DailyCheckInDao {
    @Query("SELECT * FROM daily_checkins ORDER BY date DESC")
    fun getAll(): Flow<List<DailyCheckIn>>

    @Query("SELECT * FROM daily_checkins WHERE date >= :since ORDER BY date ASC")
    fun getSince(since: Long): Flow<List<DailyCheckIn>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(checkIn: DailyCheckIn)

    @Delete
    suspend fun delete(checkIn: DailyCheckIn)

    @Query("DELETE FROM daily_checkins")
    suspend fun deleteAll()
}
