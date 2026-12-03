package com.set.hashsetEquals3;

import java.util.HashSet;

class Student{
	int rollno;
	String name;
	public Student(int rollno, String name) {
		super();
		this.rollno = rollno;
		this.name = name;
	}
	
	@Override
	public boolean equals(Object obj) {
		Student s=(Student)obj;
		
		return this.rollno==s.rollno&&this.name==s.name;
	}
	
//	@Override
//	public int hashCode() {
//		int hash = this.name.hashCode() + this.rollno.hashCode();
//		return hash;
//	}
	
}

public class StudentDriver {
	public static void main(String[] args) {
		Student s1 = new Student(101, "Salman");
		Student s2 = new Student(101, "Salman");
		Student s3 = new Student(101, "Suraj");
		
		System.out.println(s1.equals(s2));
		
		HashSet<Student> set = new HashSet();
		set.add(s1);
		set.add(s2);
		set.add(s3);
		System.out.println(set.size());
		
	}
}
