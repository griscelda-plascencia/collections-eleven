package org.example;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Functionalities system = new Functionalities();

        system.addStudent(1, "Alice", new ArrayList<>(List.of(85.0, 90.0, 78.0)));
        system.addStudent(2, "Bob", new ArrayList<>(List.of(88.0, 92.0, 80.0)));

        system.updateGrades(1, new ArrayList<>(List.of(87.0, 91.0, 82.0)));

        System.out.println("Alice's average: " + system.retrieveAverageGrade(1));
        System.out.println("Bob's average: " + system.retrieveAverageGrade(2));
    }
}