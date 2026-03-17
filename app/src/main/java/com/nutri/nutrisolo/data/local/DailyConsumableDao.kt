package com.nutri.nutrisolo.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface DailyConsumableDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    fun insertConsumable(consumable: DailyConsumable)

    @Query("SELECT * FROM daily_consumable WHERE timestamp >= :startOfDay AND timestamp <= :endOfDay ORDER BY timestamp DESC")
    fun getConsumablesForDay(startOfDay: Long, endOfDay: Long): Flow<List<DailyConsumable>>
}
