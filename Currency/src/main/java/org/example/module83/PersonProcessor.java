package org.example.module83;

import java.util.ArrayList;
import java.util.List;

public class PersonProcessor {
    public static void main(String[] args) {
        List<Person> people = new ArrayList<Person>();
        people.add(new Person("Alice", 30, "New York"));
        people.add(new Person("Bob", 25, "Los Angeles"));
        people.add(new Person("Charlie", 35, "Chicago"));

        System.out.println("Original list:");

        people.sort((p1, p2) -> Integer.compare(p1.getAge(), p2.getAge()));

        System.out.println("Sorted list by age:");
        people.forEach(System.out::println);

        String targetCity = "New York";
        people.removeIf((person) -> !person.getCity().equalsIgnoreCase(targetCity));
    }
}
