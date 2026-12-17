package bankAccountSimulator;

public class Account {
    // account number, owner name, and balance
       private long accountNumber;
       private String ownerName;
       private double balance;
        public double getBalance(){
            return balance;
        } 
        public String getOwnerName(){
            return ownerName;
        }
        public long getAccountNumber(){
            return accountNumber;
        }

        
       public Account(long accountNumber, String ownerName, double balance){
        if (balance<0){
            throw new IllegalArgumentException("starting balance cannot be negative!");
        }
        this.accountNumber = accountNumber;
        this.ownerName =  ownerName;
        this.balance = balance;
        
       }
       //Deposit
       public void deposit(double amount){
        if(amount>0){
            balance+= amount;
        }
        else{
           new IllegalArgumentException("Deposit must be positive!");
        }

       }
       public void withdraw(double amount) throws InsufficientFundsException{
        if (amount>0){
            if (amount<=balance){
                balance-=amount;
            }
            else{
                throw new InsufficientFundsException("Insufficient Funds!");
            }
        }
        else{
            new IllegalArgumentException("Deposit must be positive!");
        }
       }
}

  
       
