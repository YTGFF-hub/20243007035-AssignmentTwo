package com.example.assignmenttwo;

import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.activity.SystemBarStyle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

/**
 * Player screen of Whack-a-Mole, shown when the game has finished.
 * Shows the final score and lets the player enter a name and choose an avatar colour.
 * Submit adds the player to the leaderboard and opens the LeaderboardActivity.
 */
public class PlayerActivity extends AppCompatActivity {

    /** Intent extra key for the final score of the game that has just finished. */
    public static final String EXTRA_FINAL_SCORE = "com.example.assignmenttwo.EXTRA_FINAL_SCORE";

    private TextView tv_playerscore;
    private EditText et_playername;
    private RadioGroup rg_avatar;
    private int finalScore;
    private Leaderboard leaderboardInstance;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // Draw behind the system bars, with dark status bar icons to suit the white background
        EdgeToEdge.enable(this, SystemBarStyle.light(Color.TRANSPARENT, Color.TRANSPARENT));
        setContentView(R.layout.activity_player);
        // Pad the root layout so that no content is hidden behind the system bars or a camera cutout
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets bars = insets.getInsets(WindowInsetsCompat.Type.systemBars()
                    | WindowInsetsCompat.Type.displayCutout());
            v.setPadding(bars.left, bars.top, bars.right, bars.bottom);
            return insets;
        });

        tv_playerscore = findViewById(R.id.tv_playerscore);
        et_playername = findViewById(R.id.et_playername);
        // The layout diagram spells the id "rg_avator"; the field uses the class diagram's name
        rg_avatar = findViewById(R.id.rg_avator);
        leaderboardInstance = Leaderboard.getInstance();

        // Show the final score that the game passed in, e.g. "Score: 2"
        finalScore = getIntent().getIntExtra(EXTRA_FINAL_SCORE, 0);
        tv_playerscore.setText(getString(R.string.score_text, finalScore));
    }

    /**
     * Adds the player to the leaderboard and opens the LeaderboardActivity.
     * Called by the Submit button (android:onClick in the layout). A name and an avatar
     * colour are both needed; if one is missing, the player is told and stays on this screen.
     *
     * @param view the clicked Submit button
     */
    public void onclickSubmit(View view) {
        // Remove the spaces at both ends of the name. trim() would keep spaces such as the
        // full-width space, so a name made only of them would look empty on the leaderboard.
        String name = et_playername.getText().toString()
                .replaceAll("^[\\s\\p{Z}]+|[\\s\\p{Z}]+$", "");
        if (name.isEmpty()) {
            et_playername.setError(getString(R.string.error_empty_name));
            return;
        }
        int checkedId = rg_avatar.getCheckedRadioButtonId();
        if (checkedId == View.NO_ID) {
            Toast.makeText(this, R.string.error_no_avatar, Toast.LENGTH_SHORT).show();
            return;
        }

        // Mole images in the same order as the RadioButtons: Grey, Blue, Orange, Green, Purple, Pink
        int[] avatarImages = {
                R.drawable.img_grey_mole, R.drawable.img_blue_mole, R.drawable.img_orange_mole,
                R.drawable.img_green_mole, R.drawable.img_purple_mole, R.drawable.img_pink_mole
        };
        int avatarIndex = rg_avatar.indexOfChild(findViewById(checkedId));
        // The application context is used because the Leaderboard keeps the Drawable
        // after this screen has closed
        Drawable avatar = ContextCompat.getDrawable(getApplicationContext(), avatarImages[avatarIndex]);

        // Stop a quick second tap from adding the same player twice
        view.setEnabled(false);
        leaderboardInstance.updateLeaderboard(new Player(name, avatar, finalScore));
        startActivity(new Intent(this, LeaderboardActivity.class));
        // Close this screen, so that Back on the leaderboard returns to the MainActivity
        finish();
    }
}
