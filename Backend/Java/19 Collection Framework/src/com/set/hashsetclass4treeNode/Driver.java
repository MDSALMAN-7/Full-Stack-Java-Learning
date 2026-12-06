package com.set.hashsetclass4treeNode;

import java.util.HashSet;

public class Driver {
	public static void main(String[] args) {
		Student s1 = new Student("Salman", "Mech", 12);
		Student s2 = new Student("Kamdev", "BCA", 12);
		Student s3 = new Student("Kamran", "CSE", 16);
		Student s4 = new Student("Samshuddin", "BCA", 32);
		Student s5 = new Student("Abhishek", "BCA", 12);
		Student s6 = new Student("Vivek", "CSE", 14);
		Student s7 = new Student("Salman", "Mech", 12);
		Student s8 = new Student("Salman", "Mech", 12);
		Student s9 = new Student("Salman", "Mech", 12);
		
		HashSet<Student> students = new HashSet<Student>(64);
		
		students.add(s1);
		students.add(s2);
		students.add(s3);
		students.add(s4);
		students.add(s5);
		students.add(s6);
		students.add(s7);
		students.add(s8);
		students.add(s9);
		
		System.out.println(students.size());
	}
}
