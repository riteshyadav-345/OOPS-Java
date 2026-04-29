package q23127;
import java.util.Scanner;

// Base class: Account
class Account {
    String accountNumber;
    double balance;

    // Method to take user input for account number
    public void inputDetails() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter account number: ");
        accountNumber = sc.nextLine();
    }

    // Method to display the current balance
    public void displayBalance() {
        System.out.println("Current balance: " + balance);
    }
}

// Derived class: Transaction (inherits from Account)
class Transaction extends Account {
    double amount;

    // Method to take user input for transaction amount
    public void inputAmount() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter transaction amount: ");
        amount = sc.nextDouble();
    }

    // Method to perform transaction (add amount to balance)
    public void performTransaction() {
        balance += amount;
        System.out.println("Transaction Successful!");
        displayBalance();
    }
}

// Main class (already provided)
public class BankingSystem {
    public static void main(String[] args) {
        Transaction transaction = new Transaction();
        transaction.inputDetails();
        transaction.displayBalance();
        transaction.inputAmount();
        transaction.performTransaction();
    }
}
