
package com.example.letterstothelost

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import java.text.NumberFormat

class ResultsActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_results)

        ViewCompat.setOnApplyWindowInsetsListener(
            findViewById(R.id.resultsRoot)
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

        val playerName = intent.getStringExtra("player_name")
            ?: "Postmaster"

        val score = intent.getIntExtra("score", 0)
        val correct = intent.getIntExtra("correct_count", 0)
        val total = intent.getIntExtra("total_letters", 10)
        val lives = intent.getIntExtra("lives", 0)
        val secret = intent.getBooleanExtra("secret", false)
        val newRecord = intent.getBooleanExtra("new_record", false)

        val endingTitle: String
        val endingStory: String

        when {

            lives == 0 -> {
                endingTitle = "The Unfinished Story"

                endingStory =
                    "Not every letter found its way home. " +
                            "Some stories remain tucked away in the " +
                            "quiet corners of Ashbourne. Perhaps another " +
                            "journey will bring them the ending they deserve."
            }

            correct == total && secret -> {
                endingTitle = "Keeper of Lost Stories"

                endingStory =
                    "A century of silence has finally come to an end. " +
                            "You uncovered every story, including the hidden " +
                            "words of Ashbourne's last postmaster. Because of " +
                            "you, nothing has been forgotten."
            }

            correct == total -> {
                endingTitle = "The Beloved Postmaster"

                endingStory =
                    "Every letter has reached its rightful home. " +
                            "Friendships, memories, and unfinished love " +
                            "stories have been reunited at last. Ashbourne " +
                            "will remember your kindness for generations."
            }

            else -> {
                endingTitle = "A Gentle Messenger"

                endingStory =
                    "Though a few letters lost their way, you have " +
                            "given Ashbourne something precious: the chance " +
                            "to remember. Sometimes, even an imperfect " +
                            "journey can lead to a beautiful ending."
            }
        }

        findViewById<TextView>(R.id.endingTitle).text =
            endingTitle

        findViewById<TextView>(R.id.playerResult).text =
            if (lives > 0) {
                "Congratulations, $playerName."
            } else {
                "Until next time, $playerName."
            }

        findViewById<TextView>(R.id.finalScore).text =
            NumberFormat.getIntegerInstance().format(score)

        findViewById<TextView>(R.id.deliveredText).text =
            "Letters delivered: $correct / $total"

        findViewById<TextView>(R.id.remainingLivesText).text =
            "Lives remaining: $lives / 3"

        findViewById<TextView>(R.id.secretResultText).text =
            if (secret) {
                "Secret letter: Discovered"
            } else {
                "Secret letter: Undiscovered"
            }

        findViewById<TextView>(R.id.endingStory).text =
            endingStory

        findViewById<TextView>(R.id.newRecordText).visibility =
            if (newRecord) View.VISIBLE else View.GONE

        findViewById<Button>(R.id.playAgainButton)
            .setOnClickListener {

                val restartIntent = Intent(
                    this, MainActivity::class.java
                )

                restartIntent.putExtra("play_again", true)

                startActivity(restartIntent)
                finish()
            }

        findViewById<Button>(R.id.returnHomeButton)
            .setOnClickListener {

                startActivity(
                    Intent(this, MainActivity::class.java)
                )

                finish()
            }

        findViewById<Button>(R.id.shareButton)
            .setOnClickListener {

                val shareText =
                    "Letters to the Lost\n\n" +
                            "Postmaster: $playerName\n" +
                            "Title: $endingTitle\n" +
                            "Score: $score\n" +
                            "Letters delivered: $correct/$total\n" +
                            "Secret discovered: " +
                            "${if (secret) "Yes" else "No"}\n\n" +
                            "Every letter has a story. " +
                            "Every story has a home."

                val shareIntent = Intent(Intent.ACTION_SEND).apply {
                    type = "text/plain"
                    putExtra(Intent.EXTRA_TEXT, shareText)
                }

                startActivity(
                    Intent.createChooser(
                        shareIntent, "Share Your Story"
                    )
                )
            }

        val resultsCard = findViewById<View>(R.id.resultsCard)

        resultsCard.alpha = 0f

        resultsCard.animate()
            .alpha(1f)
            .setDuration(700)
            .start()
    }
}
