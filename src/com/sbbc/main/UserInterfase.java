package com.sbbc.main;
import com.sbbc.model.Batman;
import com.sbbc.model.Bowler;
import com.sbbc.model.Player;
import com.sbbc.utility.SBBCUtility;

import java.util.Scanner;

public class UserInterfase {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String input=" ";
        Player player = SBBCUtility.parsePlayerDetails(input);

        System.out.println("1. Parse player details and display profile");
        System.out.println("2.Create Batsman or Bowler");
        System.out.println("3. Exit");
        int choice = sc.nextInt();
        sc.nextLine(); // consume newline

        switch(choice) {
            case 1:
                System.out.println("Enter player details:");
                 input = sc.nextLine();



                if(player == null)
                {
                    System.out.println("Please provide a valid record ");
                    return;
                }


                System.out.println("Player id: " + player.getPlayerId());
                System.out.println("Player name: " + player.getPlayerName());
                System.out.println("Matches played: " + player.getMatchesPlayed());
                System.out.println("Total runs scored: " + player.getRunScored());
                System.out.println("Playing zone: " + player.getPlayingZone());
                break;

            case 2:
                System.out.println("Enter player details:");
                 input = sc.nextLine();



                if(player == null)
                {
                    System.out.println("Please provide a valid record ");
                    return;
                }


                System.out.println("Player id: " + player.getPlayerId());
                System.out.println("Player name: " + player.getPlayerName());
                System.out.println("Matches played: " + player.getMatchesPlayed());
                System.out.println("Total runs scored: " + player.getRunScored());
                System.out.println("Playing zone: " + player.getPlayingZone());
                if(player instanceof Batman)
                {
                    Batman batman = (Batman) player;
                    System.out.println("Number of Hundreds: "+batman.getNoOfHundreds());
                    System.out.println(" Number of fifties: "+batman.getNoOfFifties());
                    System.out.println("Star Rating:"+batman.getStarRating());

                } else if (player instanceof Bowler) {
                    Bowler bowler = (Bowler) player;
                    System.out.println("Number of Maidens:"+bowler.getNoOfMaiden());
                    System.out.println("Number of Hattricks: "+bowler.getNoOfHattrick());
                    System.out.println("Star Rating:"+bowler.getStarRating());
                }
            case 3:
                System.out.println("Thank you for using SBCC application  ");

            default:
                System.out.println("Invalid choice.");
        }

        sc.close();
    }

}
