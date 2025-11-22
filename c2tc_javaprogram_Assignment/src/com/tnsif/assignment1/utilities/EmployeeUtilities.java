package com.tnsif.assignment1.utilities;
import com.tnsif.assignment1.employee.Employee;


public class EmployeeUtilities {

    public void printEmployeeDetails(Employee emp) {
        System.out.println("Name: " + emp.getName());
        System.out.println("Employee ID: " + emp.getEmployeeId());
        System.out.println("Salary: " + emp.getSalary());
    }

    
    public void updateSalary(Employee emp, double newSalary) {
        emp.setSalary(newSalary);
    }
}
