package com.nutri.nutrisolo.domain.repository

import com.nutri.nutrisolo.data.local.DailyConsumable
import kotlinx.coroutines.flow.Flow

interface NutrientRepository {
    fun getTodayConsumables(): Flow<List<DailyConsumable>>
    
    suspend fun addConsumable(
        name: String,
        protein: Int,
        carbs: Int,
        fats: Int,
        fiber: Int,
        timestamp: Long = System.currentTimeMillis()
    )
}
