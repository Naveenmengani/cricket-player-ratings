package com.sbbc.main;

import com.sbbc.model.Player;
import com.sbbc.utility.SBBCUtility;
import java.util.Locale;
import java.util.Scanner;

public class UserInterface {
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            while (true) {
                System.out.println("1. Player profile   2. Profile and rating   3. Exit");
                if (!input.hasNextLine()) return;
                String choice = input.nextLine().strip();
                if ("3".equals(choice)) return;
                if (!"1".equals(choice) && !"2".equals(choice)) {
                    System.out.println("Choose 1, 2 or 3.");
                    continue;
                }
                System.out.println("Enter the colon-separated player record");
                if (!input.hasNextLine()) return;
                try {
                    Player p = SBBCUtility.parsePlayerDetails(input.nextLine());
                    System.out.printf("%s | %s | %s | %d matches | %d runs%n", p.getPlayerId(),
                            p.getPlayerName(), p.getPlayingZone(), p.getMatchesPlayed(), p.getRunScored());
                    if ("2".equals(choice)) {
                        System.out.printf(Locale.ROOT, "%s | Rating = %.2f%n",
                                p.describePerformance(), p.getStarRating());
                    }
                } catch (NumberFormatException | ArithmeticException ex) {
                    System.out.println("Enter whole numbers within the supported range.");
                } catch (IllegalArgumentException ex) {
                    System.out.println(ex.getMessage());
                }
            }
        }
    }
}
