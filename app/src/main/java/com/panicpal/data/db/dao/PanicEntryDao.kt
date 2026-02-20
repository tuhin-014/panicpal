package com.panicpal.data.db.dao

import androidx.room.*
import com.panicpal.data.db.entity.PanicEntry
import kotlinx.coroutines.flow.Flow

@Dao
interface PanicEntryDao {
    @Query("SELECT * FROM panic_entries ORDER BY timestamp DESC")
    fun getAll(): Flow<List<PanicEntry>>

    @Query("SELECT * FROM panic_entries WHERE timestamp >= :since ORDER BY timestamp DESC")
    fun getSince(since: Long): Flow<List<PanicEntry>>

    @Query("SELECT * FROM panic_entries ORDER BY timestamp DESC LIMIT 1")
    suspend fun getLatest(): PanicEntry?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(entry: PanicEntry)

    @Delete
    suspend fun delete(entry: PanicEntry)

    @Query("DELETE FROM panic_entries")
    suspend fun deleteAll()
}
