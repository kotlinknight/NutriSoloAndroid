package com.nutri.nutrisolo.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.nutri.nutrisolo.domain.feedback.DailyFeedbackLogic
import com.nutri.nutrisolo.domain.repository.NutrientRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class DashboardState(
    val totalProtein: Int = 0,
    val totalCarbs: Int = 0,
    val totalFats: Int = 0,
    val totalFiber: Int = 0,
    val targetProtein: Int = 60,
    val targetFiber: Int = 30,
    val feedbackMessage: String = ""
)

class MainViewModel(
    private val repository: NutrientRepository,
    private val feedbackLogic: DailyFeedbackLogic
) : ViewModel() {

    val dashboardState: StateFlow<DashboardState> = repository.getTodayConsumables()
        .map { consumables ->
            val totalProtein = consumables.sumOf { it.protein }
            val totalCarbs = consumables.sumOf { it.carbs }
            val totalFats = consumables.sumOf { it.fats }
            val totalFiber = consumables.sumOf { it.fiber }

            val feedback = feedbackLogic.getFeedback(
                currentProtein = totalProtein,
                targetProtein = 60,
                currentFiber = totalFiber,
                targetFiber = 30
            )

            DashboardState(
                totalProtein = totalProtein,
                totalCarbs = totalCarbs,
                totalFats = totalFats,
                totalFiber = totalFiber,
                feedbackMessage = feedback
            )
        }.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = DashboardState()
        )

    fun logMeal(name: String, protein: Int, carbs: Int, fats: Int, fiber: Int) {
        viewModelScope.launch {
            repository.addConsumable(
                name = name,
                protein = protein,
                carbs = carbs,
                fats = fats,
                fiber = fiber
            )
        }
    }

    class Factory(
        private val repository: NutrientRepository,
        private val feedbackLogic: DailyFeedbackLogic
    ) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            if (modelClass.isAssignableFrom(MainViewModel::class.java)) {
                return MainViewModel(repository, feedbackLogic) as T
            }
            throw IllegalArgumentException("Unknown ViewModel class")
        }
    }
}
