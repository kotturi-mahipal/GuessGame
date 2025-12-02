package dev.mahi.projects;

public class GuessResult {
    private final GuessResultType type;
    private final int remainingAttempts;

    public GuessResult(GuessResultType type, int remainingAttempts) {
        this.type = type;
        this.remainingAttempts = remainingAttempts;
    }

    public GuessResultType getResultType() {
        return type;
    }

    public int getRemainingAttempts() { return remainingAttempts; }

    public boolean isCorrect() {
        return type == GuessResultType.CORRECT;
    }
}
