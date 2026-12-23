package bankAccountSimulator;

import java.util.*;

public class Account {
    // account number, owner name, and balance
    private long accountNumber;
    private String ownerName;
    private double balance;

    public double getBalance() {
        return balance;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public long getAccountNumber() {
        return accountNumber;
    }

    public Account(long accountNumber, String ownerName, double balance) {
        if (balance < 0) {
            throw new IllegalArgumentException("starting balance cannot be negative!");
        }
        this.accountNumber = accountNumber;
        this.ownerName = ownerName;
        this.balance = balance;

    }

    // Deposit
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            transactions.add("Deposit: " + amount);
        } else {
            throw new IllegalArgumentException("Deposit must be positive!");
        }

    }

    // withdraw
    public void withdraw(double amount) throws InsufficientFundsException {
        if (amount > 0) {
            if (amount <= balance) {
                balance -= amount;
                transactions.add("Withdrawal: " + amount);
            } else {
                throw new InsufficientFundsException("Insufficient Funds!");
            }
        } else {
            throw new IllegalArgumentException("Withdrawal must be positive!");
        }
    }

    // to store the withdraws and the deposits
    private ArrayList<String> transactions = new ArrayList<>();

    public void printStatement() {
        for (String t : transactions) {
            System.out.println(t);
        }
        System.out.println("Balance: " + balance);
    }

}
