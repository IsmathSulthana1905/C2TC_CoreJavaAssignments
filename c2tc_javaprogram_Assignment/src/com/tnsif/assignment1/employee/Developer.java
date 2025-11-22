package com.tnsif.assignment1.employee;

public class Developer extends Employee{
	private String programmingLanguage;
    private int experience; // in years

    public Developer() {}

    public Developer(String name, int id, double salary, String programmingLanguage, int experience) {
        super(name, id, salary);
        this.programmingLanguage = programmingLanguage;
        this.experience = experience;
    }

    /** @return programming language used by developer */
    public String getProgrammingLanguage() {
        return programmingLanguage;
    }

    /** @param programmingLanguage to set */
    public void setProgrammingLanguage(String programmingLanguage) {
        this.programmingLanguage = programmingLanguage;
    }

    /** @return experience in years */
    public int getExperience() {
        return experience;
    }

    /** @param experience to set */
    public void setExperience(int experience) {
        this.experience = experience;
    }
}


