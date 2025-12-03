package dev.mahi.projects;

import java.util.Random;

class Game {
    private final int min;
    private final int max;
    private final int secret;
    private final int maxAttempts;
    private int attempts;
    private boolean won;

    public Game (int min, int max, int maxAttempts) {
        this.min = min;
        this.max = max;
        this.maxAttempts = maxAttempts;
        secret = generateRandomNumber(min, max);
    }

    private int generateRandomNumber(int min, int max) {
        return new Random().nextInt(max - min + 1) + min;
    }

    public GuessResult makeGuess(int guess) {
        attempts++;
        if (guess == secret) return new GuessResult(GuessResultType.CORRECT, getRemainingAttempts());
        else if (guess  > secret) return new GuessResult(GuessResultType.TOO_HIGH, getRemainingAttempts());
        else return new GuessResult(GuessResultType.TOO_LOW, getRemainingAttempts());
    }

    public boolean isFinished() {
        return attempts >= maxAttempts;
    }

    public int getRemainingAttempts() {
        return maxAttempts - attempts;
    }

    public int getAttempts() {
        return attempts;
    }

    public int getSecret() {
        return secret;
    }
}