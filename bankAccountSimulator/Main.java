package bankAccountSimulator;
import java.util.Scanner;
public class Main {
     public static void main(String[] args) {
        Bank bank = new Bank();

        Scanner input = new Scanner(System.in);
boolean running = true;
while (running) {
    System.out.println("1. Create account");
    System.out.println("2. Deposit");
    System.out.println("3. Withdraw");
    System.out.println("4. Transfer");
    System.out.println("5. Statement");
    System.out.println("0. Exit");
    System.out.print("Choose: ");
    int choice = input.nextInt();
    if (choice == 0) {
        running = false;
    } else {
        System.out.println("You chose " + choice);
    }
}
// bank.createAccount(1234567890L, "opajr", 1000);
// bank.createAccount(1111111111L, "temi", 200);
// try {
//     bank.transfer(1234567890L, 1111111111L, 300);
//     System.out.println(bank.getAccount(1234567890L).getBalance());
//     System.out.println(bank.getAccount(1111111111L).getBalance());
// } catch (AccountNotFoundException e) {
//     System.out.println(e.getMessage());
// } catch (InsufficientFundsException e) {
//     System.out.println(e.getMessage());
// }
//     Bank bank = new Bank();
// bank.createAccount(1234567890, "opajr", 1000);
// try {
//     Account found = bank.getAccount(123_456_7890);
//     found.deposit(500);
//     System.out.println(found.getBalance());
//     bank.getAccount(987_654_3210L);   // a number that doesn't exist
// } catch (AccountNotFoundException e) {
//     System.out.println(e.getMessage());
// }
        //     Account acc = new Account(1234567890, "opajr", 1000);
    //     acc.deposit(500);
    //     try {
    //         acc.withdraw(200);
    //     } catch (InsufficientFundsException e) {
    //         System.out.println(e.getMessage());
    //     }
    //     acc.printStatement();

        // System.out.println(acc.getBalance());
        // System.out.println(acc.getOwnerName());
        // System.out.println(acc.getAccountNumber());
        // acc.deposit(0);
        // System.out.println(acc.getBalance());
        // try {
        // acc.withdraw(200);
        // System.out.println(acc.getBalance());
        // acc.withdraw(-10);
        // System.out.println(acc.getBalance());
        // acc.withdraw(99999999);

        // } catch (InsufficientFundsException e) {

        // System.out.println(e.getMessage());

        // }System.out.println(acc.getBalance());
        // Account accc = new Account(1234567890, "opajr", -500);
        // System.out.println(accc.getBalance());
    }
}
