public class ATM { // Acts as the controller of the system. 
// It connects the GUI to the account and processes user actions like login, deposits, withdrawals, and balance checks.
    
    private Account account; 

    public ATM(Account account){ // constructor to set up the account for the ATM
        this.account = account;
    }

    public boolean validatePin(int inputPin){ // method to validate the pin entered by the user
        return account.validatePin(inputPin);
    }

    public double getBalance(){ // method to get the current balance of the account
        return account.getBalance();
    }

    public void performDeposit(double amount){ // method to perform deposits
        account.deposit(amount);
    }

    public void performWithdraw(double amount){ // method to perform withdrawals
        account.withdraw(amount);
    }
}
