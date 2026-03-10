package com.sbbc.model;

public class Batman extends Player{

    int noOfHundreds;
    int noOfFifties;
    double starRating;

    public int getNoOfHundreds() {
        return noOfHundreds;
    }

    public void setNoOfHundreds(int noOfHundreds) {
        this.noOfHundreds = noOfHundreds;
    }

    public int getNoOfFifties() {
        return noOfFifties;
    }

    public void setNoOfFifties(int noOfFifties) {
        this.noOfFifties = noOfFifties;
    }

    public double getStarRating() {
        return starRating;
    }

    public void setStarRating(double starRating) {
        this.starRating = starRating;
    }

    public Batman(String playerId, String playerName, int matchesPlayed, int runScored, String playingZone, int noOfHundreds, int noOfFifties) {
        super(playerId, playerName, matchesPlayed, runScored, playingZone);
        this.noOfHundreds = noOfHundreds;
        this.noOfFifties = noOfFifties;
    }

    public Batman() {
    }


    public  void findStarRating(){
        starRating=((noOfHundreds*10.0)+(noOfFifties*5.0))*getMatchesPlayed()/100;
    }
}
