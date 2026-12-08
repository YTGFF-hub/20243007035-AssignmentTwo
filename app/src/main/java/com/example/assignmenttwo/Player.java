package com.example.assignmenttwo;

import android.graphics.drawable.Drawable;

/**
 * A player on the leaderboard: the name, avatar and score of one finished game.
 * The values cannot change after the player has been created.
 */
public class Player {

    private final String playerName;
    private final Drawable playerAvatar;
    private final int playerScore;

    /**
     * Creates a player.
     *
     * @param name   name entered by the player
     * @param avatar mole image in the avatar colour the player chose
     * @param score  final score of the game
     */
    public Player(String name, Drawable avatar, int score) {
        this.playerName = name;
        this.playerAvatar = avatar;
        this.playerScore = score;
    }

    /** @return name entered by the player */
    public String getPlayerName() {
        return playerName;
    }

    /** @return mole image in the avatar colour the player chose */
    public Drawable getPlayerAvatar() {
        return playerAvatar;
    }

    /** @return final score of the game */
    public int getPlayerScore() {
        return playerScore;
    }
}
