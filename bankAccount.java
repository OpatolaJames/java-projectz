// Import Scanner so the program can read input from the console.
import java.util.Scanner;

// Represents a bank account and its basic operations.
public class bankAccount {
    // Store the account holder's name, balance, and PIN.
    String accountHolderName = "James Opatola";
    int accountBalance = 1_000_000;
    int accountPin = 1234;

    // Track whether the account is locked and how many incorrect PINs were entered.
    boolean isLockedStatus = false;
    int failedAttempts = 0;

    // Check whether the entered PIN is correct and the account is unlocked.
    public boolean verifyPin(int inputPin) {
        if (isLockedStatus) {
            System.out.println("Account is locked");
            return false;
        } else if (inputPin == accountPin) {
            System.out.println("PIN verified");
            return true;
        } else {
            // Count incorrect PIN entries and lock the account after three failures.
            failedAttempts++;
            if (failedAttempts >= 3) {
                isLockedStatus = true;
                System.out.println("Account is locked");
            } else {
                System.out.println("Wrong PIN!");
            }
            return false;
        }
    }

    // Display the account balance if the supplied PIN is correct.
    public int checkBalance(int inputPin) {
        if (inputPin == accountPin) {
            System.out.println(accountBalance);
        } else {
            System.out.println("Wrong PIN!");
        }

        // Return 0; the balance is displayed above rather than returned.
        return 0;
    }

    // Add a positive deposit amount to the account balance.
    public int deposit(int userDeposit) {
        if (userDeposit > 0) {
            System.out.println("Transaction Successful");
            accountBalance += userDeposit;
        } else {
            System.out.println("Enter a valid number");
        }

        // Return the updated account balance.
        return accountBalance;
    }

    // Withdraw a positive amount if the PIN is correct, the account is unlocked,
    // and the balance is sufficient.
    public int withdraw(int inputPin, int withdrawRequest) {
        if (inputPin == accountPin
                && isLockedStatus == false
                && withdrawRequest > 0
                && withdrawRequest <= accountBalance) {
            System.out.println("Transaction Successful");
            accountBalance -= withdrawRequest;
        } else if (inputPin != accountPin) {
            System.out.println("Wrong PIN!");
        } else if (isLockedStatus == true) {
            System.out.println("Account is locked");
        } else if (withdrawRequest <= 0) {
            System.out.println("Enter a valid number");
        } else if (withdrawRequest > accountBalance) {
            System.out.println("Insufficient funds");
        }

        // Return the current account balance.
        return accountBalance;
    }
}

// Runs the bank account menu and reads the user's choices.
class Main {
    public static void main(String[] args) {
        // Set up console input and create the account.
        Scanner input = new Scanner(System.in);
        bankAccount account = new bankAccount();

        // Keep displaying the menu until the user chooses to exit.
        boolean running = true;
        while (running) {
            System.out.println("Welcome to the Bank Account App");
            System.out.println("1. Deposit");
            System.out.println("2. Check Balance");
            System.out.println("3. Withdraw");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");

            int choice = input.nextInt();

            if (choice == 1) {
                // Ask for a deposit amount and add it to the account.
                System.out.println("Enter your amount to be deposited: ");
                int userDeposit = input.nextInt();
                account.deposit(userDeposit);
            } else if (choice == 2) {
                // Ask for the PIN before displaying the balance.
                System.out.println("Enter your PIN: ");
                int inputPin = input.nextInt();
                account.checkBalance(inputPin);
            } else if (choice == 3) {
                // Ask for the PIN and withdrawal amount, then attempt the withdrawal.
                System.out.println("Enter your PIN: ");
                int inputPin = input.nextInt();
                System.out.println("Enter your amount to be withdrawn: ");
                int withdrawRequest = input.nextInt();
                account.withdraw(inputPin, withdrawRequest);
            } else if (choice == 4) {
                // Stop the menu loop and thank the user.
                running = false;
                System.out.println("Thank you for using the Bank Account App");
            } else {
                // Tell the user when they enter a menu choice outside 1–4.
                System.out.println("Invalid choice. Please try again.");
            }
        }
    }
}