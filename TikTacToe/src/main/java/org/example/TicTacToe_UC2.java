package org.example;

import java.util.Random;

public class TicTacToe_UC2 {

    static boolean isHumanTurn;
    static char humanSymbol;
    static char computerSymbol;

    public static void main(String[] args) {
        decideFirstMove();
        showGameStartInfo();
    }

    // Decide who starts and assign symbols
    static void decideFirstMove() {
        Random random = new Random();
        boolean humanStarts = random.nextBoolean();

        isHumanTurn = humanStarts;

        if (humanStarts) {
            humanSymbol = 'X';
            computerSymbol = 'O';
        } else {
            humanSymbol = 'O';
            computerSymbol = 'X';
        }
    }

    // Display starting information
    static void showGameStartInfo() {

        if (isHumanTurn) {
            System.out.println("You won the toss.");
            System.out.println("You will play first.");
        } else {
            System.out.println("Computer won the toss.");
            System.out.println("Computer will play first.");
        }

        System.out.println("\nYour symbol: " + humanSymbol);
        System.out.println("Computer's symbol: " + computerSymbol);
    }
}