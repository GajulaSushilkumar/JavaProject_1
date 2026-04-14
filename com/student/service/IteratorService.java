package com.student.service;

import com.student.model.Student;
import java.util.HashSet;
import java.util.Iterator;

public class IteratorService {
    public void demonstrateIterator(HashSet<Student> set) {
        System.out.println("--- Iterator Traversal ---");
        Iterator<Student> it = set.iterator();
        while (it.hasNext()) {
            System.out.println(it.next());
        }
    }
}