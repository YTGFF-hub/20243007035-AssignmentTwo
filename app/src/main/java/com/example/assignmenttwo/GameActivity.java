package com.example.assignmenttwo;

import android.graphics.Color;
import android.os.Bundle;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.activity.SystemBarStyle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

/**
 * Game screen of Whack-a-Mole.
 * Shows the title, the remaining time, the score and a 3x3 grid of mole holes.
 */
public class GameActivity extends AppCompatActivity {

    private GameLogic gameLogic;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // Draw behind the system bars, with dark status bar icons to suit the white background
        EdgeToEdge.enable(this, SystemBarStyle.light(Color.TRANSPARENT, Color.TRANSPARENT));
        setContentView(R.layout.activity_game);
        // Pad the root layout so that no content is hidden behind the system bars or a camera cutout
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets bars = insets.getInsets(WindowInsetsCompat.Type.systemBars()
                    | WindowInsetsCompat.Type.displayCutout());
            v.setPadding(bars.left, bars.top, bars.right, bars.bottom);
            return insets;
        });

        // The nine mole holes in grid order, from the top left to the bottom right
        int[] holeIds = {
                R.id.iv_without_mole_01, R.id.iv_without_mole_02, R.id.iv_without_mole_03,
                R.id.iv_without_mole_04, R.id.iv_without_mole_05, R.id.iv_without_mole_06,
                R.id.iv_without_mole_07, R.id.iv_without_mole_08, R.id.iv_without_mole_09
        };
        ArrayList<ImageView> moleViews = new ArrayList<>();
        for (int holeId : holeIds) {
            moleViews.add(findViewById(holeId));
        }

        // The game starts as soon as the screen is shown
        gameLogic = new GameLogic(this, moleViews,
                findViewById(R.id.tv_score_text), findViewById(R.id.tv_timer_text));
        gameLogic.startGame();
    }

    @Override
    protected void onPause() {
        super.onPause();
        // Leaving the game screen (Back, Home, Recents or turning the screen off) ends the game,
        // so stop the timer and the mole loop here. onDestroy() would be too late: it can run
        // about a second after the MainActivity is shown again, and the timer could still open
        // the PlayerActivity.
        gameLogic.stopGame();
        // The stopped game cannot go on, so close this screen as well. noHistory does not close
        // it when the screen is turned off, and it would come back frozen after unlocking.
        // When the screen is rotated, Android recreates the activity and a new game starts.
        if (!isChangingConfigurations()) {
            finish();
        }
    }
}
