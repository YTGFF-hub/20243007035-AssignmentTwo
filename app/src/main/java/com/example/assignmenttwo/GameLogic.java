package com.example.assignmenttwo;

import android.content.Context;
import android.content.Intent;
import android.os.CountDownTimer;
import android.os.Handler;
import android.os.Looper;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.ArrayList;
import java.util.Random;

/**
 * Game play of Whack-a-Mole.
 * While the game runs, a mole appears in a random hole every MOLE_DISPLAY_TIME
 * milliseconds and the timer counts down from GAME_DURATION. Tapping the mole before
 * it moves scores one point. When the time is up, the PlayerActivity is started
 * with the final score.
 */
public class GameLogic {

    /** How long a mole stays in its hole before it moves to another hole, in milliseconds. */
    private static final long MOLE_DISPLAY_TIME = 1000;
    /** Length of one game, in milliseconds (30 seconds). */
    private static final long GAME_DURATION = 30000;
    /** One second in milliseconds: the timer interval and the unit of the time shown. */
    private static final long ONE_SECOND = 1000;

    private int currentScore;
    /** Seconds left in the game, as shown in the timer text. */
    private int timeRemaining;
    /** Index of the hole that holds the mole (only one mole is visible at a time). */
    private int currentMoleIndex;
    private final Handler moleHandler;
    private final Runnable moleRunnable;
    private CountDownTimer gameTimer;
    private final Random random;
    private final ArrayList<Mole> moles;
    private final TextView scoreTextView;
    private final TextView timerTextView;
    private boolean isGameRunning;
    private final Context context;

    /**
     * Creates the game for the given views. Call startGame() to start playing.
     *
     * @param context   the GameActivity, used for the texts and to start the PlayerActivity
     * @param moleViews the nine hole ImageViews, in grid order from top left to bottom right
     * @param scoreText the TextView that shows the score
     * @param timerText the TextView that shows the remaining time
     */
    public GameLogic(Context context, ArrayList<ImageView> moleViews,
                     TextView scoreText, TextView timerText) {
        this.context = context;
        this.scoreTextView = scoreText;
        this.timerTextView = timerText;
        this.random = new Random();
        this.moleHandler = new Handler(Looper.getMainLooper());

        // One Mole for each hole. Tapping the visible mole scores a point;
        // taps on empty holes and taps after the game has ended are ignored.
        this.moles = new ArrayList<>();
        for (int i = 0; i < moleViews.size(); i++) {
            Mole mole = new Mole(i, moleViews.get(i));
            mole.getImageView().setOnClickListener(view -> {
                if (isGameRunning && mole.isVisible()) {
                    currentScore++;
                    updateScoreText();
                    hideMole();
                }
            });
            moles.add(mole);
        }

        // Game loop: move the mole to a random hole, then run again after MOLE_DISPLAY_TIME
        this.moleRunnable = new Runnable() {
            @Override
            public void run() {
                hideMole();
                showMole(random.nextInt(moles.size()));
                moleHandler.postDelayed(this, MOLE_DISPLAY_TIME);
            }
        };
    }

    /** Starts a new game: resets the score, then starts the countdown timer and the mole loop. */
    public void startGame() {
        currentScore = 0;
        isGameRunning = true;
        updateScoreText();
        startTimer();
        startMoleLoop();
    }

    /**
     * Starts the countdown of GAME_DURATION. The timer text shows the seconds left
     * (30, 29, ..., 1) and shows 0 when the game ends.
     */
    public void startTimer() {
        timeRemaining = (int) (GAME_DURATION / ONE_SECOND);
        timerTextView.setText(context.getString(R.string.timer_text, timeRemaining));

        gameTimer = new CountDownTimer(GAME_DURATION, ONE_SECOND) {
            @Override
            public void onTick(long millisUntilFinished) {
                // Round up, so that the last second shows 1 instead of 0
                timeRemaining = (int) Math.ceil((double) millisUntilFinished / ONE_SECOND);
                timerTextView.setText(context.getString(R.string.timer_text, timeRemaining));
            }

            @Override
            public void onFinish() {
                // Time is up: end the game and move on to the PlayerActivity with the final score
                timeRemaining = 0;
                timerTextView.setText(context.getString(R.string.timer_text, timeRemaining));
                isGameRunning = false;
                stopMoleLoop();
                hideMole();

                Intent intent = new Intent(context, PlayerActivity.class);
                intent.putExtra(PlayerActivity.EXTRA_FINAL_SCORE, currentScore);
                context.startActivity(intent);
            }
        }.start();
    }

    /**
     * Stops a game that is still running without starting the PlayerActivity,
     * e.g. when the player leaves the game screen before the time is up.
     * Calling it again, or after the game has ended, does nothing more.
     */
    public void stopGame() {
        isGameRunning = false;
        if (gameTimer != null) {
            gameTimer.cancel();
        }
        stopMoleLoop();
    }

    /** Starts the game loop that moves the mole; the first mole appears straight away. */
    private void startMoleLoop() {
        moleHandler.post(moleRunnable);
    }

    /** Stops the game loop, so no more moles appear. */
    private void stopMoleLoop() {
        moleHandler.removeCallbacks(moleRunnable);
    }

    /**
     * Shows the mole in the given hole and remembers it as the current mole.
     *
     * @param index position of the hole in the grid, from 0 to 8
     */
    private void showMole(int index) {
        currentMoleIndex = index;
        moles.get(index).setVisible(true);
    }

    /** Hides the current mole (if it is already hidden, the hole simply stays empty). */
    private void hideMole() {
        moles.get(currentMoleIndex).setVisible(false);
    }

    /** Shows the current score, e.g. "Score: 2". */
    private void updateScoreText() {
        scoreTextView.setText(context.getString(R.string.score_text, currentScore));
    }
}
