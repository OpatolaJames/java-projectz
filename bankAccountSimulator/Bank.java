package bankAccountSimulator;
import java.util.HashMap;

public class Bank {
    private HashMap<Long, Account> accounts = new HashMap<>();

    public void createAccount(long accountNumber, String ownerName, double startingBalance) {
        Account acc = new Account(accountNumber, ownerName, startingBalance);
        accounts.put(accountNumber, acc);
    }
}