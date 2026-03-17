package com.nutri.nutrisolo.domain.feedback

class DailyFeedbackLogic {
    fun getFeedback(
        currentProtein: Int, targetProtein: Int,
        currentFiber: Int, targetFiber: Int
    ): String {
        val proteinDiff = targetProtein - currentProtein
        val fiberDiff = targetFiber - currentFiber

        return buildString {
            if (proteinDiff > 0) {
                append("Need ${proteinDiff}g more protein today. ")
            } else {
                append("Protein target met! ")
            }

            if (fiberDiff > 0) {
                append("Need ${fiberDiff}g more fiber today.")
            } else {
                append("Fiber target met!")
            }
        }.trim()
    }
}
