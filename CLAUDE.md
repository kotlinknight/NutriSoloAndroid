# NutriSolo Project

## Overview
"NutriSolo" is an Android app for independent living focused on tracking daily nutrient intake and providing feedback. 

## Technology Stack
- **UI Platform**: Jetpack Compose exclusively with Material Design 3.
- **State Management**: StateFlow and ViewModel (Kotlin Flows).
- **Architecture**: Repository Pattern with Room Database for local-first storage.
- **Language**: Kotlin.
- **Testing**: Fake-first TDD approach for Repository and logic components.

## Core Features (MVP)
- **Data Entity**: `DailyConsumable` (id, name, protein, carbs, fats, fiber, timestamp).
- **MainDashboard**: Summarizes today's total nutrients against daily targets (Protein 60g, Fiber 30g).
- **Log Meal**: Simple form to manually enter grams of nutrients.
- **Daily Feedback**: Logic class providing string recommendations based on nutrient totals.

## Key Principles
- **Main-Safety**: Ensure all repository suspending functions and flow collections are main-safe. Using Dispatchers.IO for database operations.
- **Fake-First TDD**: Implement Fake repositories and unit tests before actual Room implementations.
- **UX**: Follow Material 3 guidelines (spacing, targets, typography).
