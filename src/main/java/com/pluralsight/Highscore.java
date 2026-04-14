package com.pluralsight;

import java.util.Scanner;
public class Highscore {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Ener game score (format Home:Visitor|21.9): ");
        String gameInput = input.nextLine();
        String[] parts = gameInput.split("\\|");

        String[] teams = parts[0].split(":");
        String team1 = teams[0];
        String team2 = teams[1];

        String[] scores = parts[1].split(":");
        int score1 = Integer.parseInt(scores[0]);
        int score2 = Integer.parseInt(scores[1]);

        if (score1 > score2) {
            System.out.println("Winner: " + team1);
        } else if (score2 > score1) {
            System.out.println("Winner:" + team2);
        }else{
            System.out.println("tie");

        }
    }



    }
}
