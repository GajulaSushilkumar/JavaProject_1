package com.student.service;

import com.student.model.Student;
import java.util.ArrayList;

public class DuplicateService {
    private ArrayList<Student> students = new ArrayList<>();

    public void addStudent(Student student) {
        boolean exists = false;
        for (Student s : students) {
            if (s.getId() == student.getId()) {
                exists = true;
                break;
            }
        }
        if (!exists) {
            students.add(student);
        } else {
            System.out.println("Duplicate not added!");
        }
    }

    public void display() {
        for (Student s : students) {
            System.out.println(s);
        }
    }
}