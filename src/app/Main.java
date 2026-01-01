package app;

import model.*;
import service.*;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) throws FileNotFoundException {
        ArrayList<Person> people = new ArrayList<>();
        File file1 = new File("C://Users//milan//IdeaProjects//assignment2//src//students_data");
        File file2 = new File("C://Users//milan//IdeaProjects//assignment2//src//employees_data");
        Scanner scan1 = new Scanner(file1);
        while (scan1.hasNextLine()) {
            String[] data = scan1.nextLine().split(" ");
            Student student = new Student(data[0], data[1], Double.parseDouble(data[2]));
            people.add(student);
        }
        scan1.close();
        Scanner scan2 = new Scanner(file2);
        while (scan2.hasNextLine()) {
            String[] data = scan2.nextLine().split(" ");
            Employee employee = new Employee(data[0], data[1], data[2], Double.parseDouble(data[3]));
            people.add(employee);
        }
        scan2.close();

        Collections.sort(people);

        printData(people);
    }
    public static void printData(Iterable<Person> people){
        for(Person person : people){
            System.out.printf("%s earns %.2f tenge%n", person.toString(), person.getPaymentAmount());
        }
    }
}
