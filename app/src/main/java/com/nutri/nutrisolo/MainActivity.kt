package com.nutri.nutrisolo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.ViewModelProvider
import com.nutri.nutrisolo.data.local.NutrientDatabase
import com.nutri.nutrisolo.data.repository.OfflineFirstNutrientRepository
import com.nutri.nutrisolo.domain.feedback.DailyFeedbackLogic
import com.nutri.nutrisolo.ui.MainDashboard
import com.nutri.nutrisolo.ui.MainViewModel
import com.nutri.nutrisolo.ui.theme.NutriSoloTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        // Manual Dependency Injection for MVP
        val database = NutrientDatabase.getDatabase(this)
        val repository = OfflineFirstNutrientRepository(database.dailyConsumableDao())
        val feedbackLogic = DailyFeedbackLogic()
        
        val viewModelFactory = MainViewModel.Factory(repository, feedbackLogic)
        val viewModel = ViewModelProvider(this, viewModelFactory)[MainViewModel::class.java]

        setContent {
            NutriSoloTheme {
                MainDashboard(viewModel = viewModel)
            }
        }
    }
}