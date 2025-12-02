package dev.mahi.projects;

import java.util.Random;
import java.util.Scanner;

public class GuessNumber {
    public static int genRandomNumber(int min, int max) {
        Random rand = new Random();
        return rand.nextInt(max - min + 1) + min;
    }

    public static void main(String[] args) {
        int rNum = genRandomNumber(1, 100);
        Scanner sc = new Scanner(System.in);
//        System.out.println(rNum);
        boolean guessed = false;
        int attempts = 0;

        System.out.println("Welcome to the Number Guessing Game!");
        System.out.println("I'm thinking of a number between 1 and 100.");
        System.out.println("You can pick the difficulty.");
        System.out.println();
        System.out.println("Please select the difficulty level:");
        System.out.println("1. Easy (10 chances)");
        System.out.println("2. Medium (5 chances)");
        System.out.println("3. Hard (3 chances)");

        System.out.print("Enter your choice: ");
        int maxAttempts;

        while (true) {
            maxAttempts = sc.nextInt();
            sc.nextLine();
            if (maxAttempts == 1) { maxAttempts = 10; break;}
            else if (maxAttempts == 2) { maxAttempts = 5; break;}
            else if (maxAttempts == 3) { maxAttempts = 3; break;}
            else System.out.println("Invalid choice. Enter 1, 2, or 3.");
        }

        while (!guessed) {
            System.out.print("Enter your guess: ");
            int guess;
            while (true) {
                if (sc.hasNextInt()) {
                    guess = sc.nextInt();
                    break;
                }
                else System.out.println("Please enter a valid integer.");
                sc.nextLine();
            }


            if (attempts < maxAttempts) {
                attempts++;
                if (maxAttempts - attempts == 1) System.out.println("Last Chance...");
                if (guess == rNum) {
                    System.out.println("Congratulations! You guessed the correct number in " + attempts + " attempts.");
                    guessed = true;
                    break;
                } else if (guess > rNum) {
                    System.out.println("The number is less than " + guess);
                    System.out.println("You remaining attempts: " + (maxAttempts - attempts));

                }
                else System.out.println("The number is greater than " + guess);
            } else {
                System.out.println("xxxxxxxx GAME OVER xxxxxxxx");
                System.out.println("You have used all your attempts.");
                System.out.println("the number was " + rNum);
                guessed = true;
            }
        }

        sc.close();
    }
}
