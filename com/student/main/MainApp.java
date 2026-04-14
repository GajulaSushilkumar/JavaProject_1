package com.student.main;

import com.student.service.*;
import com.student.model.Student;
import java.util.ArrayList;
import java.util.HashSet;

public class MainApp {
    public static void main(String[] args) {
        ArrayListService als = new ArrayListService();
        ArrayList<Student> students = als.demonstrateArrayList();

        DuplicateService ds = new DuplicateService();
        ds.addStudent(new Student(1, "Alice", "Math"));
        ds.addStudent(new Student(2, "Bob", "Science"));
        ds.addStudent(new Student(1, "Alice", "Math")); // duplicate
        ds.display();

        LinkedListService lls = new LinkedListService();
        lls.demonstrateLinkedList(students);

        HashSetService hss = new HashSetService();
        hss.demonstrateHashSet(students);

        LinkedHashSetService lhss = new LinkedHashSetService();
        lhss.demonstrateLinkedHashSet(students);

        IteratorService is = new IteratorService();
        HashSet<Student> hashSet = new HashSet<>(students);
        is.demonstrateIterator(hashSet);
    }
}