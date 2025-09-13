package model;

public class Employee extends Person {
    private int salary;
    private int accessLevel;

    public Employee(String name,int salary, int accessLevel) {
        super(name);
        this.salary = salary;
        this.accessLevel = accessLevel;
    }

    public int getSalary() {
        return salary;
    }

    public int getAccessLevel() {
        return accessLevel;
    }
}
