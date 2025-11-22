package com.tnsif.assignment3;

public class Transaction {
	private final double transactionFee = 10.0;

    /**
     * final method: cannot be overridden
     * Ensures consistent transaction process
     */
    public final void performTransaction(Account account, double amount, String type) {

        System.out.println("\n--- Transaction Started ---");

        if (type.equalsIgnoreCase("deposit")) {
            account.deposit(amount);
        } else if (type.equalsIgnoreCase("withdraw")) {
            account.withdraw(amount);
        }

        System.out.println("Transaction Fee Applied: ₹" + transactionFee);
        System.out.println("Final Balance: ₹" + account.getBalance());

        System.out.println("--- Transaction Completed ---\n");
    }

    // method to show final variable usage
    public void showTransactionFee() {
        System.out.println("Fixed Transaction Fee: ₹" + transactionFee);
    }

}
