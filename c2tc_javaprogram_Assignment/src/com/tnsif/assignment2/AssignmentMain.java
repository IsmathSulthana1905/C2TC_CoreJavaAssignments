package com.tnsif.assignment2;

public class AssignmentMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Student s = new Student();

        // Commission object creation
        Commission emp = new Commission();

        // Accept employee details
        emp.acceptDetails();

        // Calculate and display commission
        emp.calculateCommission();
    }

	}


