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
    public void transfer(long fromNumber, long toNumber, double amount)
        throws AccountNotFoundException, InsufficientFundsException {
    Account from = getAccount(fromNumber);
    Account to = getAccount(toNumber);
    from.withdraw(amount);
    to.deposit(amount);
}

}