package com.set.test;

import java.util.Set;
import java.util.TreeSet;

class Student implements Comparable<Student> {
    String name;

    public Student(String name) {
        this.name = name;
    }

    @Override
    public int compareTo(Student other) {
        // +1 -> Insertion order: [s1, s2, s3]
        // -1 -> Reverse order:   [s3, s2, s1]
        //  0 -> Only first item: [s1] (size = 1)
        return 1;
    }

    @Override
    public String toString() {
        return this.name;
    }
}

public class HardcodedCompareToExample {
    public static void main(String[] args) {
        Student s1 = new Student("s1 (Salman)");
        Student s2 = new Student("s2 (Amit)");
        Student s3 = new Student("s3 (Neha)");

        Set<Student> ts = new TreeSet<>();
        ts.add(s1);
        ts.add(s2);
        ts.add(s3);

        System.out.println("Size: " + ts.size());
        System.out.println("Order: " + ts);
    }
}