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
            } else if (choice == 1) {
                System.out.print("Account number: ");
                long number = input.nextLong();
                System.out.print("Owner name: ");
                String name = input.next();
                System.out.print("Starting balance: ");
                double start = input.nextDouble();
                bank.createAccount(number, name, start);
                System.out.println("Account created.");
            } else {
                System.out.println("You chose " + choice);
            }
        }
    }
}