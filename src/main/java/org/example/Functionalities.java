package org.example;

import java.util.ArrayList;
import java.util.TreeMap;

public class Functionalities {
    TreeMap<Integer, Student> map = new TreeMap<>();

    public boolean addStudent(int ID, String name, ArrayList<Double> grades) {
        if (ID == 0 || name == null || grades == null)
            throw new NullPointerException("Values cannot be null");

        return map.put(ID, new Student(name, grades)) == null;
    }

    public boolean updateGrades(int ID, ArrayList<Double> grades) {
        if (ID == 0 || grades == null)
            throw new NullPointerException("Values cannot be null");

        Student student = map.get(ID);
        if (student == null) return false;
        student.grades = grades;
        return true;
    }

    public Double retrieveAverageGrade(int ID) {
        Student student = map.get(ID);
        if (student == null || student.grades.isEmpty()) return null;
        double sum = 0.0;
        for (Double grade : student.grades) {
            sum += grade;
        }
        return sum / student.grades.size();
    }
}
