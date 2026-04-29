import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class BankSystem {
    public static void main(String[] args) {
        HashMap<Integer, Double> accounts = new HashMap<>();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- Bank Menu ---");
            System.out.println("1. Add New Account");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Display All Accounts");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter Account Number: ");
                    int accNum = sc.nextInt();
                    if (accounts.containsKey(accNum)) {
                        System.out.println("Account already exists!");
                    } else {
                        System.out.print("Enter Initial Balance: ");
                        double balance = sc.nextDouble();
                        accounts.put(accNum, balance);
                        System.out.println("Account created successfully!");
                    }
                    break;

                case 2:
                    System.out.print("Enter Account Number: ");
                    accNum = sc.nextInt();
                    if (accounts.containsKey(accNum)) {
                        System.out.print("Enter Amount to Deposit: ");
                        double deposit = sc.nextDouble();
                        accounts.put(accNum, accounts.get(accNum) + deposit);
                        System.out.println("Deposit successful! New Balance: " + accounts.get(accNum));
                    } else {
                        System.out.println("Account not found!");
                    }
                    break;

                case 3:
                    System.out.print("Enter Account Number: ");
                    accNum = sc.nextInt();
                    if (accounts.containsKey(accNum)) {
                        System.out.print("Enter Amount to Withdraw: ");
                        double withdraw = sc.nextDouble();
                        double currentBalance = accounts.get(accNum);
                        if (withdraw <= currentBalance) {
                            accounts.put(accNum, currentBalance - withdraw);
                            System.out.println("Withdrawal successful! New Balance: " + accounts.get(accNum));
                        } else {
                            System.out.println("Insufficient balance!");
                        }
                    } else {
                        System.out.println("Account not found!");
                    }
                    break;

                case 4:
                    System.out.println("\nAll Accounts and Balances:");
                    for (Map.Entry<Integer, Double> entry : accounts.entrySet()) {
                        System.out.println("Account Number: " + entry.getKey() + ", Balance: $" + entry.getValue());
                    }
                    break;

                case 5:
                    System.out.println("Exiting...");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice! Try again.");
            }
        }
    }
}

