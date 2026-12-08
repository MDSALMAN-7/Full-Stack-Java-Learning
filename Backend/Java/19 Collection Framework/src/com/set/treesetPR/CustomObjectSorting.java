package com.set.treesetPR;

import java.util.TreeSet;

class Student implements Comparable<Student>{
	int rollNo;
	String name;
	public Student(int rollNo, String name) {
		super();
		this.rollNo = rollNo;
		this.name = name;
	}
	@Override
	public int compareTo(Student o) {
		// TODO Auto-generated method stub
		return Integer.compare(this.rollNo, o.rollNo);
	}
	
	
}

public class CustomObjectSorting {
	public static void main(String[] args) {
		Student s1 = new Student(101, "Kamdev");
		Student s2 = new Student(102, "Aashif");
		Student s3 = new Student(103, "Rohit");
		
		TreeSet<Student> students = new TreeSet<Student>();
		
		students.add(s1);
		students.add(s2);
		students.add(s3);
		
		for (Student student : students) {
			System.out.println(student.name+" "+student.rollNo);
		}
	}
}


