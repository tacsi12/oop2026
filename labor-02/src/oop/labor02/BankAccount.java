package oop.labor02;

public class BankAccount {
    private String accountNumber;
    private double balance;

    public BankAccount(String number){
        accountNumber = number;
    }

    public String getAccountNumber(){
        return  accountNumber;
    }
    public double getBalance(){
        return  balance;
    }

    public void deposit(double n){
        if(n < 0.0) return;
        balance += n;
    }

    public boolean withdraw(double n){
        if(balance < n || n < 0.0) return false;
        balance -= n;
        return true;
    }
}
