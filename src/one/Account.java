package one;

public class Account {

    private String accountNumber;
    private int pinCode;
    private double balance;

    Account(String accountNumber, int pinCode, double balance) {
        this.accountNumber = accountNumber;
        this.pinCode = pinCode;
        this.balance = balance;
    }

    public double getBalance() {
        return this.balance;
    }

    public boolean validatePin(int enteredPin) {
        return this.pinCode == enteredPin;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            this.balance += amount;
            System.out.println("Success! Balance: $" + this.balance);
        } else {
            System.out.println("Please enter a valid amount");
        }
    }

    public void withdraw(double amount) {
        if (amount > this.balance) {
            System.out.println("Error: Balance is not enough!");
        } else if (amount <= 0){
            System.out.println("Error: Enter a valid amount");
        } else {
            this.balance -= amount;
            System.out.println("Success! You withdrew: $" + amount);
            System.out.println("Remaining Balance: $" + this.balance);
        }
    }

}
