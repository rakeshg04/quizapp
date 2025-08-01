package com.example.quizaapp

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import com.example.quizaapp.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    private val questions = arrayOf(
        "What is the capital of India?",
        "Who developed Kotlin?",
        "Which year was Kotlin released?"
    )

    private val options = arrayOf(
        arrayOf("Mumbai", "Delhi", "Chennai"),
        arrayOf("Microsoft", "Google", "JetBrains"),
        arrayOf("2011", "2016", "2018")
    )

    private val answers = arrayOf(1, 2, 1)
    private var currentQuestionIndex = 0
    private var score = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        displayQuestion()

        binding.option1.setOnClickListener { checkAnswer(0) }
        binding.option2.setOnClickListener { checkAnswer(1) }
        binding.option3.setOnClickListener { checkAnswer(2) }

        binding.restartbutton.setOnClickListener {
            currentQuestionIndex = 0
            score = 0
            resetButtonColors()
            displayQuestion()
            binding.restartbutton.isEnabled = false
        }
    }

    private fun checkAnswer(selectedIndex: Int) {
        resetButtonColors()
        if (selectedIndex == answers[currentQuestionIndex]) {
            highlightCorrect(selectedIndex)
            score++
        } else {
            highlightWrong(selectedIndex)
            highlightCorrect(answers[currentQuestionIndex])
        }

        currentQuestionIndex++
        if (currentQuestionIndex < questions.size) {
            displayQuestion()
        } else {
            showScore()
        }
    }

    private fun highlightCorrect(index: Int) {
        val green = ContextCompat.getColor(this, R.color.Green)
        when (index) {
            0 -> binding.option1.setBackgroundColor(green)
            1 -> binding.option2.setBackgroundColor(green)
            2 -> binding.option3.setBackgroundColor(green)
        }
    }

    private fun highlightWrong(index: Int) {
        val red = ContextCompat.getColor(this, R.color.Red)
        when (index) {
            0 -> binding.option1.setBackgroundColor(red)
            1 -> binding.option2.setBackgroundColor(red)
            2 -> binding.option3.setBackgroundColor(red)
        }
    }

    private fun resetButtonColors() {
        val ltGray = ContextCompat.getColor(this, R.color.LTGRAY)
        binding.option1.setBackgroundColor(ltGray)
        binding.option2.setBackgroundColor(ltGray)
        binding.option3.setBackgroundColor(ltGray)
    }

    private fun showScore() {
        Toast.makeText(this, "Your score: $score / ${questions.size}", Toast.LENGTH_LONG).show()
        binding.restartbutton.isEnabled = true
        binding.textView.text = "Quiz Completed!"
    }

    private fun displayQuestion() {
        binding.textView.text = questions[currentQuestionIndex]
        binding.option1.text = options[currentQuestionIndex][0]
        binding.option2.text = options[currentQuestionIndex][1]
        binding.option3.text = options[currentQuestionIndex][2]
    }
}
