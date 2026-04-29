public class Account { // Represents a user’s bank account. 
// It stores important data like the balance and PIN, and handles actions such as depositing and withdrawing money.

    private double balance;
    private int pin;

    public Account(int accountNumber, double balance, int pin){ //contstructor for accountnumber, balance and pin
        this.balance = balance;
        this.pin = pin;
    }
    public double getBalance(){ // method to get current balance
        return balance;
    }
    public void deposit(double amount){ // method to perform deposits
        balance = balance + amount;
    }
    public void withdraw(double amount){ // method to perform withdrawals
        balance = balance - amount;
    }
    public boolean validatePin(int inputPin){ // method to check pin
        return inputPin == pin;
    }


    

    
    
}