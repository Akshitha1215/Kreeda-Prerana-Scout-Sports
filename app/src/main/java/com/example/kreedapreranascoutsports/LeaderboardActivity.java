package com.example.kreedapreranascoutsports;

import android.graphics.Color;
import android.os.Bundle;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class LeaderboardActivity extends AppCompatActivity {

    EditText nameEditText;
    EditText scoreEditText;
    Button addButton;
    ListView leaderboardListView;

    ArrayList<Player> playerList;
    ArrayList<SpannableString> displayList;

    ArrayAdapter<SpannableString> adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.leaderboard);

        // CONNECT XML IDS
        nameEditText = findViewById(R.id.nameEditText);
        scoreEditText = findViewById(R.id.scoreEditText);
        addButton = findViewById(R.id.addButton);
        leaderboardListView = findViewById(R.id.leaderboardListView);

        // ARRAY LISTS
        playerList = new ArrayList<>();
        displayList = new ArrayList<>();

        // ADAPTER
        adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1,
                displayList
        );

        leaderboardListView.setAdapter(adapter);

        // BUTTON CLICK
        addButton.setOnClickListener(v -> {

            String name = nameEditText.getText().toString().trim();
            String scoreText = scoreEditText.getText().toString().trim();

            // VALIDATION
            if (name.isEmpty() || scoreText.isEmpty()) {

                Toast.makeText(
                        LeaderboardActivity.this,
                        "Please enter all fields",
                        Toast.LENGTH_SHORT
                ).show();

            } else {

                int score = Integer.parseInt(scoreText);

                // ADD PLAYER
                playerList.add(new Player(name, score));

                // ✅ ASCENDING ORDER SORT (LOWEST FIRST)
                Collections.sort(playerList, new Comparator<Player>() {
                    @Override
                    public int compare(Player p1, Player p2) {
                        return p1.score - p2.score;
                    }
                });

                // UPDATE LEADERBOARD
                updateLeaderboard();

                // CLEAR FIELDS
                nameEditText.setText("");
                scoreEditText.setText("");

                Toast.makeText(
                        LeaderboardActivity.this,
                        "Added Successfully",
                        Toast.LENGTH_SHORT
                ).show();
            }
        });
    }

    // UPDATE LEADERBOARD
    private void updateLeaderboard() {

        displayList.clear();

        for (int i = 0; i < playerList.size(); i++) {

            Player player = playerList.get(i);

            String text = (i + 1) + ". " + player.name + "  -  " + player.score;

            SpannableString spannable = new SpannableString(text);

            int start = 3;
            int end = 3 + player.name.length();

            // 1st (LOWEST SCORE) - GREEN
            if (i == 0) {
                spannable.setSpan(
                        new ForegroundColorSpan(Color.parseColor("#4CAF50")),
                        start,
                        end,
                        Spannable.SPAN_EXCLUSIVE_EXCLUSIVE
                );
            }

            // 2nd - BLUE
            else if (i == 1) {
                spannable.setSpan(
                        new ForegroundColorSpan(Color.parseColor("#2962FF")),
                        start,
                        end,
                        Spannable.SPAN_EXCLUSIVE_EXCLUSIVE
                );
            }

            // 3rd - RED
            else if (i == 2) {
                spannable.setSpan(
                        new ForegroundColorSpan(Color.parseColor("#F44336")),
                        start,
                        end,
                        Spannable.SPAN_EXCLUSIVE_EXCLUSIVE
                );
            }

            // OTHERS - BLACK
            else {
                spannable.setSpan(
                        new ForegroundColorSpan(Color.parseColor("#000000")),
                        start,
                        end,
                        Spannable.SPAN_EXCLUSIVE_EXCLUSIVE
                );
            }

            displayList.add(spannable);
        }

        adapter.notifyDataSetChanged();
    }

    // PLAYER CLASS
    class Player {
        String name;
        int score;

        Player(String name, int score) {
            this.name = name;
            this.score = score;
        }
    }
}