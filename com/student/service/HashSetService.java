package com.student.service;

import com.student.model.Student;
import java.util.ArrayList;
import java.util.HashSet;

public class HashSetService {
    public void demonstrateHashSet(ArrayList<Student> list) {
        HashSet<Student> set = new HashSet<>(list);
        System.out.println("--- HashSet ---");
        for (Student s : set) {
            System.out.println(s);
        }
    }
}