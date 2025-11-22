package com.tnsif.assignment3;

public class BankingMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		SavingsAccount sa = new SavingsAccount("Kaviya", "SA101", 20000);
        CheckingAccount ca = new CheckingAccount("Anand", "CA102", 15000);

        // Transaction object
        Transaction t = new Transaction();

        // Display transaction fee
        t.showTransactionFee();

        // Perform transactions
        t.performTransaction(sa, 5000, "deposit");
        t.performTransaction(sa, 3000, "withdraw");
        t.performTransaction(ca, 2000, "withdraw");

        // Display total accounts created (Static)
        System.out.println("Total Bank Accounts: " + Bank.getTotalAccounts());
    }

	}


