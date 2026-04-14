package com.student.service;

import com.student.model.Student;
import java.util.ArrayList;
import java.util.LinkedList;

public class LinkedListService {
    public void demonstrateLinkedList(ArrayList<Student> list) {
        LinkedList<Student> linkedList = new LinkedList<>(list);
        linkedList.addFirst(new Student(0, "Zero", "Zero"));
        linkedList.removeLast();

        System.out.println("--- LinkedList ---");
        for (Student s : linkedList) {
            System.out.println(s);
        }
    }
}