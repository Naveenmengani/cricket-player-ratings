package com.sbbc.utility;

import com.sbbc.model.Batsman;
import com.sbbc.model.Bowler;
import com.sbbc.model.Player;
import java.util.Locale;
import java.util.regex.Pattern;

public final class SBBCUtility {
    private static final Pattern ID = Pattern.compile("[A-Z]{4}[0-9]{4}[A-Z]");

    private SBBCUtility() {}

    public static boolean validatePlayerId(String id) {
        return id != null && ID.matcher(id).matches();
    }

    private static int count(String number) {
        int n = Integer.parseInt(number);
        if (n < 0) throw new IllegalArgumentException("Counts cannot be negative.");
        return n;
    }

    public static Player parsePlayerDetails(String line) {
        if (line == null) throw new IllegalArgumentException("Missing record.");
        String[] fields = line.split(":", -1);
        for (int i = 0; i < fields.length; i++) {
            fields[i] = fields[i].strip();
            if (fields[i].isBlank()) throw new IllegalArgumentException("Empty field.");
        }
        if (fields.length < 7 || !validatePlayerId(fields[0])) {
            throw new IllegalArgumentException("Check the player ID and record length.");
        }
        int matches = count(fields[2]);
        if (matches != fields.length - 7) {
            throw new IllegalArgumentException("Enter one score per match.");
        }
        int runs = 0;
        int i = 3;
        int hundreds = 0;
        int fifties = 0;
        for (int m = 0; m < matches; m++) {
            int score = count(fields[i++]);
            runs = Math.addExact(runs, score);
            if (score >= 100) hundreds++;
            else if (score >= 50) fifties++;
        }
        String zone = fields[i++];
        String role = fields[i++].toLowerCase(Locale.ROOT);
        int first = count(fields[i++]);
        int second = count(fields[i]);
        return switch (role) {
            case "batsman" -> {
                if (first != hundreds || second != fifties) {
                    throw new IllegalArgumentException("Scores imply " + hundreds
                            + " hundreds and " + fifties + " fifties. Check the last two fields.");
                }
                yield new Batsman(fields[0], fields[1], matches, runs, zone, hundreds, fifties);
            }
            case "bowler" -> new Bowler(fields[0], fields[1], matches, runs, zone, first, second);
            default -> throw new IllegalArgumentException("Choose Batsman or Bowler.");
        };
    }
}
