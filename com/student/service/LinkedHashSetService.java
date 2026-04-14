package com.student.service;

import com.student.model.Student;
import java.util.ArrayList;
import java.util.LinkedHashSet;

public class LinkedHashSetService {
    public void demonstrateLinkedHashSet(ArrayList<Student> list) {
        LinkedHashSet<Student> set = new LinkedHashSet<>(list);
        System.out.println("--- LinkedHashSet ---");
        for (Student s : set) {
            System.out.println(s);
        }
    }
}