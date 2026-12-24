import models.Employee;
import models.Person;
import models.Student;

import java.util.ArrayList;
import java.util.Collections;

public class Main {
    public static void main(String[] args) {
        ArrayList<Person> people = new ArrayList<>();
        Person p1 = new Employee("Sami", "Ashim", "ProCsPlayer", 500000);
        Person p2 = new Student("Azat", "Rakhimov", 3.5);
        Person p3 = new Student("Danil", "Golubenko", 2.1);
        Person p4 = new Employee("Sardaly", "Alkhan", "Manager", 50000);
        people.add(p1);
        people.add(p2);
        people.add(p3);
        people.add(p4);
        Collections.sort(people);
        printData(people);
    }
    public static void printData(Iterable<Person> people) {
        for (Person person : people) {
            System.out.printf("%s earns %.2f tenge%n", person, person.getPaymentAmount());
        }
    }
}