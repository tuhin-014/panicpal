package com.panicpal.data.db.dao

import androidx.room.*
import com.panicpal.data.db.entity.LessonProgress
import kotlinx.coroutines.flow.Flow

@Dao
interface LessonProgressDao {
    @Query("SELECT * FROM lesson_progress ORDER BY lessonIndex ASC")
    fun getAll(): Flow<List<LessonProgress>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(progress: LessonProgress)

    @Query("DELETE FROM lesson_progress")
    suspend fun deleteAll()
}
