package model;

public class Employee extends Person {
    private String position;
    private double salary;

    public Employee(String name, String surname, String position, double salary) {
        super(name, surname);
        this.position = position;
        this.salary = salary;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public void setPosition(String position) {
        this.position = position;
    }

    @Override
    public String getPosition() {
        return position;
    }

    @Override
    public String toString() {
        return "Employee " + "id: " + getId() + " " + name + " " + surname + " " + "position: " + getPosition();
    }

    @Override
    public double getPaymentAmount() {
        return salary;
    }
}
