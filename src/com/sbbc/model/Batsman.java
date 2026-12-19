package com.sbbc.model;

public final class Batsman extends Player {
    private final int hundreds;
    private final int fifties;

    public Batsman(String id, String name, int matches, int runs,
                   String zone, int hundreds, int fifties) {
        super(id, name, matches, runs, zone);
        this.hundreds = hundreds;
        this.fifties = fifties;
    }

    @Override
    public double getStarRating() {
        return (hundreds * 10.0 + fifties * 5.0) * getMatchesPlayed() / 100;
    }

    @Override
    public String describePerformance() {
        return "Hundreds = " + hundreds + " | Fifties = " + fifties;
    }
}
