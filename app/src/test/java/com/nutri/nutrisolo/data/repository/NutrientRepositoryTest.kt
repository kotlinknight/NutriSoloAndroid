package com.nutri.nutrisolo.data.repository

import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import java.util.Calendar

class NutrientRepositoryTest {

    private lateinit var repository: FakeNutrientRepository

    @Before
    fun setup() {
        repository = FakeNutrientRepository()
    }

    @Test
    fun `getTodayConsumables initially returns empty list`() = runTest {
        val consumables = repository.getTodayConsumables().first()
        assertTrue("Initially list should be empty", consumables.isEmpty())
    }

    @Test
    fun `addConsumable adds to today's list if timestamp is today`() = runTest {
        repository.addConsumable("Apple", 0, 14, 0, 3)
        val consumables = repository.getTodayConsumables().first()
        
        assertEquals(1, consumables.size)
        assertEquals("Apple", consumables[0].name)
        assertEquals(14, consumables[0].carbs)
    }

    @Test
    fun `getTodayConsumables does not return consumables from yesterday`() = runTest {
        val calendar = Calendar.getInstance()
        calendar.add(Calendar.DAY_OF_YEAR, -1)
        val yesterday = calendar.timeInMillis

        repository.addConsumable("Apple", 0, 14, 0, 3, timestamp = yesterday)
        val consumables = repository.getTodayConsumables().first()
        
        assertTrue("Yesterday's item should not be in today's list", consumables.isEmpty())
    }
}
