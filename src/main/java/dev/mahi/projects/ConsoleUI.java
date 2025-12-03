package dev.mahi.projects;

import java.util.Scanner;

public class ConsoleUI {
    Scanner sc = new Scanner(System.in);
    private int min, max;

    public ConsoleUI(int min, int max) {
        this.min = min;
        this.max = max;
    }

    public void gameInfo() {
        System.out.println("Welcome to the Number Guessing Game!");
        System.out.println("I'm thinking of a number between 1 and 100.");
        System.out.println("You can pick the difficulty.");
    }

    public int getDifficulty() {
        int difficulty;

        while (true) {
            difficulty =  readInt(sc, "Please select the difficulty level:\n1. Easy (10 chances)\n2. Medium (5 chances)\n3. Hard (3 chances)\n");

            if (difficulty == 1) {
                difficulty = 10;
                break;
            } else if (difficulty == 2) {
                difficulty = 5;
                break;
            } else if (difficulty == 3) {
                difficulty = 3;
                break;
            } else {
                System.out.println("Invalid option. Try again!");
            }
        }

        return difficulty;
    }

    public static int readInt(Scanner sc, String prompt) {
        while (true) {
            System.out.println(prompt);
            String line = sc.nextLine();
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("Invalid Number. Try again!");
            }
        }
    }

    public void startGame() {
        gameInfo();
        int maxAttempts = getDifficulty();
        Game game = new Game(min, max, maxAttempts);
        while (!(game.isFinished())) {
            int guess = readInt(sc, "Enter your guess: ");
            GuessResult result = game.makeGuess(guess);
            if (result.getResultType() == GuessResultType.CORRECT) {
                System.out.println("Congratulations! You've won the game!");
                System.out.println("You have guessed the correct number in " + game.getAttempts() + " attempts.");
                break;
            } else if (result.getResultType() == GuessResultType.TOO_HIGH) {
                System.out.println("The number is too high! You have " + game.getRemainingAttempts() + " attempts left.");
            } else {
                System.out.println("The number is too low! You have " + game.getRemainingAttempts() + " attempts left.");
            }
        }

        if (game.isFinished()) {
            System.out.println("You have exceeded the max no. of attempts!");
            System.out.println("$$$$$$$$$$$$$$$$ GAME OVER $$$$$$$$$$$$$$$$");
            System.out.println("The answer was: " + game.getSecret());
        }
    }
}
