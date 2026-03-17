package com.nutri.nutrisolo.data.repository

import com.nutri.nutrisolo.data.local.DailyConsumable
import com.nutri.nutrisolo.data.local.DailyConsumableDao
import com.nutri.nutrisolo.domain.repository.NutrientRepository
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.withContext
import java.util.Calendar

class OfflineFirstNutrientRepository(
    private val dao: DailyConsumableDao,
    private val ioDispatcher: CoroutineDispatcher = Dispatchers.IO
) : NutrientRepository {

    override fun getTodayConsumables(): Flow<List<DailyConsumable>> {
        val calendar = Calendar.getInstance()
        calendar.set(Calendar.HOUR_OF_DAY, 0)
        calendar.set(Calendar.MINUTE, 0)
        calendar.set(Calendar.SECOND, 0)
        calendar.set(Calendar.MILLISECOND, 0)
        val startOfDay = calendar.timeInMillis

        calendar.set(Calendar.HOUR_OF_DAY, 23)
        calendar.set(Calendar.MINUTE, 59)
        calendar.set(Calendar.SECOND, 59)
        calendar.set(Calendar.MILLISECOND, 999)
        val endOfDay = calendar.timeInMillis

        return dao.getConsumablesForDay(startOfDay, endOfDay)
    }

    override suspend fun addConsumable(
        name: String,
        protein: Int,
        carbs: Int,
        fats: Int,
        fiber: Int,
        timestamp: Long
    ) = withContext(ioDispatcher) {
        val consumable = DailyConsumable(
            name = name,
            protein = protein,
            carbs = carbs,
            fats = fats,
            fiber = fiber,
            timestamp = timestamp
        )
        dao.insertConsumable(consumable)
    }
}
