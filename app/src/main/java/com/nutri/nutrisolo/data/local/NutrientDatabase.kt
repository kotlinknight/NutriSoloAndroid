package com.nutri.nutrisolo.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(entities = [DailyConsumable::class], version = 1, exportSchema = false)
abstract class NutrientDatabase : RoomDatabase() {

    abstract fun dailyConsumableDao(): DailyConsumableDao

    companion object {
        @Volatile
        private var INSTANCE: NutrientDatabase? = null

        fun getDatabase(context: Context): NutrientDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    NutrientDatabase::class.java,
                    "nutrient_database"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}
