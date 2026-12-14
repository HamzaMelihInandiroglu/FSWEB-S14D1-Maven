package com.workintech.developers;

public class HRManager extends Employee {
    private JuniorDeveloper[] juniorDevelopers;
    private MidDeveloper[] midDevelopers;
    private SeniorDeveloper[] seniorDevelopers;

    public HRManager(long id, String name, double salary) {
        super(id, name, salary);
        this.juniorDevelopers = new JuniorDeveloper[5];
        this.midDevelopers = new MidDeveloper[5];
        this.seniorDevelopers = new SeniorDeveloper[5];
    }

    public HRManager(long id, String name, double salary,
                     JuniorDeveloper[] juniorDevelopers,
                     MidDeveloper[] midDevelopers,
                     SeniorDeveloper[] seniorDevelopers) {
        super(id, name, salary);
        this.juniorDevelopers = juniorDevelopers;
        this.midDevelopers = midDevelopers;
        this.seniorDevelopers = seniorDevelopers;
    }

    @Override
    public void work() {
        System.out.println("HRManager starts to working");
        setSalary(getSalary() + 2500);
    }

    public void addEmployee(int index, JuniorDeveloper juniorDeveloper) {
        if (index < 0 || index >= juniorDevelopers.length) {
            System.out.println("Invalid index: " + index);
        } else if (juniorDevelopers[index] != null) {
            System.out.println("Index " + index + " is already occupied.");
        } else {
            juniorDevelopers[index] = juniorDeveloper;
        }
    }

    public void addEmployee(int index, MidDeveloper midDeveloper) {
        if (index < 0 || index >= midDevelopers.length) {
            System.out.println("Invalid index: " + index);
        } else if (midDevelopers[index] != null) {
            System.out.println("Index " + index + " is already occupied.");
        } else {
            midDevelopers[index] = midDeveloper;
        }
    }

    public void addEmployee(int index, SeniorDeveloper seniorDeveloper) {
        if (index < 0 || index >= seniorDevelopers.length) {
            System.out.println("Invalid index: " + index);
        } else if (seniorDevelopers[index] != null) {
            System.out.println("Index " + index + " is already occupied.");
        } else {
            seniorDevelopers[index] = seniorDeveloper;
        }
    }
}