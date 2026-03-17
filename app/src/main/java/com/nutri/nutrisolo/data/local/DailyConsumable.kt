package com.nutri.nutrisolo.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "daily_consumable")
data class DailyConsumable(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val name: String,
    val protein: Int,
    val carbs: Int,
    val fats: Int,
    val fiber: Int,
    val timestamp: Long
)
