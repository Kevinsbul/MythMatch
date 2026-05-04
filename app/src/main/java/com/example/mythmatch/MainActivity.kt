package com.example.mythmatch

import android.os.Bundle
import android.view.View
import android.widget.TextView
import android.widget.Button
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AlertDialog

class MainActivity : AppCompatActivity() {

    private val viewModel: QuizViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val btnAction = findViewById<Button>(R.id.btnAction)
        val btnHack = findViewById<Button>(R.id.btnHack)
        val btnMyth = findViewById<Button>(R.id.btnMyth)
        val btnHome = findViewById<Button>(R.id.btnHome)

        btnAction.setOnClickListener {
            when (btnAction.text.toString()) {
                "Start" -> showFlashcardScreen()
                "Next" -> {
                    if (viewModel.nextQuestion()) {
                        updateQuestionUI()
                    } else {
                        showScoreScreen()
                    }
                }
                "Review" -> {
                    val reviewSummary = viewModel.reviewList.joinToString("\n\n")
                    AlertDialog.Builder(this)
                        .setTitle("Review Your Hacks")
                        .setMessage(reviewSummary)
                        .setPositiveButton("OK") { dialog, _ -> dialog.dismiss() }
                        .show()
                }
            }
        }

        // Home Button Logic: Resets the quiz and UI
        btnHome.setOnClickListener {
            resetToHome()
        }

        btnHack.setOnClickListener { handleAnswer(true) }
        btnMyth.setOnClickListener { handleAnswer(false) }
    }

    private fun handleAnswer(choice: Boolean) {
        val feedback = viewModel.checkAnswer(choice)
        val txtFeedback = findViewById<TextView>(R.id.txtFeedback)
        val btnAction = findViewById<Button>(R.id.btnAction)

        txtFeedback.text = feedback
        txtFeedback.setTextColor(if (feedback.contains("Correct")) 0xFF388E3C.toInt() else 0xFFD32F2F.toInt())
        txtFeedback.visibility = View.VISIBLE
        btnAction.visibility = View.VISIBLE
        btnAction.text = "Next"
    }

    private fun showFlashcardScreen() {
        findViewById<View>(R.id.txtTitle).visibility = View.GONE
        findViewById<View>(R.id.txtDescription).visibility = View.GONE
        findViewById<View>(R.id.txtQuestion).visibility = View.VISIBLE
        findViewById<View>(R.id.layoutButtons).visibility = View.VISIBLE
        findViewById<View>(R.id.btnHome).visibility = View.GONE
        updateQuestionUI()
    }

    private fun updateQuestionUI() {
        findViewById<TextView>(R.id.txtQuestion).text = viewModel.getCurrentQuestion().statement
        findViewById<View>(R.id.txtFeedback).visibility = View.GONE
        findViewById<View>(R.id.btnAction).visibility = View.GONE
    }

    private fun showScoreScreen() {
        val finalMsg = if (viewModel.score > 2) "Master Hacker!" else "Stay Safe Online!"
        val txtTitle = findViewById<TextView>(R.id.txtTitle)
        val txtDescription = findViewById<TextView>(R.id.txtDescription)

        txtTitle.text = "Score: ${viewModel.score}/${viewModel.questions.size}"
        txtTitle.visibility = View.VISIBLE
        txtDescription.text = finalMsg
        txtDescription.visibility = View.VISIBLE

        findViewById<View>(R.id.txtQuestion).visibility = View.GONE
        findViewById<View>(R.id.layoutButtons).visibility = View.GONE
        findViewById<View>(R.id.txtFeedback).visibility = View.GONE

        findViewById<Button>(R.id.btnAction).apply {
            text = "Review"
            visibility = View.VISIBLE
        }
        findViewById<Button>(R.id.btnHome).visibility = View.VISIBLE
    }

    private fun resetToHome() {
        // Reset ViewModel data
        viewModel.currentIndex = 0
        viewModel.score = 0
        viewModel.reviewList.clear()

        // Reset UI
        findViewById<TextView>(R.id.txtTitle).text = "MythMatch"
        findViewById<TextView>(R.id.txtDescription).text = "Test your common sense and learn useful shortcuts!"
        findViewById<TextView>(R.id.txtTitle).visibility = View.VISIBLE
        findViewById<TextView>(R.id.txtDescription).visibility = View.VISIBLE
        findViewById<Button>(R.id.btnAction).text = "Start"
        findViewById<Button>(R.id.btnAction).visibility = View.VISIBLE
        findViewById<Button>(R.id.btnHome).visibility = View.GONE
    }
}