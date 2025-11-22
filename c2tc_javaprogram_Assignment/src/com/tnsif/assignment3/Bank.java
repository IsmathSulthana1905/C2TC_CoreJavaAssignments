package com.tnsif.assignment3;

public class Bank {
	private static int totalAccounts = 0;

    // static method to return total accounts
    public static int getTotalAccounts() {
        return totalAccounts;
    }

    // method to increase count when a new account is created
    public static void incrementAccounts() {
        totalAccounts++;
    }

}
