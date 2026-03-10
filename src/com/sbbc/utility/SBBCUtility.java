package com.sbbc.utility;
import com.sbbc.model.Batman;
import com.sbbc.model.Bowler;
import com.sbbc.model.Player;
import java.util.regex.Pattern;
public class SBBCUtility {

    public static boolean validatePlayerId(String playerId)
    {
        return Pattern.matches("[A-Z]{4}[0-9]{4}[A-Z]", playerId);
    }

    public static Player parsePlayerDetails(String playerDetails) {
        Player player=null;
        String[] parts = playerDetails.split(":");
        int index=0;
        String playerId = parts[index++];
        if(!validatePlayerId(playerId))
        {
            return null;
        }

        String playerName = parts[index++];
        int matchesPlayed = Integer.parseInt(parts[index++]);

        // Runs scored in each match (from index 3 until before playingZone)
        String[] runs = new String[matchesPlayed];
        for (int i = 0; i < matchesPlayed; i++) {
            runs[i] = parts[3 + i];
        }
        int totalRuns = Player.calculateTotalRuns(runs);

        String playingZone = parts[index++ + matchesPlayed];
        String type= parts[index++ + matchesPlayed];
        if(type.equalsIgnoreCase("batsman")){
            int hundreds = Integer.parseInt(parts[index++ + matchesPlayed]);
            int fifties = Integer.parseInt(parts[index++ + matchesPlayed]);
            Batman bat=new Batman(playerId,playerName,matchesPlayed,totalRuns,playingZone,hundreds,fifties);
            bat.findStarRating();
            return bat;
        } else if (type.equalsIgnoreCase("bowler")) {
            int noOfMaiden = Integer.parseInt(parts[index++ + matchesPlayed]);
            int noOfHattrick = Integer.parseInt(parts[index++ + matchesPlayed]);
            Bowler ball=new Bowler(playerId,playerName,matchesPlayed,totalRuns,playingZone,noOfMaiden,noOfHattrick);
            ball.findStarRating();
            return ball;
        }
        // Player type and other stats are ignored for now (not required in profile)


        return null;
    }
}


