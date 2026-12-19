package com.sbbc.model;

public final class Bowler extends Player {
    private final int maidens;
    private final int hatTricks;

    public Bowler(String id, String name, int matches, int runs,
                   String zone, int maidens, int hatTricks) {
        super(id, name, matches, runs, zone);
        this.maidens = maidens;
        this.hatTricks = hatTricks;
    }

    @Override
    public double getStarRating() {
        return (maidens * 5.0 + hatTricks * 10.0) * getMatchesPlayed() / 100;
    }

    @Override
    public String describePerformance() {
        return "Maidens = " + maidens + " | Hat-tricks = " + hatTricks;
    }
}
