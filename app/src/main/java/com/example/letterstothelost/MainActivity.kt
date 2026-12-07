
package com.example.letterstothelost

import android.animation.AnimatorSet
import android.animation.ObjectAnimator
import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.view.View
import android.view.inputmethod.InputMethodManager
import android.widget.*
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    private var letterIndex = 0
    private var score = 0
    private var lives = 3
    private var playerName = "Postmaster"
    private var gameStarted = false
    private var answered = false
    private var selectedAnswer = ""
    private var sealTaps = 0
    private var secretUnlocked = false
    private var resultsOpened = false

    private lateinit var homeScreen: LinearLayout
    private lateinit var gameScreen: LinearLayout
    private lateinit var letterCard: LinearLayout
    private lateinit var playerNameInput: EditText
    private lateinit var highScoreText: TextView
    private lateinit var postmasterText: TextView
    private lateinit var progressText: TextView
    private lateinit var scoreText: TextView
    private lateinit var livesText: TextView
    private lateinit var letterProgress: ProgressBar
    private lateinit var dateText: TextView
    private lateinit var salutationText: TextView
    private lateinit var messageText: TextView
    private lateinit var signatureText: TextView
    private lateinit var waxSeal: TextView
    private lateinit var feedbackText: TextView
    private lateinit var nextButton: Button
    private lateinit var answerButtons: List<Button>

    private val letters = LetterRepository.letters

    private val preferences by lazy {
        getSharedPreferences("letters_game", MODE_PRIVATE)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        ViewCompat.setOnApplyWindowInsetsListener(
            findViewById(R.id.main)
        ) { view, insets ->
            val bars = insets.getInsets(
                WindowInsetsCompat.Type.systemBars()
            )
            view.setPadding(
                bars.left, bars.top,
                bars.right, bars.bottom
            )
            insets
        }

        bindViews()
        setupToolbar()

        playerNameInput.setText(
            preferences.getString("player_name", "")
        )

        findViewById<Button>(R.id.startButton)
            .setOnClickListener {
                startGame()
            }

        findViewById<Button>(R.id.instructionsButton)
            .setOnClickListener {
                showInstructions()
            }

        answerButtons.forEach { button ->
            button.setOnClickListener {
                submitAnswer(button.text.toString())
            }
        }

        nextButton.setOnClickListener {
            nextLetter()
        }

        waxSeal.setOnClickListener {
            handleWaxSeal()
        }

        if (savedInstanceState != null) {
            letterIndex = savedInstanceState.getInt("index")
            score = savedInstanceState.getInt("score")
            lives = savedInstanceState.getInt("lives", 3)
            playerName = savedInstanceState.getString(
                "name", "Postmaster"
            )
            gameStarted = savedInstanceState.getBoolean("started")
            answered = savedInstanceState.getBoolean("answered")
            selectedAnswer = savedInstanceState.getString(
                "selected", ""
            )
            sealTaps = savedInstanceState.getInt("sealTaps")
            secretUnlocked = savedInstanceState.getBoolean("secret")
            resultsOpened = savedInstanceState.getBoolean("results")
        }

        if (intent.getBooleanExtra("play_again", false)
            && savedInstanceState == null
        ) {
            startGame()
        } else if (gameStarted && !resultsOpened) {
            showGame()
            displayLetter(false)
        } else {
            showHome()
        }
    }

    private fun bindViews() {
        homeScreen = findViewById(R.id.homeScreen)
        gameScreen = findViewById(R.id.gameScreen)
        letterCard = findViewById(R.id.letterCard)
        playerNameInput = findViewById(R.id.playerNameInput)
        highScoreText = findViewById(R.id.highScoreText)
        postmasterText = findViewById(R.id.postmasterText)
        progressText = findViewById(R.id.progressText)
        scoreText = findViewById(R.id.scoreText)
        livesText = findViewById(R.id.livesText)
        letterProgress = findViewById(R.id.letterProgress)
        dateText = findViewById(R.id.dateText)
        salutationText = findViewById(R.id.salutationText)
        messageText = findViewById(R.id.messageText)
        signatureText = findViewById(R.id.signatureText)
        waxSeal = findViewById(R.id.waxSeal)
        feedbackText = findViewById(R.id.feedbackText)
        nextButton = findViewById(R.id.nextButton)

        answerButtons = listOf(
            findViewById(R.id.answerOne),
            findViewById(R.id.answerTwo),
            findViewById(R.id.answerThree)
        )
    }

    private fun setupToolbar() {
        val toolbar = findViewById<Toolbar>(R.id.toolbar)

        toolbar.title = "Ashbourne Post"
        toolbar.setTitleTextColor(getColor(R.color.cream))

        toolbar.menu.add("Instructions")
        toolbar.menu.add("Restart")
        toolbar.menu.add("Home")

        toolbar.setOnMenuItemClickListener { item ->
            when (item.title.toString()) {
                "Instructions" -> {
                    showInstructions()
                    true
                }

                "Restart" -> {
                    confirmRestart()
                    true
                }

                "Home" -> {
                    confirmHome()
                    true
                }

                else -> false
            }
        }
    }

    private fun showHome() {
        gameStarted = false
        homeScreen.visibility = View.VISIBLE
        gameScreen.visibility = View.GONE

        val highScore = preferences.getInt("high_score", 0)
        highScoreText.text = "Highest score: $highScore"
    }

    private fun showGame() {
        homeScreen.visibility = View.GONE
        gameScreen.visibility = View.VISIBLE
    }

    private fun startGame() {

        playerName = playerNameInput.text.toString()
            .trim()
            .ifBlank { "Postmaster" }

        preferences.edit()
            .putString("player_name", playerName)
            .apply()

        val keyboard = getSystemService(
            Context.INPUT_METHOD_SERVICE
        ) as InputMethodManager

        keyboard.hideSoftInputFromWindow(
            playerNameInput.windowToken, 0
        )

        playerNameInput.clearFocus()

        letterIndex = 0
        score = 0
        lives = 3
        answered = false
        selectedAnswer = ""
        sealTaps = 0
        secretUnlocked = false
        resultsOpened = false
        gameStarted = true

        showGame()
        displayLetter(true)
    }

    private fun displayLetter(animate: Boolean) {

        val letter = letters[letterIndex]

        postmasterText.text = "POSTMASTER $playerName"
        dateText.text = letter.date
        salutationText.text = letter.salutation
        messageText.text = letter.message
        signatureText.text = letter.signature

        answerButtons.forEachIndexed { index, button ->
            button.text = letter.recipients[index]
            button.isEnabled = !answered
            button.alpha = 1f
            button.setBackgroundResource(R.drawable.antique_button)
        }

        feedbackText.visibility = View.GONE
        nextButton.visibility = View.GONE

        updateStats()

        if (answered) {
            showAnswerFeedback()
        }

        if (animate) {
            animateLetter()
        }
    }

    private fun updateStats() {

        progressText.text =
            "Letter ${letterIndex + 1} of ${letters.size}"

        scoreText.text = "Score: $score"

        val hearts = "♥ ".repeat(lives) +
                "♡ ".repeat(3 - lives)

        livesText.text = "$hearts  ($lives lives remaining)"

        letterProgress.max = letters.size

        letterProgress.progress =
            letterIndex + if (answered) 1 else 0

        scoreText.contentDescription = "Current score: $score"
    }

    private fun submitAnswer(answer: String) {

        if (answered || !gameStarted) return

        answered = true
        selectedAnswer = answer

        val correct = letters[letterIndex].correctRecipient

        if (answer == correct) {
            score += 100
        } else {
            lives = (lives - 1).coerceAtLeast(0)
        }

        updateStats()
        showAnswerFeedback()

        feedbackText.announceForAccessibility(
            feedbackText.text
        )
    }

    private fun showAnswerFeedback() {

        val letter = letters[letterIndex]
        val correct = selectedAnswer == letter.correctRecipient

        answerButtons.forEach { button ->

            button.isEnabled = false

            when (button.text.toString()) {
                letter.correctRecipient -> {
                    button.setBackgroundColor(
                        getColor(R.color.forest_green)
                    )
                }

                selectedAnswer -> {
                    button.setBackgroundResource(
                        R.drawable.wax_button
                    )
                }

                else -> button.alpha = 0.5f
            }
        }

        feedbackText.visibility = View.VISIBLE

        if (correct) {
            feedbackText.text =
                "Delivered successfully. +100 points\n\n" +
                        letter.explanation

            feedbackText.setTextColor(
                getColor(R.color.parchment)
            )

        } else {
            feedbackText.text =
                "A letter misplaced. One life lost.\n\n" +
                        "Correct recipient: ${letter.correctRecipient}\n\n" +
                        letter.explanation

            feedbackText.setTextColor(
                getColor(R.color.cream)
            )
        }

        nextButton.visibility = View.VISIBLE

        nextButton.text =
            if (lives == 0 || letterIndex == letters.lastIndex) {
                "Reveal Your Ending"
            } else {
                "Next Letter"
            }
    }

    private fun nextLetter() {

        if (!answered || resultsOpened) return

        if (lives == 0 || letterIndex == letters.lastIndex) {
            finishGame()
            return
        }

        letterIndex++
        answered = false
        selectedAnswer = ""

        displayLetter(true)
    }

    private fun animateLetter() {

        letterCard.alpha = 0f
        letterCard.translationY = 35f

        val fade = ObjectAnimator.ofFloat(
            letterCard, View.ALPHA, 0f, 1f
        )

        val slide = ObjectAnimator.ofFloat(
            letterCard, View.TRANSLATION_Y, 35f, 0f
        )

        AnimatorSet().apply {
            playTogether(fade, slide)
            duration = 500
            start()
        }
    }

    private fun handleWaxSeal() {

        waxSeal.animate()
            .rotationBy(360f)
            .setDuration(450)
            .start()

        if (secretUnlocked || lives == 0 || !gameStarted) {
            return
        }

        sealTaps++

        if (sealTaps >= 5) {

            secretUnlocked = true
            score += 150

            lives = (lives + 1).coerceAtMost(3)

            updateStats()

            AlertDialog.Builder(this)
                .setTitle("The Eleventh Letter")
                .setMessage(
                    "December 31, 1897\n\n" +
                            "To the keeper of forgotten stories,\n\n" +
                            "If these letters should ever find their way " +
                            "into another pair of hands, I hope you will " +
                            "remember that no act of kindness is ever lost. " +
                            "Even the smallest letter can carry a lifetime " +
                            "of love.\n\n" +
                            "With gratitude,\n" +
                            "The Postmaster of Ashbourne\n\n" +
                            "Secret discovered: +150 points and one " +
                            "restored life, up to a maximum of three."
                )
                .setPositiveButton("Keep the Secret", null)
                .show()

            if (answered) {
                showAnswerFeedback()
            }
        }
    }

    private fun showInstructions() {

        AlertDialog.Builder(this)
            .setTitle("The Postmaster's Guide")
            .setMessage(
                "You have discovered ten undelivered letters " +
                        "from the year 1897.\n\n" +
                        "Read each letter carefully and choose its " +
                        "intended recipient using the clues within it.\n\n" +
                        "Correct deliveries earn 100 points.\n\n" +
                        "Incorrect deliveries cost one life. " +
                        "You begin with three lives.\n\n" +
                        "Deliver all ten letters without losing every " +
                        "life to complete your journey.\n\n" +
                        "Some secrets may be hidden in the details..."
            )
            .setPositiveButton("Understood", null)
            .show()
    }

    private fun confirmRestart() {

        if (!gameStarted) {
            startGame()
            return
        }

        AlertDialog.Builder(this)
            .setTitle("Begin Again?")
            .setMessage("Your current progress will be lost.")
            .setNegativeButton("Cancel", null)
            .setPositiveButton("Restart") { _, _ ->
                startGame()
            }
            .show()
    }

    private fun confirmHome() {

        if (!gameStarted) return

        AlertDialog.Builder(this)
            .setTitle("Return Home?")
            .setMessage("Your current delivery progress will be lost.")
            .setNegativeButton("Stay", null)
            .setPositiveButton("Return Home") { _, _ ->
                showHome()
            }
            .show()
    }

    private fun finishGame() {

        resultsOpened = true

        val highScore = preferences.getInt("high_score", 0)

        if (score > highScore) {
            preferences.edit()
                .putInt("high_score", score)
                .apply()
        }

        val correctCount =
            (score - if (secretUnlocked) 150 else 0) / 100

        val intent = Intent(this, ResultsActivity::class.java)

        intent.putExtra("player_name", playerName)
        intent.putExtra("score", score)
        intent.putExtra("correct_count", correctCount)
        intent.putExtra("total_letters", letters.size)
        intent.putExtra("lives", lives)
        intent.putExtra("secret", secretUnlocked)
        intent.putExtra("new_record", score > highScore)

        startActivity(intent)
        finish()
    }

    override fun onSaveInstanceState(outState: Bundle) {

        outState.putInt("index", letterIndex)
        outState.putInt("score", score)
        outState.putInt("lives", lives)
        outState.putString("name", playerName)
        outState.putBoolean("started", gameStarted)
        outState.putBoolean("answered", answered)
        outState.putString("selected", selectedAnswer)
        outState.putInt("sealTaps", sealTaps)
        outState.putBoolean("secret", secretUnlocked)
        outState.putBoolean("results", resultsOpened)

        super.onSaveInstanceState(outState)
    }
}
