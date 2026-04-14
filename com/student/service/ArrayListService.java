package com.student.service;

import com.student.model.Student;
import java.util.ArrayList;

public class ArrayListService {
    public ArrayList<Student> demonstrateArrayList() {
        ArrayList<Student> students = new ArrayList<>();
        students.add(new Student(1, "Alice", "Math"));
        students.add(new Student(2, "Bob", "Science"));
        students.add(new Student(3, "Charlie", "History"));
        students.add(new Student(4, "David", "English"));
        students.add(new Student(5, "Eve", "Art"));

        System.out.println("--- ArrayList ---");
        for (Student s : students) {
            System.out.println(s);
        }
        return students;
    }
}