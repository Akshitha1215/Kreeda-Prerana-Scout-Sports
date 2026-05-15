package com.example.kreedapreranascoutsports

import android.graphics.Color
import android.os.Bundle
import android.text.Spannable
import android.text.SpannableString
import android.text.style.ForegroundColorSpan
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.ListView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class LeaderboardActivity : AppCompatActivity() {

    private lateinit var nameEditText: EditText
    private lateinit var scoreEditText: EditText
    private lateinit var addButton: Button
    private lateinit var leaderboardListView: ListView

    private lateinit var playerList: ArrayList<Player>
    private lateinit var displayList: ArrayList<SpannableString>

    private lateinit var adapter: ArrayAdapter<SpannableString>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.leaderboard)

        // CONNECT XML IDS

        nameEditText =
            findViewById(R.id.nameEditText)

        scoreEditText =
            findViewById(R.id.scoreEditText)

        addButton =
            findViewById(R.id.addButton)

        leaderboardListView =
            findViewById(R.id.leaderboardListView)

        // ARRAY LISTS

        playerList = ArrayList()

        displayList = ArrayList()

        // ADAPTER

        adapter = ArrayAdapter(
            this,
            android.R.layout.simple_list_item_1,
            displayList
        )

        leaderboardListView.adapter = adapter

        // BUTTON CLICK

        addButton.setOnClickListener {

            val name =
                nameEditText.text
                    .toString()
                    .trim()

            val scoreText =
                scoreEditText.text
                    .toString()
                    .trim()

            // VALIDATION

            if (name.isEmpty() || scoreText.isEmpty()) {

                Toast.makeText(
                    this,
                    "Please enter all fields",
                    Toast.LENGTH_SHORT
                ).show()

            } else {

                val score = scoreText.toInt()

                // ADD PLAYER

                playerList.add(
                    Player(name, score)
                )

                // ASCENDING ORDER SORT (LOWEST FIRST)

                playerList.sortBy { it.score }

                // UPDATE LEADERBOARD

                updateLeaderboard()

                // CLEAR FIELDS

                nameEditText.setText("")

                scoreEditText.setText("")

                Toast.makeText(
                    this,
                    "Added Successfully",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }
    }

    // UPDATE LEADERBOARD

    private fun updateLeaderboard() {

        displayList.clear()

        for (i in playerList.indices) {

            val player = playerList[i]

            val text =
                "${i + 1}. ${player.name}  -  ${player.score}"

            val spannable =
                SpannableString(text)

            val start = 3

            val end =
                3 + player.name.length

            // 1st (LOWEST SCORE) - GREEN

            if (i == 0) {

                spannable.setSpan(
                    ForegroundColorSpan(
                        Color.parseColor("#4CAF50")
                    ),
                    start,
                    end,
                    Spannable.SPAN_EXCLUSIVE_EXCLUSIVE
                )
            }

            // 2nd - BLUE

            else if (i == 1) {

                spannable.setSpan(
                    ForegroundColorSpan(
                        Color.parseColor("#2962FF")
                    ),
                    start,
                    end,
                    Spannable.SPAN_EXCLUSIVE_EXCLUSIVE
                )
            }

            // 3rd - RED

            else if (i == 2) {

                spannable.setSpan(
                    ForegroundColorSpan(
                        Color.parseColor("#F44336")
                    ),
                    start,
                    end,
                    Spannable.SPAN_EXCLUSIVE_EXCLUSIVE
                )
            }

            // OTHERS - BLACK

            else {

                spannable.setSpan(
                    ForegroundColorSpan(
                        Color.parseColor("#000000")
                    ),
                    start,
                    end,
                    Spannable.SPAN_EXCLUSIVE_EXCLUSIVE
                )
            }

            displayList.add(spannable)
        }

        adapter.notifyDataSetChanged()
    }

    // PLAYER CLASS

    data class Player(
        val name: String,
        val score: Int
    )
}