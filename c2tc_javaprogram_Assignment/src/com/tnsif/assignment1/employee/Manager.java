package com.tnsif.assignment1.employee;

public class Manager extends Employee{
	private String department;
    private int teamSize;

    public Manager() {}

    public Manager(String name, int id, double salary, String department, int teamSize) {
        super(name, id, salary);
        this.department = department;
        this.teamSize = teamSize;
    }

    /** @return department of the manager */
    public String getDepartment() {
        return department;
    }

    /** @param department to set */
    public void setDepartment(String department) {
        this.department = department;
    }

    /** @return team size handled by the manager */
    public int getTeamSize() {
        return teamSize;
    }

    /** @param teamSize to set */
    public void setTeamSize(int teamSize) {
        this.teamSize = teamSize;
    }
}


