package model;

import service.Payable;

public abstract class Person implements Payable, Comparable<Person> {
    private static int nextId = 1;
    protected int id;
    protected String name;
    protected String surname;

    public Person() {
        id = nextId++;
    }

    public Person(String name, String surname) {
        this();
        this.name = name;
        this.surname = surname;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSurname() {
        return surname;
    }

    public void setSurname(String surname) {
        this.surname = surname;
    }

    @Override
    public String toString() {
        return "Person " + id + " " + name + " " + surname;
    }

    public String getPosition() {
        return "Person";
    }

    @Override
    public int compareTo(Person anotherPerson) {
        if (this.getPaymentAmount() > anotherPerson.getPaymentAmount()) {
            return 1;
        }
        if (this.getPaymentAmount() < anotherPerson.getPaymentAmount()) {
            return -1;
        }
        return 0;
    }
}
