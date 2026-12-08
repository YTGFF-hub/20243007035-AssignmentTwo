package com.example.assignmenttwo;

import java.util.ArrayList;

/**
 * Leaderboard of Whack-a-Mole, built with the Singleton design pattern.
 * The app has exactly one Leaderboard, so the PlayerActivity that adds players and the
 * LeaderboardActivity that shows them always work with the same list. It keeps the
 * MAX_LEADERBOARD_SIZE best players, highest score first, while the app is running.
 */
public class Leaderboard {

    /** The only instance, created the first time getInstance() is called. */
    private static Leaderboard leaderboardInstance;
    /** The best players, from the highest to the lowest score. */
    private final ArrayList<Player> leaderboard;
    /** Number of players kept on the leaderboard. */
    private static final int MAX_LEADERBOARD_SIZE = 5;

    /** Private, so that the only way to get the leaderboard is getInstance(). */
    private Leaderboard() {
        leaderboard = new ArrayList<>();
    }

    /**
     * Returns the only Leaderboard, and creates it on first use.
     *
     * @return the leaderboard of the app
     */
    public static synchronized Leaderboard getInstance() {
        if (leaderboardInstance == null) {
            leaderboardInstance = new Leaderboard();
        }
        return leaderboardInstance;
    }

    /**
     * Adds a player and keeps only the best MAX_LEADERBOARD_SIZE players, highest score first.
     * Players with the same score stay in the order they were added, so an earlier score
     * ranks above a later one. A player whose score is too low is not kept.
     *
     * @param newPlayer the player who has just finished a game
     */
    public void updateLeaderboard(Player newPlayer) {
        leaderboard.add(newPlayer);
        // ArrayList.sort is stable: players with equal scores keep their order
        leaderboard.sort((first, second) ->
                Integer.compare(second.getPlayerScore(), first.getPlayerScore()));
        while (leaderboard.size() > MAX_LEADERBOARD_SIZE) {
            leaderboard.remove(leaderboard.size() - 1);
        }
    }

    /**
     * Returns the players on the leaderboard, highest score first.
     * It is a copy, so callers cannot change the leaderboard by changing the list.
     *
     * @return at most MAX_LEADERBOARD_SIZE players
     */
    public ArrayList<Player> getLeaderboard() {
        return new ArrayList<>(leaderboard);
    }
}
