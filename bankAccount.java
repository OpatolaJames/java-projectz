public class bankAccount{
    String accountHolderName = "James Opatola";
    int accountBalance = 1_000_000 ;
    int accountPin = 1234 ;
    boolean isLockedStatus = false ;

    public int checkBalance(int inputPin) {
        if (inputPin == accountPin)
            System.out.println(accountBalance);
        else
            System.out.println("Wrong PIN!");
        return  0 ;

    }

    public int deposit(int userDeposit) {
        if (userDeposit > 0)
            System.out.println("Transaction Successful");
        else 
            System.out.println("Enter a valid number");
        return  userDeposit + accountBalance ;
        
    }
    public int withdraw(int inputPin, int withdrawRequest){
        if (inputPin == accountPin && isLockedStatus == false && withdrawRequest > 0 && withdrawRequest <= accountBalance)
            System.out.println("Transaction Successful");
        else if (inputPin != accountPin)
            System.out.println("Wrong PIN!");
        else if (isLockedStatus == true)
            System.out.println("Account is locked");
        else if (withdrawRequest < 0)
            System.out.println("Enter a valid number");
        else if (withdrawRequest > accountBalance)
            System.out.println("Insufficient funds");
        return  accountBalance - withdrawRequest ;
    }
}