package bankAccountSimulator;
import java.util.HashMap;

public class Bank {
    private HashMap<Long, Account> accounts = new HashMap<>();

    public void createAccount(long accountNumber, String ownerName, double startingBalance) {
        Account acc = new Account(accountNumber, ownerName, startingBalance);
        accounts.put(accountNumber, acc);
    }
    public Account getAccount(long accountNumber) throws AccountNotFoundException {
    Account acc = accounts.get(accountNumber);
    if (acc == null) {
        throw new AccountNotFoundException("Account not found for account number: " + accountNumber);
    }
    return acc;
}

}