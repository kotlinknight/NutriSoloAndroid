package com.nutri.nutrisolo.data.repository

import com.nutri.nutrisolo.data.local.DailyConsumable
import com.nutri.nutrisolo.domain.repository.NutrientRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.map

class FakeNutrientRepository : NutrientRepository {
    private val consumablesFlow = MutableStateFlow<List<DailyConsumable>>(emptyList())
    private var idCounter = 1L

    override fun getTodayConsumables(): Flow<List<DailyConsumable>> {
        val startOfDay = getStartOfDay()
        val endOfDay = getEndOfDay()
        
        return consumablesFlow.map { list ->
            list.filter { it.timestamp in startOfDay..endOfDay }
                .sortedByDescending { it.timestamp }
        }
    }

    override suspend fun addConsumable(
        name: String,
        protein: Int,
        carbs: Int,
        fats: Int,
        fiber: Int,
        timestamp: Long
    ) {
        val newConsumable = DailyConsumable(
            id = idCounter++,
            name = name,
            protein = protein,
            carbs = carbs,
            fats = fats,
            fiber = fiber,
            timestamp = timestamp
        )
        val currentList = consumablesFlow.value
        consumablesFlow.value = currentList + newConsumable
    }

    private fun getStartOfDay(): Long {
        val calendar = java.util.Calendar.getInstance()
        calendar.set(java.util.Calendar.HOUR_OF_DAY, 0)
        calendar.set(java.util.Calendar.MINUTE, 0)
        calendar.set(java.util.Calendar.SECOND, 0)
        calendar.set(java.util.Calendar.MILLISECOND, 0)
        return calendar.timeInMillis
    }

    private fun getEndOfDay(): Long {
        val calendar = java.util.Calendar.getInstance()
        calendar.set(java.util.Calendar.HOUR_OF_DAY, 23)
        calendar.set(java.util.Calendar.MINUTE, 59)
        calendar.set(java.util.Calendar.SECOND, 59)
        calendar.set(java.util.Calendar.MILLISECOND, 999)
        return calendar.timeInMillis
    }
}
