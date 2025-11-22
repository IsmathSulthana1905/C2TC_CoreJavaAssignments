package com.tnsif.assignment1.employee;

public class Employee {
	private String name;
    private int employeeId;
    private double salary;

    /** Default Constructor */
    public Employee() {}

    /** Parameterized Constructor */
    public Employee(String name, int employeeId, double salary) {
        this.name = name;
        this.employeeId = employeeId;
        this.salary = salary;
    }

    /** @return name of the employee */
    public String getName() {
        return name;
    }

    /** @param name to set for employee */
    public void setName(String name) {
        this.name = name;
    }

    /** @return employee ID */
    public int getEmployeeId() {
        return employeeId;
    }

    /** @param employeeId to set */
    public void setEmployeeId(int employeeId) {
        this.employeeId = employeeId;
    }

    /** @return salary of the employee */
    public double getSalary() {
        return salary;
    }

    /** @param salary to set */
    public void setSalary(double salary) {
        this.salary = salary;
    }
}

