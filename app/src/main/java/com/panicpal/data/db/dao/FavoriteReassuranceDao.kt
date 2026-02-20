package com.panicpal.data.db.dao

import androidx.room.*
import com.panicpal.data.db.entity.FavoriteReassurance
import kotlinx.coroutines.flow.Flow

@Dao
interface FavoriteReassuranceDao {
    @Query("SELECT * FROM favorite_reassurances ORDER BY favoritedAt DESC")
    fun getAll(): Flow<List<FavoriteReassurance>>

    @Query("SELECT messageIndex FROM favorite_reassurances")
    fun getFavoriteIndices(): Flow<List<Int>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(fav: FavoriteReassurance)

    @Query("DELETE FROM favorite_reassurances WHERE messageIndex = :index")
    suspend fun deleteByIndex(index: Int)

    @Query("DELETE FROM favorite_reassurances")
    suspend fun deleteAll()
}
