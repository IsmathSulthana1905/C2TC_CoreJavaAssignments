package com.tnsif.assignment3;

public class SavingsAccount extends Account{
	 private double interestRate = 0.04; // 4%

	    public SavingsAccount(String holder, String number, double balance) {
	        super(holder, number, balance);
	    }

	    @Override
	    public void deposit(double amount) {
	        balance += amount;
	        System.out.println("Savings Deposit Successful: ₹" + amount);
	    }

	    @Override
	    public void withdraw(double amount) {
	        if (amount <= balance) {
	            balance -= amount;
	            System.out.println("Savings Withdrawal Successful: ₹" + amount);
	        } else {
	            System.out.println("Insufficient balance in Savings Account!");
	        }
	    }

	    @Override
	    public double getBalance() {
	        return balance + (balance * interestRate);
	    }
}
