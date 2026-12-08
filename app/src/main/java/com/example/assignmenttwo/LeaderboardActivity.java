package com.example.assignmenttwo;

import android.graphics.Color;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.activity.SystemBarStyle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

/**
 * Leaderboard screen of Whack-a-Mole.
 * Shows the avatar, name and score of the five best players.
 */
public class LeaderboardActivity extends AppCompatActivity {

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // Draw behind the system bars, with dark status bar icons to suit the white background
        EdgeToEdge.enable(this, SystemBarStyle.light(Color.TRANSPARENT, Color.TRANSPARENT));
        setContentView(R.layout.activity_leaderboard);
        // Pad the root layout so that no content is hidden behind the system bars or a camera cutout
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets bars = insets.getInsets(WindowInsetsCompat.Type.systemBars()
                    | WindowInsetsCompat.Type.displayCutout());
            v.setPadding(bars.left, bars.top, bars.right, bars.bottom);
            return insets;
        });

        // Views of the five rows, best player first
        int[] avatarIds = {
                R.id.iv_leaderboard_avatar1, R.id.iv_leaderboard_avatar2, R.id.iv_leaderboard_avatar3,
                R.id.iv_leaderboard_avatar4, R.id.iv_leaderboard_avatar5
        };
        int[] nameIds = {
                R.id.tv_leaderboard_name1, R.id.tv_leaderboard_name2, R.id.tv_leaderboard_name3,
                R.id.tv_leaderboard_name4, R.id.tv_leaderboard_name5
        };
        int[] scoreIds = {
                R.id.tv_leaderboard_score1, R.id.tv_leaderboard_score2, R.id.tv_leaderboard_score3,
                R.id.tv_leaderboard_score4, R.id.tv_leaderboard_score5
        };

        // Fill one row for each player on the leaderboard; rows without a player stay empty
        ArrayList<Player> players = Leaderboard.getInstance().getLeaderboard();
        for (int i = 0; i < players.size() && i < avatarIds.length; i++) {
            Player player = players.get(i);
            ImageView avatarView = findViewById(avatarIds[i]);
            TextView nameView = findViewById(nameIds[i]);
            TextView scoreView = findViewById(scoreIds[i]);
            avatarView.setImageDrawable(player.getPlayerAvatar());
            nameView.setText(getString(R.string.leaderboard_name, player.getPlayerName()));
            scoreView.setText(getString(R.string.leaderboard_score, player.getPlayerScore()));
        }
    }
}
