package com.tnsif.assignment2;
import java.util.Scanner;
public class Commission {
	private String name;
    private String address;
    private String phone;
    private double sales_amount;

    /**
     * Accepts details of the sales employee
     */
    public void acceptDetails() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Employee Name: ");
        name = sc.nextLine();

        System.out.print("Enter Employee Address: ");
        address = sc.nextLine();

        System.out.print("Enter Employee Phone: ");
        phone = sc.nextLine();

        System.out.print("Enter Sales Amount: ");
        sales_amount = sc.nextDouble();
    }

    /**
     * Calculates and displays commission based on sales amount
     */
    public void calculateCommission() {

        double commission;

        if (sales_amount >= 100000) {
            commission = sales_amount * 0.10;
        } else if (sales_amount >= 50000) {
            commission = sales_amount * 0.05;
        } else if (sales_amount >= 30000) {
            commission = sales_amount * 0.03;
        } else {
            commission = 0;
        }

        // Displaying details
        System.out.println("\n===== Employee Commission Details =====");
        System.out.println("Name        : " + name);
        System.out.println("Address     : " + address);
        System.out.println("Phone       : " + phone);
        System.out.println("Sales Amount: " + sales_amount);
        System.out.println("Commission  : " + commission);
    }

}
