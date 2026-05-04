package com.example.mythmatch

import androidx.lifecycle.ViewModel

data class Flashcard(
    val statement: String,
    val isHack: Boolean,
    val explanation: String
)

class QuizViewModel : ViewModel() {
    val questions = listOf(
        Flashcard("Putting a wet phone in rice speeds up drying.", false, "Rice blocks airflow and introduces dust."),
        Flashcard("Vinegar and baking soda can help clear minor drain clogs.", true, "The fizzing reaction helps dislodge debris."),
        Flashcard("Batteries last longer if you keep them in the fridge.", false, "Cold can actually reduce battery life and cause corrosion."),
        Flashcard("A piece of charcoal in the fridge removes odors.", true, "Activated charcoal is highly porous and absorbs smells.")
    )

    var currentIndex = 0
    var score = 0
    var isAnswered = false
    val reviewList = mutableListOf<String>()

    fun getCurrentQuestion() = questions[currentIndex]

    fun checkAnswer(userChoice: Boolean): String {
        isAnswered = true
        val current = questions[currentIndex]
        val correct = userChoice == current.isHack

        if (correct) score++

        // Save for the Review Screen
        reviewList.add("${current.statement}\nResult: ${if (correct) "✅" else "❌"}\nFact: ${current.explanation}")

        return if (correct) "Correct! That's a real time-saver!"
        else "Wrong! That's just an urban myth."
    }

    fun nextQuestion(): Boolean {
        if (currentIndex < questions.size - 1) {
            currentIndex++
            isAnswered = false
            return true
        }
        return false
    }
}