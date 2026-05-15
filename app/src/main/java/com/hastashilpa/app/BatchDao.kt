package com.hastashilpa.app

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface BatchDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertBatch(batch: BatchEntity)

    @Query("SELECT * FROM batch_table ORDER BY id DESC")
    fun getAllBatches(): Flow<List<BatchEntity>>

    @Query("DELETE FROM batch_table WHERE id = :id")
    suspend fun deleteBatch(id: Int)
}