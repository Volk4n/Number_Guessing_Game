package two;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String playAgain = "Y";

        while (playAgain.equals("Y")) {

            System.out.print("Enter # of max attempts: ");
            int maxAttempt = scanner.nextInt();

            NumberGame newGame = new NumberGame(maxAttempt);

            boolean exit = false;
            while (!exit) {

                System.out.print("Enter your guess:");
                int guess = scanner.nextInt();

                if (newGame.attemptCounter()) {
                    System.out.println("******* YOU LOST *******");
                    System.out.println("**Max attempts reached**");
                    System.out.println("The number was: " + newGame.getTargetNumber());
                    exit = true;
                } else {
                    if (newGame.checkGuess(guess)) {
                        System.out.println("You guessed " + newGame.getTargetNumber() + " correct");
                        exit = true;
                    } else {
                        newGame.guessTips(guess);
                    }
                }
            }
            System.out.print("Do you want to play again!: ");
            playAgain = scanner.next().toUpperCase();
        }
        scanner.close();
    }
}
