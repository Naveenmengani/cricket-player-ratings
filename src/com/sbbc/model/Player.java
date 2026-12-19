package com.sbbc.model;

public abstract class Player {
    private final String playerId;
    private final String playerName;
    private final int matchesPlayed;
    private final int runScored;
    private final String playingZone;

    protected Player(String id, String name, int matches, int runs, String zone) {
        playerId = id;
        playerName = name;
        matchesPlayed = matches;
        runScored = runs;
        playingZone = zone;
    }

    public String getPlayerId() { return playerId; }
    public String getPlayerName() { return playerName; }
    public int getMatchesPlayed() { return matchesPlayed; }
    public int getRunScored() { return runScored; }
    public String getPlayingZone() { return playingZone; }
    public abstract double getStarRating();
    public abstract String describePerformance();
}
