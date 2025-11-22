package com.tnsif.assignment3;

public class CheckingAccount extends Account{
	private double overdraftLimit = 5000;

    public CheckingAccount(String holder, String number, double balance) {
        super(holder, number, balance);
    }

    @Override
    public void deposit(double amount) {
        balance += amount;
        System.out.println("Checking Deposit Successful: ₹" + amount);
    }

    @Override
    public void withdraw(double amount) {
        if (amount <= balance + overdraftLimit) {
            balance -= amount;
            System.out.println("Checking Withdrawal Successful: ₹" + amount);
        } else {
            System.out.println("Withdrawal exceeds overdraft limit!");
        }
    }

    @Override
    public double getBalance() {
        return balance;
    }
}
