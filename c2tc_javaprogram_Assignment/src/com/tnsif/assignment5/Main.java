package com.tnsif.assignment5;
import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);

        // First input: CSV
        String input = sc.nextLine();
        String[] parts = input.split(",");

        String stageEvent = parts[0];
        String customer = parts[1];
        Integer noOfSeats = Integer.parseInt(parts[2]);

        TicketBooking tb = new TicketBooking(stageEvent, customer, noOfSeats);

        int choice = sc.nextInt();
        sc.nextLine(); // consume newline

        // Display common booking details
        System.out.println("Stage event:" + tb.getStageEvent());
        System.out.println("Customer:" + tb.getCustomer());
        System.out.println("Number of seats:" + tb.getNoOfSeats());

        switch (choice) {

            case 1: // Cash
                Double cashAmount = sc.nextDouble();
                tb.makePayment(cashAmount);
                break;

            case 2: // Wallet
                Double walletAmount = sc.nextDouble();
                sc.nextLine();
                String walletNumber = sc.nextLine();
                tb.makePayment(walletAmount, walletNumber);
                break;

            case 3: // Credit Card
                String holderName = sc.nextLine();
                Double amount = sc.nextDouble();
                sc.nextLine();
                String cardType = sc.nextLine();
                String ccv = sc.nextLine();
                tb.makePayment(holderName, amount, cardType, ccv);
                break;

            default:
                System.out.println("Invalid choice");
        }
    }


	}


