package two;

import java.util.Random;

public class NumberGame {

    private final int targetNumber;
    private int attemptCount;
    private final int maxAttempt;

    NumberGame(int maxAttempt) {
        this.attemptCount = 0;
        this.maxAttempt = maxAttempt;

        Random random = new Random();
        this.targetNumber = random.nextInt(1,100);
    }

    public boolean checkGuess(int guess) {
        if (guess == targetNumber) {
            return true;
        } else {
            return false;
        }
    }

    public void guessTips(int guess) {
        if (guess > targetNumber) {
            System.out.println("*Enter a smaller number*");
        } else if (guess < targetNumber) {
            System.out.println("*Enter a larger number*");
        }
    }

    public boolean attemptCounter() {
        attemptCount += 1;
        if (maxAttempt <= attemptCount) {
            return true;
        } else {
            return false;
        }
    }

    public int getTargetNumber() {
        return targetNumber;
    }
}
