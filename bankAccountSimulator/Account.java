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
        this.accountNumber = accountNumber;
        this.ownerName =  ownerName;
        this.balance = balance;
        
       }
       public void deposit(double amount){
        if(amount>0){
            balance+= amount;
        }
        else{
            System.out.println("Deposit must be positive!");
        }

       }
       public void withdraw(double amount){
        if (amount>0){
            if (amount<=balance){
                balance-=amount;
            }
            else{
                System.out.println("Insufficient funds!");
            }
        }
        else{
            System.out.println("Withdrawal must be positive!");
        }
       }
}

  
       
