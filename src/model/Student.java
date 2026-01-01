package model;

public class Student extends Person {
    private double gpa;
    public static final double min_gpa = 2.67;
    public static final double stipend = 36600.00;

    public Student(String name, String surname, double gpa) {
        super(name, surname);
        this.gpa = gpa;
    }

    public double getGpa() {
        return gpa;
    }
    public void setGpa(double gpa) {
        this.gpa = gpa;
    }
    @Override
    public String toString() {
        return "Student " + "id: " + getId() + " " + name + " " + surname + " " + "gpa: " + gpa;
    }

    @Override
    public String getPosition() {
        return "Student";
    }

    @Override
    public double getPaymentAmount(){
        if(this.gpa >= min_gpa){
            return stipend;
        }
        return 0.00;
    }
}
