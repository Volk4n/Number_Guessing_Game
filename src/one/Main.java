package one;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        Scanner scanner = new Scanner(System.in);

        Account myAccount = new Account("DE123", 123456, 1000);

        System.out.println("Welcome to Volkan ATM!");
        System.out.print("Please enter your PIN: ");
        int enteredPin = scanner.nextInt();

        if (myAccount.validatePin(enteredPin)) {
            boolean isRunning = true;
            System.out.println("Logged In!");

            while (isRunning) {
                System.out.println("\n --- ATM MENU ---");
                System.out.println("1. Check Balance");
                System.out.println("2. Deposit Money");
                System.out.println("3. Withdraw Money");
                System.out.println("4. Exit");
                System.out.print("Choose an option: ");
                int choice = scanner.nextInt();

                switch (choice) {

                    case 1:
                        System.out.println("Current Balance: $" + myAccount.getBalance());
                        break;
                    case 2:
                        System.out.println("Enter the amount that you want to deposit: ");
                        double depositAmount = scanner.nextDouble();
                        myAccount.deposit(depositAmount);
                        break;
                    case 3:
                        System.out.println("Enter the amount that you want to withdraw: ");
                        double withdrawAmount = scanner.nextDouble();
                        myAccount.withdraw(withdrawAmount);
                        break;
                    case 4:
                        System.out.println("Logging out...");
                        Thread.sleep(1000);
                        System.out.println("Bye!");
                        isRunning = false;
                        break;
                    default:
                        System.out.println("Invalid Option! Please try again.");
                }
            }
        } else {
            System.out.println("Wrong PIN! System exiting...");
        }



        scanner.close();
    }
}
