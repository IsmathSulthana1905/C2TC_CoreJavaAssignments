package com.tnsif.assignment1;
import com.tnsif.assignment1.employee.Developer;
import com.tnsif.assignment1.employee.Manager;
import com.tnsif.assignment1.utilities.EmployeeUtilities;

public class AssignmentMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Manager manager = new Manager("Anand", 101, 75000, "Sales", 10);
        Developer developer = new Developer("Kaviya", 102, 60000, "Java", 2);

        EmployeeUtilities util = new EmployeeUtilities();

        System.out.println("=== Manager Details ===");
        util.printEmployeeDetails(manager);

        System.out.println("\n=== Developer Details ===");
        util.printEmployeeDetails(developer);

        System.out.println("\nUpdating Developer Salary...");
        util.updateSalary(developer, 65000);

        System.out.println("Updated Developer Details:");
        util.printEmployeeDetails(developer);
    }

	}

