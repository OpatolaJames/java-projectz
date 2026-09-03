import java.util.Scanner;
public class bankAccount{
    String accountHolderName = "James Opatola";
    int accountBalance = 1_000_000 ;
    int accountPin = 1234 ;
    boolean isLockedStatus = false ;
    int failedAttempts = 0 ;

    public class boolean verifyPin(int inputPin) {
        if (isLockedStatus)
            System.out.println("Account is locked");
        else if (inputPin == accountPin) {
            System.out.println("PIN verified");
            return true;
        }
        else {
            failedAttempts++;
            if (failedAttempts >= 3) {
                isLockedStatus = true;
                System.out.println("Account is locked");
            }
            else {
                System.out.println("Wrong PIN!");
            }
            return false;
        }
    }

    public int checkBalance(int inputPin) {
        if (inputPin == accountPin)
            System.out.println(accountBalance);
        else
            System.out.println("Wrong PIN!");

        return  0 ;

    }
    public int deposit(int userDeposit) {
        if (userDeposit > 0){
            System.out.println("Transaction Successful");
            accountBalance += userDeposit ;
        }
        else 
            System.out.println("Enter a valid number");
        return   accountBalance ;
        
    }
    public int withdraw(int inputPin, int withdrawRequest){
        if (inputPin == accountPin && isLockedStatus == false && withdrawRequest > 0 && withdrawRequest <= accountBalance){
            System.out.println("Transaction Successful");
            accountBalance -= withdrawRequest ;
        }
        else if (inputPin != accountPin)
            System.out.println("Wrong PIN!");
        else if (isLockedStatus == true)
            System.out.println("Account is locked");
        else if (withdrawRequest <= 0)
            System.out.println("Enter a valid number");
        else if (withdrawRequest > accountBalance)
            System.out.println("Insufficient funds");
         return  accountBalance ;
    }
}
class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        bankAccount account = new bankAccount();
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
                System.out.println("Enter your amount to be deposited: ");
                int userDeposit = input.nextInt();
                account.deposit(userDeposit);
            }
            else if (choice == 2) {
                System.out.println("Enter your PIN: ");
                int inputPin = input.nextInt();
                account.checkBalance(inputPin);
            }
            else if (choice == 3) {
                System.out.println("Enter your PIN: ");
                int inputPin = input.nextInt();
                System.out.println("Enter your amount to be withdrawn: ");
                int withdrawRequest = input.nextInt();
                account.withdraw(inputPin, withdrawRequest);
            }
            else if (choice == 4) {
                running = false;
                System.out.println("Thank you for using the Bank Account App");
            }
            else {
                System.out.println("Invalid choice. Please try again.");
            }
        }
    }
}
    

